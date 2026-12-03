package views.components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import controllers.CountdownController;
import helpers.AppFonts;

/**
 *
 * @author Antonio Ramón Verdugo Garcia (antonioverdugogarcia@gmail.com)
 */
public class BtnsBuilder {

	private static Cursor cursor = new Cursor(Cursor.HAND_CURSOR);
	// private static boolean play = false;
	private static CountdownController countdownController;

	private BtnsBuilder() {
	}

	public static JButton buildBtnPlay(CardCountdownBuilder cardCountdownBuilder) {
		JButton btnPlay = new JButton("\u25B6");
		btnPlay.setFont(AppFonts.BOLD_28);
		btnPlay.setText("\u25B6");
		btnPlay.setForeground(Color.GREEN);
		btnPlay.setCursor(BtnsBuilder.cursor);
		btnPlay.setToolTipText("Reproducir Countdown");
		btnPlay.addActionListener(
				e -> countdownController.playCountdown(cardCountdownBuilder, (JButton) e.getSource()));
		return btnPlay;
	}

	public static JButton buildBtnStop(CardCountdownBuilder cardCountdownBuilder) {
		JButton btnStop = new JButton("\u23F9");
		btnStop.setFont(AppFonts.BOLD_34);
		btnStop.setForeground(Color.RED);
		btnStop.setCursor(BtnsBuilder.cursor);
		btnStop.setToolTipText("Parar Countdown");
		btnStop.addActionListener(e -> countdownController.stopCountdown(cardCountdownBuilder));
		return btnStop;
	}

	public static JButton buildBtnEdit(CardCountdownBuilder cardCountdownBuilder) {
		JButton btnEdit = new JButton("\u270E");
		btnEdit.setFont(AppFonts.BOLD_34);
		btnEdit.setCursor(BtnsBuilder.cursor);
		btnEdit.setToolTipText("Editar Countdown");
		btnEdit.addActionListener(e -> countdownController.editCountdown(cardCountdownBuilder));
		return btnEdit;
	}

	public static JButton buildBtnDelete(int id, CardCountdownBuilder cardCountdownBuilder) {
		JButton btnDelete = new JButton("\uD83D\uDDD1");
		btnDelete.setFont(AppFonts.BOLD_26);
		btnDelete.setForeground(Color.RED);
		btnDelete.setCursor(BtnsBuilder.cursor);
		btnDelete.setToolTipText("Borrar Countdown");
		btnDelete.addActionListener(e -> {
			countdownController.deleteCountdown(id, cardCountdownBuilder);
		});
		return btnDelete;
	}

	public static JPanel buildBtnsUpDown(CardCountdownBuilder cardCountdownBuilder) {
		JPanel panel = new JPanel(new GridLayout(2, 1));
		JButton btnUp = new JButton("\u25B2");
		btnUp.setFont(AppFonts.BOLD_22);
		btnUp.setForeground(Color.DARK_GRAY);
		btnUp.setCursor(BtnsBuilder.cursor);
		btnUp.setToolTipText("Subir Countdown");

		JButton btnDown = new JButton("\u25BC");
		btnDown.setFont(AppFonts.BOLD_22);
		btnDown.setForeground(Color.DARK_GRAY);
		btnDown.setCursor(BtnsBuilder.cursor);
		btnDown.setToolTipText("Bajar Countdown");

		panel.add(btnUp);
		panel.add(btnDown);
		return panel;
	}

	public static void setCountdownController(CountdownController countdownController) {
		BtnsBuilder.countdownController = countdownController;
	}

}
