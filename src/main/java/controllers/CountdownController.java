package controllers;

import java.awt.Color;
import java.awt.GraphicsDevice;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.border.MatteBorder;

import dao.CountdownDao;
import helpers.Process;
import models.CountdownModel;
import views.WindowConfig;
import views.WindowCreateCountdownDialog;
import views.WindowTimer;
import views.WindowUpdateCountdownDialog;
import views.components.CardCountdownBuilder;

public class CountdownController {

	private WindowConfig windowConfig;
	private WindowTimer windowTimer;
	private WindowCreateCountdownDialog windowCreateCountdownDialog;
	private WindowUpdateCountdownDialog windowUpdateCountdownDialog;
	private CountdownDao countdownDao;
	private Timer countdownTimer;
	private int totalSeconds;
	private long endTimeMillis;
	private long remainingMillis;
	private boolean running = false;
	private boolean paused = false;
	private int idRunningCountdown = -1;
	private CardCountdownBuilder cardCountdownRunning;
	private JButton button;
	private ScheduledExecutorService scheduled;

	// Iniciar app
	public void initApp() {
		// Rellenar los countdown que hay en la bd
		windowConfig.loadCountdownsCard();
		// Configurar la pantalla del timer
		helpers.ScreenUtil.setWindowTimer(windowTimer);
		windowTimer.setVisible(true);
		setDateTimeWindowTimer();
		// Mostrar la ventana de configuracion
		windowConfig.setVisible(true);
		windowConfig.toFront();
	}

	public void showWindowCreateDialog() {
		windowCreateCountdownDialog.clearForm();
		windowCreateCountdownDialog.setVisible(true);
	}

	public int registerCountdown(CountdownModel countdownModel) throws SQLException {
		return countdownDao.registerCountdown(countdownModel);
	}

	public boolean updateCountdown(CountdownModel countdownModel) throws SQLException {
		return countdownDao.updateCountdown(countdownModel);
	}

	public void addCountdownPanel(CountdownModel countdownModel) {
		windowConfig.addCountdownPanel(new CardCountdownBuilder().build(countdownModel));

	}

	public void playCountdown(CardCountdownBuilder cardCountdownBuilder, JButton button) {
		if (!running && button.getText().equals("\u25B6")) {
			if (paused && cardCountdownBuilder.getId() != idRunningCountdown) {
				// Pausa de otra tarjeta: restaurarla a su valor original de la BD
				countdownTimer.stop();
				cardCountdownRunning.getTimeRemaining().setForeground(Color.RED);
				cardCountdownRunning.getBtnStop().setText("\u23F9");
				paused = false;
				finishCountdown();
			}
			cardCountdownBuilder.getBtnStop().setText("\u23F9");
			initCountdown(cardCountdownBuilder, button);
		} else if (running && cardCountdownBuilder.getId() == idRunningCountdown) {
			countdownTimer.stop();
			running = false;
			paused = true;
			cardCountdownBuilder.getBtnStop().setText("\u27F2");
			cardCountdownBuilder.getTimeRemaining().setForeground(Color.ORANGE);
			remainingMillis = endTimeMillis - System.currentTimeMillis();
			button.setText("\u25B6");
			button.setForeground(Color.GREEN);
		} else if (running && cardCountdownBuilder.getId() != idRunningCountdown) {
			// Paramos el countdown y restauramos la tarjeta anterior
			countdownTimer.stop();
			cardCountdownRunning.getTimeRemaining().setForeground(Color.RED);
			finishCountdown();
			// Iniciar el siguiente countdown
			initCountdown(cardCountdownBuilder, button);
		}
	}

	private CountdownModel getCountdownBd(int id) throws SQLException {
		return countdownDao.getCountdown(id);
	}

	private void initCountdown(CardCountdownBuilder cardCountdownBuilder, JButton button) {
		// Iniciar el siguiente countdown
		int minutes = Process.formatMinutes(cardCountdownBuilder.getTimeRemaining().getText());
		int seconds = Process.formatSeconds(cardCountdownBuilder.getTimeRemaining().getText());
		// Iniciar las variables del countdown
		totalSeconds = (minutes * 60) + seconds;
		if (!(paused && cardCountdownBuilder.getId() == idRunningCountdown)) {
			remainingMillis = totalSeconds * 1000L;
		}
		paused = false;
		endTimeMillis = System.currentTimeMillis() + remainingMillis;
		windowTimer.getPnCenter().setBorder(new MatteBorder(1, 0, 1, 0, new Color(239, 239, 239)));
		windowTimer.getLblSpeakerName().setText(cardCountdownBuilder.getTxtSpeakerName().getText());
		idRunningCountdown = cardCountdownBuilder.getId();
		cardCountdownRunning = cardCountdownBuilder;
		this.button = button;
		if (remainingMillis > 0) {
			button.setText("\u23F8");
			button.setForeground(Color.ORANGE);
			// Iniciar el countdown
			updateCountdownLabel();
			cardCountdownBuilder.getTimeRemaining().setForeground(Color.GREEN);
			startTimer();
		}
	}

	private void updateCountdownLabel() {
		int secondsTotal = (int) ((remainingMillis + 999) / 1000); // ceil → 1→0 = 1000 ms
		int minutes = secondsTotal / 60;
		int seconds = secondsTotal % 60;
		String time = Process.formatTime(minutes, seconds);
		if (!time.equals(windowTimer.getLblCountdown().getText())) {
			windowTimer.getLblCountdown().setText(time);
		}
		if (!time.equals(cardCountdownRunning.getTimeRemaining().getText())) {
			cardCountdownRunning.getTimeRemaining().setText(time);
		}

	}

	private void startTimer() {
		if (countdownTimer != null) {
			countdownTimer.stop();
		}
		// 100 ms: con intervalos mayores el cambio de segundo cae en un punto
		// aleatorio del intervalo y el display parece saltar de forma irregular
		countdownTimer = new Timer(100, e -> {
			remainingMillis = endTimeMillis - System.currentTimeMillis();
			if (remainingMillis <= 0) {
				remainingMillis = 0;
				updateCountdownLabel();
				countdownTimer.stop();
				cardCountdownRunning.getTimeRemaining().setForeground(Color.RED);
				running = false;
				paused = false;
				finishCountdown();
			} else {
				updateCountdownLabel();
			}

		});
		countdownTimer.start();
		running = true;
	}

	private void finishCountdown() {
		// Capturar referencias antes de que initCountdown pueda reasignarlas
		CardCountdownBuilder cardToRestore = cardCountdownRunning;
		JButton buttonToRestore = this.button;
		// Cambiamos el icono del botón de inmediato
		buttonToRestore.setText("\u25B6");
		buttonToRestore.setForeground(Color.GREEN);

		// Obtenemos el valor desde la bd fuera del EDT
		SwingWorker<CountdownModel, Void> worker = new SwingWorker<>() {
			@Override
			protected CountdownModel doInBackground() throws Exception {
				return getCountdownBd(cardToRestore.getId());
			}

			@Override
			protected void done() {
				try {
					CountdownModel countdown = get();
					if (countdown != null) {
						cardToRestore.getTimeRemaining()
								.setText(Process.formatTime(countdown.getMinutes(), countdown.getSeconds()));
					}
				} catch (Exception exc) {
					exc.printStackTrace();
					JOptionPane.showMessageDialog(null, "Error al obtener la cuenta atras", "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		};
		worker.execute();
	}

	public void stopCountdown(CardCountdownBuilder cardCountdownBuilder) {
		if ((running || paused) && cardCountdownBuilder.getId() == cardCountdownRunning.getId()) {
			if (countdownTimer != null) {
				countdownTimer.stop();
			}
			running = false;
			paused = false;
			cardCountdownRunning.getBtnStop().setText("\u23F9");
			cardCountdownRunning.getTimeRemaining().setForeground(Color.RED);
			// Cambiar el texto del countdown
			windowTimer.getPnCenter().setBorder(null);
			windowTimer.getLblCountdown().setText("");
			windowTimer.getLblSpeakerName().setText("");
			finishCountdown();
		}
	}

	public void editCountdown(CardCountdownBuilder cardCountdownBuilder) {

		if (!running) {
			windowUpdateCountdownDialog.fillForm(cardCountdownBuilder);
			windowUpdateCountdownDialog.setCardCountdownBuilder(cardCountdownBuilder);
			windowUpdateCountdownDialog.setVisible(true);
		} else if (running && cardCountdownBuilder.getId() != this.cardCountdownRunning.getId()) {
			windowUpdateCountdownDialog.fillForm(cardCountdownBuilder);
			windowUpdateCountdownDialog.setCardCountdownBuilder(cardCountdownBuilder);
			windowUpdateCountdownDialog.setVisible(true);
		} else {
			JOptionPane.showMessageDialog(windowConfig, "El countdown está reproduciendose y no se puede editar",
					"Informacion", JOptionPane.INFORMATION_MESSAGE);
		}
	}

	public void deleteCountdown(int id, CardCountdownBuilder cardCountdownBuilder) {
		boolean isRunningCard = cardCountdownRunning != null
				&& cardCountdownBuilder.getId() == cardCountdownRunning.getId();

		if (running && !isRunningCard) {
			// Hay un countdown en marcha, pero se puede borrar cualquier otra tarjeta
			confirmAndDelete(id, cardCountdownBuilder, false);
		} else if (!running) {
			// Nada en marcha (o en pausa): se puede borrar, incluida la tarjeta pausada
			confirmAndDelete(id, cardCountdownBuilder, isRunningCard);
		} else {
			JOptionPane.showMessageDialog(null, "El countdown se esta ejecutando, parelo si quiere eliminarlo",
					"Warning", JOptionPane.WARNING_MESSAGE);
		}
	}

	private void confirmAndDelete(int id, CardCountdownBuilder cardCountdownBuilder, boolean wasRunningCard) {
		if (windowConfig.confirmDeleteCountdown() != 0) {
			return;
		}
		if (!countdownDao.deleteCountdown(id)) {
			windowConfig.errorDeleteCountdown();
			return;
		}
		windowConfig.deleteCountdownPanel(cardCountdownBuilder.getWrapper());
		if (wasRunningCard) {
			resetRunningState();
		}
	}

	// Deja el coordinador limpio cuando la tarjeta que estaba en marcha se borra
	private void resetRunningState() {
		if (countdownTimer != null) {
			countdownTimer.stop();
		}
		running = false;
		paused = false;
		remainingMillis = 0;
		idRunningCountdown = -1;
		cardCountdownRunning = null;
		button = null;
		windowTimer.getPnCenter().setBorder(null);
		windowTimer.getLblCountdown().setText("");
		windowTimer.getLblSpeakerName().setText("");
	}

	public void updateCountdownContainer(CountdownModel countdownModel, CardCountdownBuilder cardCountdownBuilder) {

		if (paused && cardCountdownBuilder.getId() == idRunningCountdown) {
			int minutes = countdownModel.getMinutes();
			int seconds = countdownModel.getSeconds();
			// Iniciar las variables del countdown
			totalSeconds = (minutes * 60) + seconds;
			remainingMillis = totalSeconds * 1000L;
		}
		windowConfig.updateCardCountdown(countdownModel, cardCountdownBuilder);

	}

	public List<JPanel> getListCardCountdown() {
		List<JPanel> listCardCountdown = new ArrayList<>();
		List<CountdownModel> listCountdownModel = countdownDao.getListCountdownModel();
		if (!listCountdownModel.isEmpty()) {
			for (CountdownModel countdownModel : listCountdownModel) {
				listCardCountdown.add(new CardCountdownBuilder().build(countdownModel));
			}
		}
		return listCardCountdown;
	}

	public void setDateTimeWindowTimer() {
		scheduled = Executors.newSingleThreadScheduledExecutor();
		String dateTimeString = Process.getDateTimeFomat();
		windowTimer.setDateTime(dateTimeString);
		scheduled.scheduleAtFixedRate(() -> {
			String formatDateTime = Process.getDateTimeFomat();
			// Swing no es thread-safe: el label se actualiza en el EDT
			SwingUtilities.invokeLater(() -> windowTimer.setDateTime(formatDateTime));
		}, 0, 1, TimeUnit.MINUTES);
	}

	public void setWindowConfig(WindowConfig windowConfig) {
		this.windowConfig = windowConfig;
	}

	public void setWindowTimer(WindowTimer windowTimer) {
		this.windowTimer = windowTimer;
	}

	public void setWindowCreateCountdownDialog(WindowCreateCountdownDialog windowCreateCountdownDialog) {
		this.windowCreateCountdownDialog = windowCreateCountdownDialog;
	}

	public void setWindowUpdateCountdownDialog(WindowUpdateCountdownDialog windowUpdateCountdownDialog) {
		this.windowUpdateCountdownDialog = windowUpdateCountdownDialog;
	}

	public void setCountdownDao(CountdownDao countdownDao) {
		this.countdownDao = countdownDao;
	}

	public void windowExtend() {
		if (helpers.ScreenUtil.getScreenDevices().length == 1) {
			try {
				new ProcessBuilder("DisplaySwitch.exe", "/extend").start();
				moveWindowTimerToExtended();

			} catch (IOException ex) {
				windowConfig.showError("Error al extender la pantalla");

			}

		} else {
			windowConfig.showError("La pantalla ya esta extendida");
		}
	}

	private void moveWindowTimerToExtended() {
		SwingWorker<GraphicsDevice, Void> worker = new SwingWorker<>() {
			@Override
			protected GraphicsDevice doInBackground() {
				for (int i = 0; i < 8; i++) {
					GraphicsDevice secondary = helpers.ScreenUtil.getSecondaryDevice();
					if (secondary != null) {
						return secondary;
					}
					try {
						Thread.sleep(250);
					} catch (InterruptedException ex) {
						Thread.currentThread().interrupt();
						return null;
					}
				}
				return null;
			}

			@Override
			protected void done() {
				GraphicsDevice secondary;
				try {
					secondary = get();
				} catch (Exception ex) {
					ex.printStackTrace();
					return;
				}
				if (secondary != null) {
					helpers.ScreenUtil.positionWindowTimer(windowTimer, secondary, true);
				} else {
					windowConfig.showError("No se detecto el segundo monitor");
				}
			}
		};
		worker.execute();
	}

}
