package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AdminMenuController {

    @FXML private Button btnUsuarios;
    @FXML private Button btnAlunos;
    @FXML private Button btnTurmas;
    @FXML private Button btnProfessores;
    @FXML private Button btnDisciplinas;
    @FXML private Button btnBoletim;
    @FXML private Button btnSair;

    @FXML
    public void abrirUsuarios() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/UsuarioView.fxml");
    }

    @FXML
    public void abrirAlunos() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoView.fxml");
    }

    @FXML
    public void abrirProfessores() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/ProfessorView.fxml");
    }

    @FXML
    public void abrirDisciplinas() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/DisciplinaView.fxml");
    }

    @FXML
    public void abrirTurmas() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/TurmaView.fxml");
    }

    @FXML
    public void abrirBoletim() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/BoletimView.fxml");
    }

    @FXML
    public void sair() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/LoginView.fxml");
    }
}
