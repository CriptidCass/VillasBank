package com.villasbank.controllers;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Destinatario;
import com.villasbank.models.User;
import com.villasbank.repository.CuentaRepositoryMySQL;
import com.villasbank.repository.TransferenciaRepositoryMySQL;
import com.villasbank.service.TransferenciaService;
import com.villasbank.service.TransferenciaServiceImpl;
import com.villasbank.util.Iconos;
import com.villasbank.util.NumeroCuenta;
import com.villasbank.util.Sesion;
import com.villasbank.util.navigator;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class TransferenciaController {

    private static final String ICONO_VOLVER = "salir.png";
    private static final NumberFormat DINERO = NumberFormat.getCurrencyInstance(Locale.US);

    @FXML private TextField txtDestinatario, txtCantidad;
    @FXML private Button btnVolver;
    @FXML private ImageView imgVolver;

    private final TransferenciaService transferenciaService;
    private User usuario;

    public TransferenciaController() {
        this(new TransferenciaServiceImpl(
                new CuentaRepositoryMySQL(),
                new TransferenciaRepositoryMySQL()));
    }

    public TransferenciaController(TransferenciaService transferenciaService) {
        this.transferenciaService = transferenciaService;
    }

    @FXML
    private void initialize() {
        usuario = Sesion.getUsuario();
        if (usuario == null) {
            Platform.runLater(() -> navigator.ir("Login"));
            return;
        }
        if (Iconos.poner(imgVolver, ICONO_VOLVER)) btnVolver.setText("");
    }

    @FXML
    private void onContinuar() {
        Destinatario destino;
        BigDecimal monto;

        try {
            destino = transferenciaService.buscarDestinatario(usuario, txtDestinatario.getText());
            monto = transferenciaService.validarMonto(txtCantidad.getText());
        } catch (ValidacionException e) {
            mostrar(AlertType.WARNING, e.getMessage());
            return;
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo consultar. Revisa la conexión a la base de datos.");
            return;
        }
        if (!confirmar(destino, monto)) return;
        try {
            transferenciaService.transferir(usuario, destino, monto);
        } catch (ValidacionException e) {
            mostrar(AlertType.WARNING, e.getMessage());
            return;
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo completar la transferencia. Revisa la conexión a la base de datos.");
            return;
        }

        new Alert(AlertType.INFORMATION, "Transferencia realizada con éxito.").showAndWait();
        ir("VistaUsuario");
    }

    @FXML
    private void onVolver() {
        ir("VistaUsuario");
    }

    private boolean confirmar(Destinatario destino, BigDecimal monto) {
        Alert alerta = new Alert(AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar transferencia");
        alerta.setHeaderText("¿Transferir " + DINERO.format(monto) + "?");
        alerta.setContentText("Destinatario: " + destino.getNombreCompleto()
                + " (" + destino.getUsuario() + ")"
                + "\nCuenta: " + NumeroCuenta.enmascarar(destino.getNumeroCuenta()));
        return alerta.showAndWait().filter(b -> b == ButtonType.OK).isPresent();
    }

    private void ir(String vista) {
        try {
            navigator.ir(vista);
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo abrir la pantalla.");
        }
    }

    private void mostrar(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).show();
    }
}