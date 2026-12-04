package app;

import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {
        // Toda la UI se construye y se muestra en el EDT
        SwingUtilities.invokeLater(() -> new Relations().init());
    }
}
