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

import controllers.CountdownController;
import helpers.AppColors;
import models.CountdownModel;

public class WindowCreateCountdownDialog extends JDialog implements ActionListener {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private CountdownController countdownController;
	private JTextField txtSpeakerName;
	private JSpinner jsMinutes;
	private JSpinner jsSeconds;
	private JButton btnAdd;
	private JButton btnCancel;
	private Cursor cursor = new Cursor(Cursor.HAND_CURSOR);

	/**
	 * Create the dialog.
	 */
	public WindowCreateCountdownDialog(java.awt.Frame parent, boolean modal) {
		super(parent, modal);
		setResizable(false);
		setSize(500, 500);
		initComponents();
		pack();
		setLocationRelativeTo(parent);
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
		pnFormAdd.setBorder(null);
		GroupLayout gl_contentPanel = new GroupLayout(contentPanel);
		gl_contentPanel.setHorizontalGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING)
				.addComponent(pnTitle, GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
				.addGroup(gl_contentPanel.createSequentialGroup().addContainerGap(12, Short.MAX_VALUE)
						.addComponent(pnFormAdd, GroupLayout.PREFERRED_SIZE, 476, GroupLayout.PREFERRED_SIZE)
						.addGap(12)));
		gl_contentPanel.setVerticalGroup(gl_contentPanel.createParallelGroup(Alignment.LEADING).addGroup(gl_contentPanel
				.createSequentialGroup()
				.addComponent(pnTitle, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
				.addPreferredGap(ComponentPlacement.UNRELATED)
				.addComponent(pnFormAdd, GroupLayout.DEFAULT_SIZE, 386, Short.MAX_VALUE).addContainerGap()));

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
		((JSpinner.DefaultEditor) jsMinutes.getEditor()).getTextField().setHorizontalAlignment(SwingConstants.CENTER);
		jsMinutes.setMinimumSize(new Dimension(123, 40));
		jsMinutes.setPreferredSize(new Dimension(123, 40));

		jsSeconds = new JSpinner(new SpinnerNumberModel(0, 0, 60, 1));
		jsSeconds.setPreferredSize(new Dimension(123, 40));
		jsSeconds.setMinimumSize(new Dimension(123, 40));
		jsSeconds.setFont(new Font("SansSerif", Font.BOLD, 24));
		((JSpinner.DefaultEditor) jsSeconds.getEditor()).getTextField().setHorizontalAlignment(SwingConstants.CENTER);

		btnAdd = new JButton("Añadir");
		btnAdd.setFont(new Font("sansserif", Font.BOLD, 14));
		btnAdd.setCursor(this.cursor);
		btnAdd.addActionListener(this);
		btnAdd.setMinimumSize(new Dimension(72, 24));
		btnAdd.setMaximumSize(new Dimension(72, 24));
		btnAdd.setPreferredSize(new Dimension(72, 24));

		btnCancel = new JButton("Cancelar");
		btnCancel.setCursor(this.cursor);
		btnCancel.addActionListener(this);
		btnCancel.setPreferredSize(new Dimension(72, 24));
		btnCancel.setMinimumSize(new Dimension(72, 24));
		btnCancel.setMaximumSize(new Dimension(72, 24));
		btnCancel.setFont(new Font("sansserif", Font.BOLD, 14));
		GroupLayout gl_pnFormAdd = new GroupLayout(pnFormAdd);
		gl_pnFormAdd.setHorizontalGroup(gl_pnFormAdd.createParallelGroup(Alignment.TRAILING).addGroup(gl_pnFormAdd
				.createSequentialGroup()
				.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnFormAdd.createSequentialGroup().addContainerGap()
								.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
										.addComponent(lblTitleSpeakerName, GroupLayout.DEFAULT_SIZE, 450,
												Short.MAX_VALUE)
										.addComponent(
												txtSpeakerName, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 450,
												Short.MAX_VALUE)))
						.addGroup(gl_pnFormAdd.createSequentialGroup().addGap(67).addGroup(gl_pnFormAdd
								.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_pnFormAdd.createSequentialGroup()
										.addComponent(lblTitleSeconds, GroupLayout.PREFERRED_SIZE, 197,
												GroupLayout.PREFERRED_SIZE)
										.addGap(39).addComponent(jsSeconds, GroupLayout.PREFERRED_SIZE, 94,
												GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_pnFormAdd.createSequentialGroup()
										.addComponent(lblTitleMinutes, GroupLayout.PREFERRED_SIZE, 170,
												GroupLayout.PREFERRED_SIZE)
										.addGap(66).addComponent(jsMinutes, GroupLayout.PREFERRED_SIZE, 94,
												GroupLayout.PREFERRED_SIZE)))
								.addGap(65))
						.addGroup(gl_pnFormAdd.createSequentialGroup().addContainerGap()
								.addComponent(btnAdd, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)
								.addPreferredGap(ComponentPlacement.RELATED, 146, Short.MAX_VALUE)
								.addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 152, GroupLayout.PREFERRED_SIZE)))
				.addContainerGap()));
		gl_pnFormAdd.setVerticalGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING).addGroup(gl_pnFormAdd
				.createSequentialGroup().addGap(32)
				.addComponent(lblTitleSpeakerName, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
				.addGap(18)
				.addComponent(txtSpeakerName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
						GroupLayout.PREFERRED_SIZE)
				.addGap(18)
				.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTitleMinutes, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
						.addComponent(jsMinutes, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
				.addGap(18)
				.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING).addComponent(lblTitleSeconds)
						.addComponent(jsSeconds, GroupLayout.PREFERRED_SIZE, 41, GroupLayout.PREFERRED_SIZE))
				.addPreferredGap(ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
				.addGroup(gl_pnFormAdd.createParallelGroup(Alignment.LEADING)
						.addComponent(btnAdd, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnCancel, GroupLayout.PREFERRED_SIZE, 45, GroupLayout.PREFERRED_SIZE))
				.addGap(24)));
		pnFormAdd.setLayout(gl_pnFormAdd);
		pnTitle.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		JLabel lblTitleAddCountdown = new JLabel("Añadir Countdown");
		lblTitleAddCountdown.setAlignmentY(Component.TOP_ALIGNMENT);
		lblTitleAddCountdown.setVerticalTextPosition(SwingConstants.TOP);
		lblTitleAddCountdown.setVerticalAlignment(SwingConstants.TOP);
		lblTitleAddCountdown.setMaximumSize(new Dimension(500, 60));
		lblTitleAddCountdown.setFont(new Font("sansserfif", Font.BOLD, 36));
		lblTitleAddCountdown.setMinimumSize(new Dimension(500, 60));
		lblTitleAddCountdown.setPreferredSize(new Dimension(500, 60));
		lblTitleAddCountdown.setSize(new Dimension(500, 60));
		lblTitleAddCountdown.setForeground(new Color(255, 255, 255));
		lblTitleAddCountdown.setHorizontalTextPosition(SwingConstants.CENTER);
		lblTitleAddCountdown.setHorizontalAlignment(SwingConstants.CENTER);
		pnTitle.add(lblTitleAddCountdown);
		contentPanel.setLayout(gl_contentPanel);

	}

	public void setCountdownController(CountdownController countdownController) {
		this.countdownController = countdownController;

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(btnAdd)) {
			if (!this.txtSpeakerName.getText().equals("")) {
				CountdownModel countdownModel = new CountdownModel();
				countdownModel.setSpeaker(this.txtSpeakerName.getText());
				countdownModel.setMinutes(Integer.parseInt(this.jsMinutes.getValue().toString()));
				countdownModel.setSeconds(Integer.parseInt(this.jsSeconds.getValue().toString()));

				int result = -1;
				try {
					result = this.countdownController.registerCountdown(countdownModel);
				} catch (SQLException e1) {
					System.out.println("Error al guardar la cuenta atras");
					e1.printStackTrace();
					JOptionPane.showMessageDialog(null, "Error: No se ha podido guardar la cuenta atras", "Error",
							JOptionPane.ERROR_MESSAGE);
				}
				if (result > 0) {
					countdownModel.setId(result);
					countdownController.addCountdownPanel(countdownModel);
					dispose();
				} else {

					JOptionPane.showMessageDialog(null, "Error: No se ha podido guardar la cuenta atras", "Error",
							JOptionPane.ERROR_MESSAGE);
				}

			} else {
				JOptionPane.showMessageDialog(null, "Error: Tiene que proporcionar un nombre de ponente o mensaje",
						"Warning", JOptionPane.WARNING_MESSAGE);
			}
		} else if (e.getSource().equals(btnCancel)) {
			dispose();
		}

	}

	public void clearForm() {
		txtSpeakerName.setText("");
		jsMinutes.setValue(10);
		jsSeconds.setValue(0);

	}
}
