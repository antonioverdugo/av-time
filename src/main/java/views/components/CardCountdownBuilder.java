package views.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import helpers.AppFonts;
import helpers.Process;
import models.CountdownModel;

public class CardCountdownBuilder {

	private static Color textColor = Color.WHITE;
	private static Color bgColor = Color.DARK_GRAY;
	private JTextField txtSpeakerName;
	private JLabel timeRemaining;
	private int id;
	private JPanel wrapper;
	private JButton btnStop;
	private JLabel timeTotal;

	public CardCountdownBuilder() {

	}

	public JPanel build(CountdownModel countdownModel) {
		// Wrapper: controla la altura fija (80px). Se expande al ancho del viewport.
		wrapper = new JPanel(new BorderLayout());
		int height = 100;
		wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
		wrapper.setMinimumSize(new Dimension(0, height));
		wrapper.setPreferredSize(new Dimension(1252, height));
		wrapper.setBackground(bgColor);
		// Creamos el panel card
		JPanel card = new JPanel(new GridLayout(1, 2));
		card.setOpaque(false);

		// Indicar el indice
		setId(countdownModel.getId());
		// Parte izquierda del card speaker name
		txtSpeakerName = new JTextField(countdownModel.getSpeaker());
		txtSpeakerName.setEditable(false);
		txtSpeakerName.setBorder(null); // sin borde, parece un label
		txtSpeakerName.setOpaque(false); // transparente, parece un label
		txtSpeakerName.setFont(AppFonts.BOLD_20);
		txtSpeakerName.setForeground(textColor);
		txtSpeakerName.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
		card.add(txtSpeakerName);

		// Parte Derecha nuevo jpanel
		JPanel rightCard = new JPanel(new GridLayout(1, 2));
		rightCard.setOpaque(false);

		JPanel panelTime = new JPanel(new GridLayout(1, 2));
		panelTime.setOpaque(false);

		timeRemaining = new JLabel(Process.formatTime(countdownModel.getMinutes(), countdownModel.getSeconds()));
		timeRemaining.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
		timeRemaining.setFont(AppFonts.BOLD_40);
		timeRemaining.setForeground(Color.RED);

		timeTotal = new JLabel(Process.formatTime(countdownModel.getMinutes(), countdownModel.getSeconds()));
		timeTotal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
		timeTotal.setFont(AppFonts.BOLD_40);
		timeTotal.setForeground(Color.WHITE);

		JPanel controls = new JPanel(new GridLayout(1, 5));
		controls.setOpaque(false);
		// Boton play
		JButton btnPlay = BtnsBuilder.buildBtnPlay(this);
		controls.add(btnPlay);

		// Boton stop
		btnStop = BtnsBuilder.buildBtnStop(this);
		controls.add(btnStop);

		// Boton editar
		JButton btnEdit = BtnsBuilder.buildBtnEdit(this);
		controls.add(btnEdit);

		// Boton borrar
		JButton btnDelete = BtnsBuilder.buildBtnDelete(countdownModel.getId(), this);
		controls.add(btnDelete);

		// Botones subir y bajar
//		JPanel btnsUpDown = BtnsBuilder.buildBtnsUpDown(this);
//		controls.add(btnsUpDown);

		panelTime.add(timeTotal);
		panelTime.add(timeRemaining);

		rightCard.add(panelTime);
		rightCard.add(controls);

		card.add(rightCard);
		wrapper.setBorder(BorderFactory.createRaisedSoftBevelBorder());
		wrapper.add(card, BorderLayout.CENTER);

		return wrapper;
	}

	public JTextField getTxtSpeakerName() {
		return txtSpeakerName;
	}

	public void setTxtSpeakerName(JTextField txtSpeakerName) {
		this.txtSpeakerName = txtSpeakerName;
	}

	public JLabel getTimeRemaining() {
		return timeRemaining;
	}

	public void setTimeRemaining(JLabel time) {
		this.timeRemaining = time;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public JPanel getWrapper() {
		return wrapper;
	}

	public void setWrapper(JPanel wrapper) {
		this.wrapper = wrapper;
	}

	public JButton getBtnStop() {
		return btnStop;
	}

	public void setBtnStop(JButton btnStop) {
		this.btnStop = btnStop;
	}

	public JLabel getTimeTotal() {
		return timeTotal;
	}

	public void setTimeTotal(JLabel timeTotal) {
		this.timeTotal = timeTotal;
	}

}
