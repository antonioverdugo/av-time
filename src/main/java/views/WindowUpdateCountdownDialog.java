package views;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;

import controllers.CountdownController;
import helpers.AppColors;
import helpers.Process;
import models.CountdownModel;
import views.components.CardCountdownBuilder;

public class WindowUpdateCountdownDialog extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private CountdownController countdownController;
	private JTextField txtSpeakerName;
	private JSpinner jsMinutes;
	private JSpinner jsSeconds;
	private JButton btnUpdate;
	private JButton btnCancel;
	private CardCountdownBuilder cardCountdownBuilder;
	private Cursor cursor = new Cursor(Cursor.HAND_CURSOR);

	/**
	 * Create the dialog.
	 */
	public WindowUpdateCountdownDialog(java.awt.Frame parent, boolean modal) {
		super(parent, modal);
		getContentPane().setPreferredSize(new Dimension(500, 500));
		getContentPane().setMinimumSize(new Dimension(500, 500));
		setMinimumSize(new Dimension(500, 500));
		setResizable(false);
		setSize(500, 500);
		getContentPane().setLayout(new BorderLayout());
		initComponents();
		setLocationRelativeTo(parent);
		addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosing(java.awt.event.WindowEvent e) {
				dispose();
			}
		});
	}

	private void initComponents() {
		contentPanel.setPreferredSize(new Dimension(500, 500));
		contentPanel.setMinimumSize(new Dimension(500, 500));
		contentPanel.setSize(new Dimension(500, 500));
		getContentPane().add(contentPanel, BorderLayout.CENTER);

		JPanel pnTitle = new JPanel();
		pnTitle.setAlignmentY(Component.TOP_ALIGNMENT);
		pnTitle.setPreferredSize(new Dimension(500, 60));
		pnTitle.setMaximumSize(new Dimension(500, 60));
		pnTitle.setMinimumSize(new Dimension(500, 60));
		pnTitle.setBackground(AppColors.COLOR_THEME);

		JPanel pnFormAdd = new JPanel();
		pnFormAdd.setBorder(new MatteBorder(1, 1, 1, 1, AppColors.COLOR_THEME));
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addComponent(pnTitle, GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
				.addGroup(Alignment.TRAILING, gl_contentPanel.createSequentialGroup()
					.addContainerGap(12, Short.MAX_VALUE)
					.addComponent(pnFormAdd, GroupLayout.PREFERRED_SIZE, 461, GroupLayout.PREFERRED_SIZE)
					.addGap(27))
		);
		gl_contentPanel.setVerticalGroup(
			gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPanel.createSequentialGroup()
					.addComponent(pnTitle, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(pnFormAdd, GroupLayout.DEFAULT_SIZE, 418, Short.MAX_VALUE)
					.addContainerGap())
		);

		JLabel lblTitleSpeakerName = new JLabel("Nombre del Ponente");
		lblTitleSpeakerName.setForeground(AppColors.COLOR_THEME);
		lblTitleSpeakerName.setFont(new Font("sansserif", Font.BOLD, 36));
		lblTitleSpeakerName.setHorizontalAlignment(SwingConstants.CENTER);

		txtSpeakerName = new JTextField();
		txtSpeakerName.setMargin(new Insets(0, 10, 0, 10));
		txtSpeakerName.setFont(new Font("sansserif", Font.BOLD, 20));
		txtSpeakerName.setPreferredSize(new Dimension(450, 47));
		txtSpeakerName.setMinimumSize(new Dimension(450, 47));
		txtSpeakerName.setColumns(10);

		JLabel lblTitleMinutes = new JLabel("Minutos");
		lblTitleMinutes.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitleMinutes.setForeground(AppColors.COLOR_THEME);
		lblTitleMinutes.setFont(new Font("sansserif", Font.BOLD, 36));

		JLabel lblTitleSeconds = new JLabel("Segundos");
		lblTitleSeconds.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitleSeconds.setForeground(AppColors.COLOR_THEME);
		lblTitleSeconds.setFont(new Font("sansserif", Font.BOLD, 36));

		jsMinutes = new JSpinner(new SpinnerNumberModel(10, 0, 99, 1));
		jsMinutes.setFont(new Font("sansserif", Font.BOLD, 24));
		jsMinutes.setMinimumSize(new Dimension(123, 40));
		jsMinutes.setPreferredSize(new Dimension(123, 40));
		((JSpinner.DefaultEditor) jsMinutes.getEditor()).getTextField().setHorizontalAlignment(SwingConstants.CENTER);

		jsSeconds = new JSpinner(new SpinnerNumberModel(0, 0, 59, 1));
		jsSeconds.setPreferredSize(new Dimension(123, 40));
		jsSeconds.setMinimumSize(new Dimension(123, 40));
		jsSeconds.setFont(new Font("SansSerif", Font.BOLD, 24));
		((JSpinner.DefaultEditor) jsSeconds.getEditor()).getTextField().setHorizontalAlignment(SwingConstants.CENTER);

		btnUpdate = new JButton("Actualizar");
		btnUpdate.setFont(new Font("sansserif", Font.BOLD, 14));
		btnUpdate.setCursor(this.cursor);
		btnUpdate.addActionListener(this);
		btnUpdate.setMinimumSize(new Dimension(72, 24));
		btnUpdate.setMaximumSize(new Dimension(72, 24));
		btnUpdate.setPreferredSize(new Dimension(72, 24));

		btnCancel = new JButton("Cancelar");
		btnCancel.setCursor(this.cursor);
		btnCancel.addActionListener(this);
		btnCancel.setPreferredSize(new Dimension(72, 24));
		btnCancel.setMinimumSize(new Dimension(72, 24));
		btnCancel.setMaximumSize(new Dimension(72, 24));
		btnCancel.setFont(new Font("sansserif", Font.BOLD, 14));
		GroupLayout gl_pnFormAdd = new GroupLayout(pnFormAdd);
		gl_pnFormAdd.setHorizontalGroup(
			gl_pnFormAdd.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnFormAdd.createSequentialGroup()
					.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnFormAdd.createSequentialGroup()
							.addGap(67)
							.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_pnFormAdd.createSequentialGroup()
									.addComponent(lblTitleSeconds, GroupLayout.PREFERRED_SIZE, 197, GroupLayout.PREFERRED_SIZE)
									.addGap(39)
									.addComponent(jsSeconds, GroupLayout.PREFERRED_SIZE, 94, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_pnFormAdd.createSequentialGroup()
									.addComponent(lblTitleMinutes, GroupLayout.PREFERRED_SIZE, 170, GroupLayout.PREFERRED_SIZE)
									.addGap(66)
									.addComponent(jsMinutes, GroupLayout.PREFERRED_SIZE, 94, GroupLayout.PREFERRED_SIZE))))
						.addGroup(gl_pnFormAdd.createSequentialGroup()
							.addContainerGap()
							.addComponent(btnUpdate, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED, 150, Short.MAX_VALUE)
							.addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnFormAdd.createSequentialGroup()
							.addContainerGap()
							.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
								.addComponent(txtSpeakerName, GroupLayout.PREFERRED_SIZE, 440, Short.MAX_VALUE)
								.addComponent(lblTitleSpeakerName, GroupLayout.DEFAULT_SIZE, 454, Short.MAX_VALUE))))
					.addContainerGap())
		);
		gl_pnFormAdd.setVerticalGroup(
			gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnFormAdd.createSequentialGroup()
					.addGap(32)
					.addComponent(lblTitleSpeakerName, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addComponent(txtSpeakerName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTitleMinutes, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
						.addComponent(jsMinutes, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
						.addComponent(lblTitleSeconds)
						.addComponent(jsSeconds, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
					.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
						.addComponent(btnUpdate, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE))
					.addGap(24))
		);
		pnFormAdd.setLayout(gl_pnFormAdd);
		pnTitle.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JLabel lblTitleAddCountdown = new JLabel("Actualizar Countdown");
		lblTitleAddCountdown.setAlignmentY(Component.TOP_ALIGNMENT);
		lblTitleAddCountdown.setVerticalTextPosition(SwingConstants.TOP);
		lblTitleAddCountdown.setVerticalAlignment(SwingConstants.TOP);
		lblTitleAddCountdown.setMaximumSize(new Dimension(500, 60));
		lblTitleAddCountdown.setFont(new Font("sansserif", Font.BOLD, 34));
		lblTitleAddCountdown.setMinimumSize(new Dimension(500, 60));
		lblTitleAddCountdown.setPreferredSize(new Dimension(500, 60));
		lblTitleAddCountdown.setSize(new Dimension(500, 60));
		lblTitleAddCountdown.setForeground(new Color(255, 255, 255));
		lblTitleAddCountdown.setHorizontalTextPosition(SwingConstants.CENTER);
		lblTitleAddCountdown.setHorizontalAlignment(SwingConstants.CENTER);
		pnTitle.add(lblTitleAddCountdown);
		contentPanel.setLayout(gl_contentPanel);

	}

	public JTextField getTxtSpeakerName() {
		return txtSpeakerName;
	}

	public void setTxtSpeakerName(JTextField txtSpeakerName) {
		this.txtSpeakerName = txtSpeakerName;
	}

	public JSpinner getJsMinutes() {
		return jsMinutes;
	}

	public void setJsMinutes(JSpinner jsMinutes) {
		this.jsMinutes = jsMinutes;
	}

	public JSpinner getJsSeconds() {
		return jsSeconds;
	}

	public void setJsSeconds(JSpinner jsSeconds) {
		this.jsSeconds = jsSeconds;
	}

	public void setCountdownController(CountdownController countdownController) {
		this.countdownController = countdownController;

	}

	public CardCountdownBuilder getCardCountdownBuilder() {
		return cardCountdownBuilder;
	}

	public void setCardCountdownBuilder(CardCountdownBuilder cardCountdownBuilder) {
		this.cardCountdownBuilder = cardCountdownBuilder;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(btnUpdate)) {
			if (!this.txtSpeakerName.getText().equals("")) {
				CountdownModel countdownModel = new CountdownModel();
				countdownModel.setId(cardCountdownBuilder.getId());
				countdownModel.setSpeaker(this.txtSpeakerName.getText());
				countdownModel.setMinutes(Integer.parseInt(this.jsMinutes.getValue().toString()));
				countdownModel.setSeconds(Integer.parseInt(this.jsSeconds.getValue().toString()));
				boolean result = false;
				try {
					result = countdownController.updateCountdown(countdownModel);
				} catch (SQLException e1) {
					e1.printStackTrace();
					JOptionPane.showMessageDialog(null, "Error: No se ha podido actualizar la cuenta atras", "Error",
							JOptionPane.ERROR_MESSAGE);

				}
				if (result) {
					countdownController.updateCountdownContainer(countdownModel, cardCountdownBuilder);
					dispose();
				} else {

					JOptionPane.showMessageDialog(null, "Error: No se ha podido actualizar la cuenta atras", "Error",
							JOptionPane.ERROR_MESSAGE);
				}

			} else {
				JOptionPane.showMessageDialog(null, "Error: Tiene que proporcionar un nombre de ponente o mensaje",
						"Warning", JOptionPane.WARNING_MESSAGE);
			}
		} else if (e.getSource().equals(btnCancel)) {
			this.dispose();
		}

	}

	public void fillForm(CardCountdownBuilder cardCountdownBuilder) {
		txtSpeakerName.setText(cardCountdownBuilder.getTxtSpeakerName().getText());
		jsMinutes.setValue(Process.formatMinutes(cardCountdownBuilder.getTimeRemaining().getText()));
		jsSeconds.setValue(Process.formatSeconds(cardCountdownBuilder.getTimeRemaining().getText()));
	}

}
