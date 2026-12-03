package com.villasbank.controllers;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.RegistroRequest;
import com.villasbank.models.User;
import com.villasbank.repository.UserRepositoryMySQL;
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
        this(new RegistroServiceImpl(new UserRepositoryMySQL(), new CodigoAdminServiceImpl()));
    }

    public RegisterController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @FXML
    private void onRegistrar() {
        try {
            String codigo = null;
            if (registroService.esCorreoAdmin(txtCorreo.getText())) {
                codigo = DialogoCodigo.pedir(txtCorreo.getScene().getWindow()).orElse(null);
            }
            RegistroRequest datos = new RegistroRequest(
                txtUsuario.getText(), txtNombre.getText(), txtApellido.getText(),
                txtCorreo.getText(), txtTelefono.getText(),
                txtPassword.getText(), txtConfirmar.getText(), codigo);

            User nuevo = registroService.registrar(datos);
            mostrar(AlertType.INFORMATION, "Cuenta creada como " + nuevo.getRol());
            navigator.ir("Login");

        } catch (ValidacionException e) {
            mostrar(AlertType.WARNING, e.getMessage());
        } catch (RuntimeException e) {
            mostrar(AlertType.ERROR, "No se pudo guardar. Revisa la conexión a la base de datos.");
        }
    }

    @FXML
    private void onVolver() { navigator.ir("Login"); }

    private void mostrar(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).show();
    }
}