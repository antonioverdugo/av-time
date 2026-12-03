package views;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.border.MatteBorder;

import controllers.CountdownController;
import helpers.AppColors;
import helpers.AppFonts;
import helpers.AppIcon;
import helpers.Process;
import models.CountdownModel;
import views.components.CardCountdownBuilder;

public class WindowConfig extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel pnContainer;
	private JPanel pnBotonsAdd;
	private JButton btnAddCountdown;
	private JPanel pnContent;
	private JPanel pnContainerCard;
	private CountdownController countdownController;
	private JButton btnExtendDisplay;

	/**
	 * Create the frame.
	 */
	public WindowConfig() {
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setSize(1280, 720);
		setMinimumSize(new Dimension(1280, 720));
		setTitle("Configuración");
		setIconImage(AppIcon.getICON());
		setLocationRelativeTo(null);
		addWindowStateListener(e -> {
			if ((e.getNewState() & Frame.MAXIMIZED_BOTH) == Frame.MAXIMIZED_BOTH) {
				revalidate();
				repaint();
			}
		});
		init();
	}

	private void init() {
		pnContainer = new JPanel();
		pnContainer.setMaximumSize(new java.awt.Dimension(1920, 1080));
		pnContainer.setMinimumSize(new java.awt.Dimension(1280, 720));
		pnContainer.setPreferredSize(new java.awt.Dimension(1280, 720));
		getContentPane().add(pnContainer);

		JPanel pnHeader = new JPanel();
		pnHeader.setBackground(AppColors.COLOR_BG);
		pnHeader.setPreferredSize(new Dimension(1280, 70));
		pnHeader.setMinimumSize(new Dimension(1280, 70));

		JPanel pnHeaderRow = new JPanel();
		pnHeaderRow.setOpaque(false);
		pnHeaderRow.setBackground(new Color(255, 255, 255));
		pnHeaderRow.setMaximumSize(new Dimension(32767, 50));
		pnHeaderRow.setMinimumSize(new Dimension(10, 50));
		pnHeaderRow.setPreferredSize(new Dimension(1352, 50));

		pnContent = new JPanel();
		pnContent.setBorder(new MatteBorder(1, 1, 1, 1, AppColors.COLOR_THEME));
		pnContent.setBackground(new Color(255, 255, 255));
		GroupLayout gl_pnContainer = new GroupLayout(pnContainer);
		gl_pnContainer.setHorizontalGroup(gl_pnContainer.createParallelGroup(Alignment.LEADING)
				.addComponent(pnHeader, GroupLayout.PREFERRED_SIZE, 1278, Short.MAX_VALUE)
				.addGroup(gl_pnContainer.createSequentialGroup().addGap(12)
						.addComponent(pnHeaderRow, GroupLayout.DEFAULT_SIZE, 1254, Short.MAX_VALUE).addGap(12))
				.addGroup(gl_pnContainer.createSequentialGroup().addContainerGap()
						.addComponent(pnContent, GroupLayout.DEFAULT_SIZE, 1254, Short.MAX_VALUE).addContainerGap()));
		gl_pnContainer
				.setVerticalGroup(
						gl_pnContainer.createParallelGroup(Alignment.LEADING)
								.addGroup(
										gl_pnContainer.createSequentialGroup()
												.addComponent(pnHeader, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addComponent(pnHeaderRow, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addComponent(pnContent, GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE)
												.addContainerGap()));

		JScrollPane scrollPane = new JScrollPane();
		GroupLayout gl_pnContent = new GroupLayout(pnContent);
		gl_pnContent.setHorizontalGroup(gl_pnContent.createParallelGroup(Alignment.LEADING).addComponent(scrollPane,
				GroupLayout.DEFAULT_SIZE, 1252, Short.MAX_VALUE));
		gl_pnContent.setVerticalGroup(gl_pnContent.createParallelGroup(Alignment.LEADING).addComponent(scrollPane,
				GroupLayout.DEFAULT_SIZE, 545, Short.MAX_VALUE));
		pnContent.setLayout(gl_pnContent);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

		pnContainerCard = new JPanel();
		scrollPane.setViewportView(pnContainerCard);
		pnContainerCard.setLayout(new BoxLayout(pnContainerCard, BoxLayout.Y_AXIS));

		pnHeaderRow.setLayout(new GridLayout(1, 0, 0, 0));

		JLabel lblSpeakerName = new JLabel("Nombre Ponente");
		lblSpeakerName.setBorder(new MatteBorder(0, 0, 0, 1, new Color(255, 255, 255)));
		lblSpeakerName.setOpaque(true);
		lblSpeakerName.setBackground(AppColors.COLOR_THEME);
		lblSpeakerName.setFont(new Font("sansserif", Font.BOLD, 18));
		lblSpeakerName.setHorizontalAlignment(SwingConstants.CENTER);
		lblSpeakerName.setForeground(new Color(255, 255, 255));
		pnHeaderRow.add(lblSpeakerName);

		JPanel pnHeaderRowRight = new JPanel();
		pnHeaderRowRight.setOpaque(false);
		pnHeaderRow.add(pnHeaderRowRight);
		pnHeaderRowRight.setLayout(new GridLayout(1, 0, 0, 0));

		JPanel pnTime = new JPanel();
		pnHeaderRowRight.add(pnTime);
		pnTime.setLayout(new GridLayout(0, 2, 0, 0));

		JLabel lblHeaderTimeTotal = new JLabel("Tiempo Total");
		lblHeaderTimeTotal.setOpaque(true);
		lblHeaderTimeTotal.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeaderTimeTotal.setForeground(Color.WHITE);
		lblHeaderTimeTotal.setFont(new Font("SansSerif", Font.BOLD, 16));
		lblHeaderTimeTotal.setBorder(new MatteBorder(0, 0, 0, 1, new Color(255, 255, 255)));
		lblHeaderTimeTotal.setBackground(AppColors.COLOR_THEME);
		pnTime.add(lblHeaderTimeTotal);

		JLabel lblHeaderTime = new JLabel("Tiempo Restante");
		pnTime.add(lblHeaderTime);
		lblHeaderTime.setBackground(AppColors.COLOR_THEME);
		lblHeaderTime.setOpaque(true);
		lblHeaderTime.setBorder(new MatteBorder(0, 0, 0, 1, new Color(255, 255, 255)));
		lblHeaderTime.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeaderTime.setFont(new Font("SansSerif", Font.BOLD, 16));
		lblHeaderTime.setForeground(Color.WHITE);

		JLabel lblHeaderControls = new JLabel("Controles");
		lblHeaderControls.setBackground(AppColors.COLOR_THEME);
		lblHeaderControls.setOpaque(true);
		lblHeaderControls.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeaderControls.setFont(new Font("sansserif", Font.BOLD, 18));
		lblHeaderControls.setForeground(Color.WHITE);
		pnHeaderRowRight.add(lblHeaderControls);
		pnHeader.setLayout(new GridLayout(1, 0, 0, 0));

		JLabel lblAvtime = new JLabel("Av-Time");
		lblAvtime.setIcon(new ImageIcon(AppIcon.getICON()));
		lblAvtime.setFont(new Font("sansserif", Font.BOLD | Font.ITALIC, 40));
		lblAvtime.setHorizontalAlignment(SwingConstants.CENTER);
		lblAvtime.setHorizontalTextPosition(SwingConstants.RIGHT);
		lblAvtime.setForeground(new Color(255, 255, 255));
		pnHeader.add(lblAvtime);

		pnBotonsAdd = new JPanel();
		pnHeader.add(pnBotonsAdd);
		pnBotonsAdd.setLayout(new GridLayout(0, 2));

		btnAddCountdown = new JButton("\u271A Countdown");
		btnAddCountdown.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnAddCountdown.setFont(AppFonts.BOLD_28);
		btnAddCountdown.setFocusPainted(false);
		btnAddCountdown.setForeground(AppColors.COLOR_BG);
		btnAddCountdown.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddCountdown.setForeground(Color.BLUE);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddCountdown.setForeground(AppColors.COLOR_BG);
			}
		});
		btnAddCountdown.addActionListener(this);
		pnBotonsAdd.add(btnAddCountdown);

		btnExtendDisplay = new JButton("\uD83D\uDDA5\uFE0F Extender Pantalla");
		btnExtendDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnExtendDisplay.setFont(AppFonts.BOLD_28);
		btnExtendDisplay.setFocusPainted(false);
		btnExtendDisplay.setForeground(AppColors.COLOR_BG);
		btnExtendDisplay.addActionListener(this);
		btnExtendDisplay.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnExtendDisplay.setForeground(Color.RED);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnExtendDisplay.setForeground(AppColors.COLOR_BG);
			}
		});
		pnBotonsAdd.add(btnExtendDisplay);
		pnContainer.setLayout(gl_pnContainer);

	}

	public void loadCountdownsCard() {
		List<JPanel> listCountdown = null;
		listCountdown = this.countdownController.getListCardCountdown();
		if (!listCountdown.isEmpty()) {
			for (JPanel cardCountdown : listCountdown) {
				pnContainerCard.add(cardCountdown);
			}
		}

		pnContainerCard.revalidate();
		pnContainerCard.repaint();
	}

	public void setCountdownController(CountdownController countdownController) {
		this.countdownController = countdownController;

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(btnAddCountdown)) {
			countdownController.showWindowCreateDialog();
		} else if (e.getSource().equals(btnExtendDisplay)) {
			countdownController.windowExtend();
		}
	}

	public void addCountdownPanel(JPanel cardCountdownPanel) {
		pnContainerCard.add(cardCountdownPanel);
		pnContainerCard.revalidate();
		pnContainerCard.repaint();
	}

	public void updateCardCountdown(CountdownModel countdownModel, CardCountdownBuilder cardCountdownBuilder) {
		cardCountdownBuilder.getTxtSpeakerName().setText(countdownModel.getSpeaker());
		String timeFormat = Process.formatTime(countdownModel.getMinutes(), countdownModel.getSeconds());
		cardCountdownBuilder.getTimeRemaining().setText(timeFormat);
		cardCountdownBuilder.getTimeTotal().setText(timeFormat);
	}

	public void deleteCountdownPanel(JPanel wrapperCountdown) {

		if (wrapperCountdown != null) {
			pnContainerCard.remove(wrapperCountdown);
			pnContainerCard.revalidate();
			pnContainerCard.repaint();
		} else {
			JOptionPane.showMessageDialog(null, "Error al eliminar la cuenta atras", "Error",
					JOptionPane.ERROR_MESSAGE);

		}
	}

	public int confirmDeleteCountdown() {
		return JOptionPane.showConfirmDialog(null, "¿Seguro que quieres eliminar la cuenta atras?", "Advertencia",
				JOptionPane.WARNING_MESSAGE);
	}

	public void errorDeleteCountdown() {
		JOptionPane.showMessageDialog(null, "Error al eliminar el countdown", "Error", JOptionPane.ERROR_MESSAGE);
	}

	public void showError(String error) {
		JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);

	}
}
