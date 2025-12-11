package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.UsuarioDAO;
import com.mycompany.boletimescolar.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtSenha;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    public void entrar() {
        String user = txtUsuario.getText().trim();
        String pass = txtSenha.getText().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            System.out.println("Preencha usuário e senha.");
            return;
        }

        Usuario u = dao.buscarPorLogin(user, pass);

        if (u == null) {
            System.out.println("Login inválido.");
            return;
        }

        Session.setUsuario(u);

        Stage s = (Stage) txtUsuario.getScene().getWindow();
        Session.setStage(s);

        switch (u.getTipo().toUpperCase()) {
            case "ADMIN":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AdminMenuView.fxml");
                break;

            case "PROFESSOR":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/ProfessorMenuView.fxml");
                break;

            case "ALUNO":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoMenuView.fxml");
                break;

            default:
                System.out.println("Tipo de usuário desconhecido.");
        }
    }
}
