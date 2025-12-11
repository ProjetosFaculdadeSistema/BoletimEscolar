package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.TurmaDAO;
import com.mycompany.boletimescolar.model.Turma;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class TurmaController {

    @FXML private TextField txtNome;
    @FXML private TableView<Turma> tabela;
    @FXML private TableColumn<Turma, Integer> colId;
    @FXML private TableColumn<Turma, String> colNome;

    private final TurmaDAO dao = new TurmaDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome")); // CORRIGIDO

        carregar();
    }

    public void carregar() {
        tabela.setItems(FXCollections.observableArrayList(dao.buscarTodos()));
    }

    public void salvar() {
        Turma t = new Turma();
        t.setNome(txtNome.getText());
        dao.inserir(t);

        txtNome.clear();
        carregar();
    }

    public void voltar() {
        Stage s = Session.getStage();
        String tipo = Session.getUsuario().getTipo().toUpperCase();

        switch (tipo) {
            case "ADMIN":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AdminMenuView.fxml");
                break;
            case "PROFESSOR":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/ProfessorMenuView.fxml");
                break;
            case "ALUNO":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoMenuView.fxml");
                break;
        }
    }
}
