package com.villasbank.controllers;

import com.villasbank.service.AuthService;
import com.villasbank.service.AuthServiceImpl;
import com.villasbank.service.CodigoAdminServiceImpl;
import com.villasbank.util.DialogoCodigo;
import com.villasbank.util.Sesion;
import com.villasbank.util.navigator;

import java.util.Optional;

import com.villasbank.models.Rol;
import com.villasbank.models.User;
import com.villasbank.repository.UserRepositoryMySQL;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Alert.AlertType;


public class LoginController {
    
    //Login Controller
    @FXML private TextField txtUser;
    @FXML private PasswordField txtPassword;
    @FXML private TextField txtPasswordVisible;
    @FXML private CheckBox chkMostrar;

    private final AuthService authService;

    public LoginController() {
    this(new AuthServiceImpl(new UserRepositoryMySQL(), new CodigoAdminServiceImpl()));
}

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @FXML
        private void onMostrarPassword() {
        boolean mostrar = chkMostrar.isSelected();
        if (mostrar) {
            txtPasswordVisible.setText(txtPassword.getText());
        } else {
        txtPassword.setText(txtPasswordVisible.getText());
        }

        txtPasswordVisible.setVisible(mostrar);
        txtPasswordVisible.setManaged(mostrar);
        txtPassword.setVisible(!mostrar);
        txtPassword.setManaged(!mostrar);
    }

    @FXML 
    private void onLogin() {
        Optional<User> user;
        try {
            String password = chkMostrar.isSelected()
                    ? txtPasswordVisible.getText()
                    : txtPassword.getText();
            user = authService.login(txtUser.getText(), password);
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "Error de conexión con la base de datos");
            return;
        }

        if (user.isEmpty()) {
            mostrar(AlertType.ERROR, "Usuario o contraseña incorrectos");
            return;
        }

        if (user.get().getRol() == Rol.ADMIN) {
            Optional<String> codigo = DialogoCodigo.pedir(txtUser.getScene().getWindow());
            if (codigo.isEmpty() || !authService.validarCodigoAdmin(codigo.get())) {
                mostrar(AlertType.ERROR, "Código de administrador incorrecto");
                return;
            }
        }

        Sesion.iniciar(user.get());

        try {
            if (user.get().getRol() == Rol.ADMIN) {
                mostrar(AlertType.INFORMATION, "Bienvenido, Admin 0w0");
            }else {
                navigator.ir("VistaUsuario");
            }
        } catch (Exception e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo abrir la pantalla principal");
        }
    }

    @FXML
    private void onRegistro() {
        try {
            navigator.ir("Register");
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo abrir la pantalla de registro.");
        }
    }

    private void mostrar(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).show();
    }

}
