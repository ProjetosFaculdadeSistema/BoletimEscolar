package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class ProfessorMenuController {

    @FXML
    public void abrirTurmas() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/TurmaView.fxml");
    }

    @FXML
    public void abrirAlunos() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoView.fxml");
    }

    @FXML
    public void abrirLancamentoNotas() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/NotaView.fxml");
    }

    @FXML
    public void sair() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/LoginView.fxml");
    }
}
