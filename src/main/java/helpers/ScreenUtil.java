package helpers;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Toolkit;

import views.WindowTimer;

public class ScreenUtil {

	private ScreenUtil() {

	}

	// Devolver el ancho de la pantalla
	public static int widthScreen() {
		return Toolkit.getDefaultToolkit().getScreenSize().width;
	}

	// Devolver el alto de la pantalla
	public static int heightScreen() {
		return Toolkit.getDefaultToolkit().getScreenSize().height;
	}

	// Devolver los dispositivos de pantalla actuales (consulta fresca, sin cache)
	public static GraphicsDevice[] getScreenDevices() {
		return GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices();
	}

	// Devolver si hay mas de 2 monitores
	public static boolean isMonitors() {
		return getScreenDevices().length > 1;
	}

	// Devolver el dispositivo extendido (distinto del primario) o null si no hay
	public static GraphicsDevice getSecondaryDevice() {
		GraphicsDevice primary = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		for (GraphicsDevice device : getScreenDevices()) {
			if (!device.equals(primary)) {
				return device;
			}
		}
		return null;
	}

	public static void setWindowTimer(WindowTimer windowTimer) {
		// Si hay pantalla extendida se coloca en ella; si no, en la primaria.
		// Solo se pone "siempre encima" si la pantalla esta extendida: en modo
		// duplicado la ventana de configuracion debe poder seleccionarse.
		GraphicsDevice secondary = getSecondaryDevice();
		GraphicsDevice target = (secondary != null) ? secondary
				: GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		positionWindowTimer(windowTimer, target, secondary != null);
	}

	public static void getDimensionWindowTimer(int width, int height, WindowTimer windowTimer) {
		if (width >= 1366 && width < 1920) {
			windowTimer.getLblSpeakerName().setFont(AppFonts.BOLD_50);
			windowTimer.getLblCountdown().setFont(AppFonts.BOLD_400);
			windowTimer.getLblTime().setFont(AppFonts.BOLD_50);
			windowTimer.getLblLogo().setFont(AppFonts.BOLD_28);
		} else if (width >= 1024 && width < 1366) {
			windowTimer.getLblSpeakerName().setFont(AppFonts.BOLD_40);
			windowTimer.getLblCountdown().setFont(AppFonts.BOLD_250);
			windowTimer.getLblTime().setFont(AppFonts.BOLD_40);
			windowTimer.getLblLogo().setFont(AppFonts.BOLD_28);
		} else if (width >= 1920) {
			windowTimer.getLblSpeakerName().setFont(AppFonts.BOLD_70);
			windowTimer.getLblCountdown().setFont(AppFonts.BOLD_550);
			windowTimer.getLblTime().setFont(AppFonts.BOLD_70);
			windowTimer.getLblLogo().setFont(AppFonts.BOLD_40);
		}
		int headerFooterHeight = Math.max(80, (int) Math.round(height * 0.20));
		windowTimer.setHeaderFooterHeight(headerFooterHeight);
	}

	// Coloca la ventana a pantalla completa (sin bordes) en el dispositivo indicado.
	// Se usan las coordenadas logicas de AWT, que ya tienen en cuenta el escalado DPI.
	public static void positionWindowTimer(WindowTimer windowTimer, GraphicsDevice device, boolean alwaysOnTop) {
		Rectangle bounds = device.getDefaultConfiguration().getBounds();
		windowTimer.setBounds(bounds.x, bounds.y, bounds.width, bounds.height);
		windowTimer.setAlwaysOnTop(alwaysOnTop);
		getDimensionWindowTimer(bounds.width, bounds.height, windowTimer);
	}

}
