#!/usr/bin/env bash
#
# Empaqueta Av-Time como .deb para Linux usando jpackage.
#
# Uso:
#   bash packaging/linux.sh
#   DEB_MAINTAINER_EMAIL="correo@dominio" bash packaging/linux.sh
#
# Requisitos: JDK 21 con jpackage, Maven, y las herramientas de Debian
# (dpkg-deb). El icono se toma directamente de src/main/resources/images/.
set -euo pipefail

REPO_ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$REPO_ROOT"

APP_NAME="AvTime"
MAIN_CLASS="app.App"
DESCRIPTION="Contador para oradores"
VENDOR="Antonio Verdugo"
ICON_SRC="src/main/resources/images/icon.png"
JPACKAGE_INPUT="target/jpackage-input"
INSTALLER_DIR="target/installer"

# Flags de la JVM con la que arranca el binario instalado. Xms bajo para que el
# heap solo crezca si hace falta; Xmx con margen para el back buffer de una
# pantalla 4K; SerialGC porque la app es monohilo de UI.
JAVA_OPTIONS=(
    "-Xms16m"
    "-Xmx192m"
    "-XX:+UseSerialGC"
    "-Xss512k"
    "-XX:MaxMetaspaceSize=64m"
    "-XX:+ExitOnOutOfMemoryError"
)

# La version se toma del pom para no duplicarla a mano.
VERSION="$(sed -n 's:.*<version>\(.*\)</version>.*:\1:p' pom.xml | head -n1)"
JAR_NAME="avTime2-${VERSION}.jar"

die() { echo "ERROR: $*" >&2; exit 1; }
info() { echo "==> $*"; }

# --- Comprobaciones de herramientas -----------------------------------------
command -v mvn >/dev/null 2>&1 || die "Maven (mvn) no esta en el PATH."
command -v jpackage >/dev/null 2>&1 || \
    die "jpackage no esta en el PATH. Con mise: 'mise exec -- bash packaging/linux.sh'."
command -v dpkg-deb >/dev/null 2>&1 || \
    die "dpkg-deb no esta instalado (necesario para --type deb en Debian/Ubuntu)."
command -v unzip >/dev/null 2>&1 || \
    die "unzip no esta instalado (se usa para validar el MANIFEST del JAR)."

[[ -f "$ICON_SRC" ]] || die "No se encontro el icono: $ICON_SRC"

# jpackage compone el campo Maintainer como "<vendor> <email>", asi que aqui
# solo va la direccion de correo.
DEB_MAINTAINER_EMAIL="${DEB_MAINTAINER_EMAIL:-}"
if [[ -z "$DEB_MAINTAINER_EMAIL" ]]; then
    DEB_MAINTAINER_EMAIL="antonio@example.com"
    echo "AVISO: DEB_MAINTAINER_EMAIL no esta definido; usando '$DEB_MAINTAINER_EMAIL'." >&2
    echo "       Exporta DEB_MAINTAINER_EMAIL=\"correo@dominio\" antes de empaquetar." >&2
fi

# --- 1) JAR gordo (perfil linux-x86_64 activo por OS/arch) -------------------
info "Compilando $JAR_NAME"
mvn -B clean package -DskipTests

[[ -f "target/$JAR_NAME" ]] || die "No se genero target/$JAR_NAME"
unzip -p "target/$JAR_NAME" META-INF/MANIFEST.MF | grep -q "Main-Class: $MAIN_CLASS" || \
    die "target/$JAR_NAME no tiene Main-Class: $MAIN_CLASS (¿perfil de plataforma no activado?)"

# --- 2) Entrada de jpackage --------------------------------------------------
# El icono se usa tal cual viene de resources (PNG). Idealmente 256x256 o
# mayor; uno mas pequeno funciona pero se vera borroso en el menu.
rm -rf "$JPACKAGE_INPUT" "$INSTALLER_DIR"
mkdir -p "$JPACKAGE_INPUT" "$INSTALLER_DIR"
cp "target/$JAR_NAME" "$JPACKAGE_INPUT/"

# --- 3) .deb -----------------------------------------------------------------
info "Ejecutando jpackage"
JPACKAGE_ARGS=(
    --type deb
    --name "$APP_NAME"
    --app-version "$VERSION"
    --input "$JPACKAGE_INPUT"
    --main-jar "$JAR_NAME"
    --main-class "$MAIN_CLASS"
    --icon "$ICON_SRC"
    --dest "$INSTALLER_DIR"
    --vendor "$VENDOR"
    --description "$DESCRIPTION"
    --linux-package-name av-time
    --linux-deb-maintainer "$DEB_MAINTAINER_EMAIL"
    --linux-shortcut
    --add-modules java.base,java.desktop,java.sql
    --jlink-options "--strip-native-commands --strip-debug --no-man-pages --no-header-files --compress zip-9"
)
for opt in "${JAVA_OPTIONS[@]}"; do
    JPACKAGE_ARGS+=(--java-options "$opt")
done

jpackage "${JPACKAGE_ARGS[@]}"

info "Listo:"
ls -lh "$INSTALLER_DIR"/*.deb
