package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class AlunoMenuController {

    @FXML
    public void abrirDisciplinas() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoDisciplinasView.fxml");
    }

    @FXML
    public void abrirNotas() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoNotasView.fxml");
    }

    @FXML
    public void abrirBoletim() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoBoletimView.fxml"); // CORRIGIDO
    }

    @FXML
    public void sair() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/LoginView.fxml");
    }
}
