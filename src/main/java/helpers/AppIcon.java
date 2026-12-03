package helpers;

import java.awt.Image;

import javax.swing.ImageIcon;

public class AppIcon {

	private static final Image ICON;
	static {
		ICON = new ImageIcon(AppIcon.class.getResource("/resources/icon.png")).getImage();
	}

	public static Image getICON() {
		return ICON;
	}

}
