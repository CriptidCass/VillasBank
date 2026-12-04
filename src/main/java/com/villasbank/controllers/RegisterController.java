package com.villasbank.controllers;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.RegistroRequest;
import com.villasbank.models.User;
import com.villasbank.models.Rol;
import com.villasbank.repository.UserRepositoryMySQL;
import com.villasbank.repository.ClienteRepositoryMySQL;
import com.villasbank.service.*;
import com.villasbank.util.DialogoCodigo;
import com.villasbank.util.navigator;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class RegisterController {

    @FXML private TextField txtUsuario, txtNombre, txtApellido, txtCorreo, txtTelefono;
    @FXML private PasswordField txtPassword, txtConfirmar;

    private final RegistroService registroService;

    public RegisterController() {
        this(new RegistroServiceImpl(new UserRepositoryMySQL(), new ClienteRepositoryMySQL() ,new CodigoAdminServiceImpl()));
    }

    public RegisterController(RegistroService registroService) {
        this.registroService = registroService;
    }
@FXML
private void onRegistrar() {
    User nuevo;
    try {
        String codigo = null;
        if (registroService.esCorreoAdmin(txtCorreo.getText())) {
            codigo = DialogoCodigo.pedir(txtCorreo.getScene().getWindow()).orElse(null);
        }
        RegistroRequest datos = new RegistroRequest(
            txtUsuario.getText(), txtNombre.getText(), txtApellido.getText(),
            txtCorreo.getText(), txtTelefono.getText(),
            txtPassword.getText(), txtConfirmar.getText(), codigo);

        nuevo = registroService.registrar(datos);

    } catch (ValidacionException e) {
        mostrar(AlertType.WARNING, e.getMessage());
        return;
    } catch (RuntimeException e) {
        e.printStackTrace();
        mostrar(AlertType.ERROR, "No se pudo guardar. Revisa la conexión a la base de datos.");
        return;
    }

    String extra = nuevo.getRol() == Rol.CLIENTE ? "\nTu cuenta bancaria ya fue abierta." : "";
    new Alert(AlertType.INFORMATION, "Cuenta creada como " + nuevo.getRol() + extra).showAndWait();
    irALogin();
}

@FXML
private void onVolver() { irALogin(); }

private void irALogin() {
    try {
        navigator.ir("Login");
    } catch (RuntimeException e) {
        e.printStackTrace(); 
        mostrar(AlertType.ERROR, "No se pudo abrir la pantalla de inicio de sesión.");
    }
}

    private void mostrar(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).show();
    }
}