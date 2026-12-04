package helpers;

import java.awt.Image;

import javax.swing.ImageIcon;

public class AppIcon {

	private static final ImageIcon IMAGE_ICON = new ImageIcon(
			AppIcon.class.getResource("/images/icon.png"));
	private static final Image ICON = IMAGE_ICON.getImage();

	private AppIcon() {
	}

	public static Image getICON() {
		return ICON;
	}

	public static ImageIcon getImageIcon() {
		return IMAGE_ICON;
	}

}
