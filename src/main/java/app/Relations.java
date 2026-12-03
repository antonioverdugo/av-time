package app;

import controllers.CountdownController;
import dao.CountdownDao;
import views.WindowConfig;
import views.WindowCreateCountdownDialog;
import views.WindowTimer;
import views.WindowUpdateCountdownDialog;
import views.components.BtnsBuilder;

public class Relations {

	protected void init() {
		/**
		 * Se instancian las clases que sean únicas
		 */
		WindowConfig windowConfig = new WindowConfig();
		WindowTimer windowTimer = new WindowTimer();
		WindowCreateCountdownDialog windowCreateCountdownDialog = new WindowCreateCountdownDialog(windowConfig, true);
		WindowUpdateCountdownDialog windowUpdateCountdownDialog = new WindowUpdateCountdownDialog(windowConfig, true);
		CountdownDao countdownDao = new CountdownDao();
		CountdownController countdownController = new CountdownController();

		/**
		 * Se establecen las relaciones entre las clases con controlador
		 */
		windowConfig.setCountdownController(countdownController);
		windowCreateCountdownDialog.setCountdownController(countdownController);
		windowUpdateCountdownDialog.setCountdownController(countdownController);
		BtnsBuilder.setCountdownController(countdownController);

		/**
		 * Se establecen las relaciones con la clase coordinador
		 */

		countdownController.setWindowConfig(windowConfig);
		countdownController.setWindowTimer(windowTimer);
		countdownController.setWindowCreateCountdownDialog(windowCreateCountdownDialog);
		countdownController.setWindowUpdateCountdownDialog(windowUpdateCountdownDialog);
		countdownController.setCountdownDao(countdownDao);

		// Iniciar programa

		countdownController.initApp();

	}

}
