package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.AlunoDAO;
import com.mycompany.boletimescolar.model.Aluno;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class AlunoController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    private TableView<Aluno> tabela;

    @FXML
    private TableColumn<Aluno, Integer> colId;

    @FXML
    private TableColumn<Aluno, String> colNome;

    @FXML
    private TableColumn<Aluno, String> colCpf;

    private final AlunoDAO dao = new AlunoDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        carregar();
    }

    public void carregar() {
        tabela.setItems(FXCollections.observableArrayList(dao.buscarTodos()));
    }

    public void salvar() {
        Aluno a = new Aluno();
        a.setNome(txtNome.getText());
        a.setCpf(txtCpf.getText());
        dao.inserir(a);
        txtNome.clear();
        txtCpf.clear();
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
