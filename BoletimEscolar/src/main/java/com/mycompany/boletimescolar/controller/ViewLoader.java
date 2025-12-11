package com.mycompany.boletimescolar.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.mycompany.boletimescolar.Session;

public class ViewLoader {

    public static void load(Stage stage, String resource) {
        try {
            Session.setStage(stage);

            FXMLLoader loader = new FXMLLoader(ViewLoader.class.getResource(resource));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            System.out.println("Erro ao carregar view: " + resource);
            e.printStackTrace();
        }
    }
}
