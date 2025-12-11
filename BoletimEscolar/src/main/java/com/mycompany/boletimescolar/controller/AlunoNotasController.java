package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class AlunoNotasController {

    @FXML
    public void voltar() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoMenuView.fxml");
    }
}
