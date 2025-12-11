package com.mycompany.boletimescolar;

import javafx.application.Application;
import javafx.stage.Stage;
import com.mycompany.boletimescolar.controller.ViewLoader;

public class BoletimEscolar extends Application {

    @Override
    public void start(Stage stage) {
        ViewLoader.load(stage, "/com/mycompany/boletimescolar/view/LoginView.fxml");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
