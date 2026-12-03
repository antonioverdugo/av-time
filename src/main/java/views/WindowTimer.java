package views;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

import helpers.AppFonts;
import helpers.AppIcon;

public class WindowTimer extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblCountdown;
	private JLabel lblSpeakerName;
	private JPanel pnTop;
	private JPanel pnCenter;
	private JPanel pnBottom;
	private JLabel lblLogo;
	private JLabel lblTime;

	/**
	 * Create the frame.
	 */
	public WindowTimer() {
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setTitle("Cuenta Atras");
		setBackground(Color.BLACK);
		setFocusable(false);
		setIconImage(AppIcon.getICON());
		setUndecorated(true);
		init();
	}

	private void init() {
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWeights = new double[] { 1.0, 0.0 };
		gbl_contentPane.rowWeights = new double[] { 0.0, 1.0, 0.0 };
		contentPane.setLayout(gbl_contentPane);

		pnTop = new JPanel();
		pnTop.setOpaque(false);
		GridBagConstraints gbc_pnTop = new GridBagConstraints();
		gbc_pnTop.gridy = 0;
		gbc_pnTop.gridx = 0;
		gbc_pnTop.weightx = 1.0;
		gbc_pnTop.fill = GridBagConstraints.HORIZONTAL;
		contentPane.add(pnTop, gbc_pnTop);
		pnTop.setLayout(new GridLayout(1, 0, 0, 0));

		lblSpeakerName = new JLabel("");
		lblSpeakerName.setForeground(new Color(255, 255, 255));
		lblSpeakerName.setFont(AppFonts.BOLD_70);
		lblSpeakerName.setHorizontalAlignment(SwingConstants.CENTER);
		pnTop.add(lblSpeakerName);

		pnCenter = new JPanel();
		pnCenter.setOpaque(false);
		GridBagConstraints gbc_pnCenter = new GridBagConstraints();
		gbc_pnCenter.weightx = 1.0;
		gbc_pnCenter.weighty = 1.0;
		gbc_pnCenter.insets = new Insets(0, 0, 5, 0);
		gbc_pnCenter.fill = GridBagConstraints.BOTH;
		gbc_pnCenter.gridx = 0;
		gbc_pnCenter.gridy = 1;
		contentPane.add(pnCenter, gbc_pnCenter);
		pnCenter.setLayout(new GridLayout(1, 0, 0, 0));

		lblCountdown = new JLabel("");
		lblCountdown.setHorizontalAlignment(SwingConstants.CENTER);
		lblCountdown.setForeground(Color.GREEN);
		lblCountdown.setFont(AppFonts.BOLD_500);
		pnCenter.add(lblCountdown);

		pnBottom = new JPanel();
		pnBottom.setOpaque(false);
		GridBagConstraints gbc_pnBottom = new GridBagConstraints();
		gbc_pnBottom.weightx = 1.0;
		gbc_pnBottom.weighty = 0.0;
		gbc_pnBottom.fill = GridBagConstraints.BOTH;
		gbc_pnBottom.gridwidth = 2;
		gbc_pnBottom.gridx = 0;
		gbc_pnBottom.gridy = 2;
		contentPane.add(pnBottom, gbc_pnBottom);
		pnBottom.setLayout(new GridLayout(0, 1, 0, 0));

		lblTime = new JLabel("");
		lblTime.setEnabled(false);
		lblTime.setForeground(new Color(255, 255, 255));
		lblTime.setFont(AppFonts.BOLD_70);
		lblTime.setHorizontalAlignment(SwingConstants.CENTER);
		pnBottom.add(lblTime);

		lblLogo = new JLabel("Av-Time");
		lblLogo.setVerticalAlignment(SwingConstants.BOTTOM);
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setFont(AppFonts.BOLD_40);
		lblLogo.setEnabled(false);
		pnBottom.add(lblLogo);
	}

	public void setHeaderFooterHeight(int height) {
		Dimension size = new Dimension(0, height);
		pnTop.setPreferredSize(size);
		pnBottom.setPreferredSize(size);
		pnTop.setMinimumSize(size);
		pnBottom.setMinimumSize(size);
		revalidate();
		repaint();
	}

	public void setDateTime(String dateTime) {
		this.lblTime.setText(dateTime);
	}

	public JLabel getLblCountdown() {
		return lblCountdown;
	}

	public void setLblCountdown(JLabel lblCountdown) {
		this.lblCountdown = lblCountdown;
	}

	public JLabel getLblSpeakerName() {
		return lblSpeakerName;
	}

	public void setLblSpeakerName(JLabel lblSpeakerName) {
		this.lblSpeakerName = lblSpeakerName;
	}

	public JPanel getPnCenter() {
		return pnCenter;
	}

	public void setPnCenter(JPanel pnCenter) {
		this.pnCenter = pnCenter;
	}

	public JLabel getLblLogo() {
		return lblLogo;
	}

	public JLabel getLblTime() {
		return lblTime;
	}

}
