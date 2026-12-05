package com.villasbank.controllers;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.User;
import com.villasbank.repository.CodigoRepositoryMySQL;
import com.villasbank.repository.CuentaRepositoryMySQL;
import com.villasbank.repository.DepositoRepositoryMySQL;
import com.villasbank.service.DepositoService;
import com.villasbank.service.DepositoServiceImpl;
import com.villasbank.util.Iconos;
import com.villasbank.util.Sesion;
import com.villasbank.util.navigator;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;

public class DepositoController {
    
    private static final String ICONO_VOLVER = "salir.png";

    @FXML private TextField txtCantidad,txtCodigo;
    @FXML private Label lblSms;
    @FXML private Button btnVolver;
    @FXML private ImageView imgVolver;

    private final DepositoService depositoService;
    private User usuario;
    private Alert avisoCodigo;

    public DepositoController() {
        this(new DepositoServiceImpl(
                new CuentaRepositoryMySQL(),
                new CodigoRepositoryMySQL(),
                new DepositoRepositoryMySQL()));
    }

    public DepositoController(DepositoService depositoService) {
        this.depositoService = depositoService;
    }

    @FXML 
    private void initialize(){
        usuario = Sesion.getUsuario();
        if (usuario == null){
            Platform.runLater(() -> navigator.ir("Login"));
            return;
        }
        if (Iconos.poner(imgVolver, ICONO_VOLVER)) btnVolver.setText("");

        lblSms.setText("Se enviará un código de verificación por SMS a tu teléfono (" + enmascarar(usuario.getTelefono()) + ").");

        Platform.runLater(this::enviarCodigo);
    }

        @FXML
    private void onReenviar() {
        txtCodigo.clear();
        enviarCodigo();
    }

    @FXML
    private void onConfirmar() {
        try {
            depositoService.depositar(usuario, txtCantidad.getText(), txtCodigo.getText());
        } catch (ValidacionException e) {
            mostrar(AlertType.WARNING, e.getMessage());
            return;
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo completar el depósito. Revisa la conexión a la base de datos.");
            return;
        }

        new Alert(AlertType.INFORMATION, "Depósito realizado con éxito.").showAndWait();
        ir("VistaUsuario");
    }

    @FXML
    private void onVolver() {
        ir("VistaUsuario");
    }

    private void enviarCodigo() {
    cerrarAviso();
    try {
        String codigo = depositoService.generarCodigo();

        avisoCodigo = new Alert(AlertType.INFORMATION);
        avisoCodigo.initModality(Modality.NONE); 
        if (txtCodigo.getScene() != null)
            avisoCodigo.initOwner(txtCodigo.getScene().getWindow()); 
            avisoCodigo.setTitle("Mensaje SMS (Imagina que sí es unu)");
            avisoCodigo.setHeaderText("Tu código de verificación");
            avisoCodigo.setContentText(codigo + "\n\nVence en "
                + DepositoService.MINUTOS_VIGENCIA + " minutos.");
            avisoCodigo.show();
    } catch (RuntimeException e) {
        e.printStackTrace();
        mostrar(AlertType.ERROR, "No se pudo generar el código. Revisa la conexión a la base de datos.");
    }
    }

    private void cerrarAviso() {
        if (avisoCodigo != null) {
            avisoCodigo.close();
            avisoCodigo = null;
        }
    }

    private String enmascarar(String telefono) {
        if (telefono == null || telefono.length() < 4) return "****";
        return "**** " + telefono.substring(telefono.length() - 4);
    }

    private void ir(String vista) {
        cerrarAviso();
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
