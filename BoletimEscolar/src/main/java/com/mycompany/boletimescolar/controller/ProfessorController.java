package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.ProfessorDAO;
import com.mycompany.boletimescolar.model.Professor;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class ProfessorController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEspecialidade;
    @FXML private TableView<Professor> tabela;
    @FXML private TableColumn<Professor, Integer> colId;
    @FXML private TableColumn<Professor, String> colNome;
    @FXML private TableColumn<Professor, String> colEspecialidade;

    private final ProfessorDAO dao = new ProfessorDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEspecialidade.setCellValueFactory(new PropertyValueFactory<>("especialidade"));
        carregar();
    }

    public void carregar() {
        tabela.setItems(FXCollections.observableArrayList(dao.buscarTodos()));
    }

    public void salvar() {
        Professor p = new Professor();
        p.setNome(txtNome.getText());
        p.setEspecialidade(txtEspecialidade.getText());

        dao.inserir(p);

        txtNome.clear();
        txtEspecialidade.clear();
        carregar();
    }

    public void voltar() {
        Stage s = (Stage) txtNome.getScene().getWindow();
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
