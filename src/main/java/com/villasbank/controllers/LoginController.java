package com.villasbank.controllers;

import com.villasbank.service.AuthService;
import com.villasbank.service.AuthServiceImpl;
import com.villasbank.service.CodigoAdminServiceImpl;
import com.villasbank.util.DialogoCodigo;

import java.util.Optional;

import com.villasbank.models.Rol;
import com.villasbank.models.User;
import com.villasbank.repository.UserRepositoryMySQL;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;


public class LoginController {
    
    //Login Controller
    @FXML private TextField txtUser;
    @FXML private PasswordField txtPassword;

    private final AuthService authService;

    public LoginController() {
    this(new AuthServiceImpl(new UserRepositoryMySQL(), new CodigoAdminServiceImpl()));
}

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @FXML 
    private void onLogin(){
        try {
        Optional<User> user = authService.login(txtUser.getText(), txtPassword.getText());
        if (user.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Usuario o contraseña incorrectos").show();
            return;
        }

        if (user.get().getRol() == Rol.ADMIN) {
            Optional<String> codigo = DialogoCodigo.pedir(txtUser.getScene().getWindow());
            if (codigo.isEmpty() || !authService.validarCodigoAdmin(codigo.get())) {
                new Alert(Alert.AlertType.ERROR, "Código de administrador incorrecto").show();
                return;
            }
            // Navegador.ir("PanelAdmin");
        } else {
            // Navegador.ir("Movimientos");
        }
    } catch (RuntimeException e) {
        new Alert(Alert.AlertType.ERROR, "Error de conexión con la base de datos").show();
    }
    }

    /* 
    public void goToPtoductsView(ActionEvent e){
        Navigator.goTO(e, "products_view"); 
    } */
}
