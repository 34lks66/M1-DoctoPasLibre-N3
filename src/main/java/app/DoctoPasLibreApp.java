package app;

import controller.DoctoPasLibreController;
import javafx.application.Application;
import javafx.stage.Stage;
import service.AppSession;
import view.DoctoPasLibreView;

public class DoctoPasLibreApp extends Application {
    @Override
    public void start(Stage stage) {
        DoctoPasLibreView vue = new DoctoPasLibreView();
        DoctoPasLibreController controleur =
                new DoctoPasLibreController(stage, new AppSession(), vue);
        controleur.demarrer();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
