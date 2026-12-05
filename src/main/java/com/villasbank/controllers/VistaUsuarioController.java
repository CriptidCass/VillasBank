package com.villasbank.controllers;

import java.text.NumberFormat;
import java.util.Locale;

import java.io.InputStream;

import com.villasbank.models.Cuenta;
import com.villasbank.models.User;
import com.villasbank.repository.CuentaRepositoryMySQL;
import com.villasbank.service.CuentaService;
import com.villasbank.service.CuentaServiceImpl;
import com.villasbank.util.NumeroCuenta;
import com.villasbank.util.Sesion;
import com.villasbank.util.navigator;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class VistaUsuarioController {
    
    //iconos, aqui se van a asignar assets
    private static final String ICONO_MENU = "menu.png";
    private static final String ICONO_SALIR = "salir.png";
    private static final String ICONO_OJO = "ojo.png";
    private static final String ICONO_OJO_OCULTO = "esconder.png";
    private static final String ICONO_TRANSFERIR = "etiqueta.png";
    private static final String ICONO_DEPOSITAR = "flecha-hacia-abajo.png";
    private static final String ICONO_MOVIMIENTOS = "igualada.png";

    private static final NumberFormat DINERO = NumberFormat.getCurrencyInstance(Locale.US);

    @FXML private Label lblSaludo, lblSaldo, lblCuenta;
    @FXML private Button btnMenu, btnSalir, btnOjo;
    @FXML private ImageView imgMenu, imgSalir, imgOjo, imgTransferir, imgDepositar, imgMovimientos;

    private final CuentaService cuentaService;
    private Cuenta cuenta;
    private boolean cuentaVisible = false;

    public VistaUsuarioController(){
        this(new CuentaServiceImpl(new CuentaRepositoryMySQL()));
    }

    public VistaUsuarioController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    //aquí se va a diferir para no va a cambiar de pantalla mientras aún esta cargando
    @FXML 
    private void initialize() {

        User usuario = Sesion.getUsuario();
        if (usuario == null) {
            Platform.runLater(() -> navigator.ir("Login"));
            return;
        } 

        if(ponerIcono(imgMenu, ICONO_MENU)) btnMenu.setText("");
        if(ponerIcono(imgSalir, ICONO_SALIR)) btnSalir.setText("");
        ponerIcono(imgTransferir, ICONO_TRANSFERIR);
        ponerIcono(imgDepositar, ICONO_DEPOSITAR);
        ponerIcono(imgMovimientos, ICONO_MOVIMIENTOS);

        lblSaludo.setText("Hola, " + usuario.getNombre() + " " + usuario.getApellido());

        try {
            cuenta = cuentaService.obtenerCuentaDe(usuario).orElse(null);
        }catch (RuntimeException e) {
            e.printStackTrace();
            Platform.runLater(() -> mostrar(AlertType.ERROR,"No se pudo cargar tu cuenta, revisa la conexión"));
        }
        actualizarCuenta();
    }

    @FXML 
    private void onToggleCuenta() {
        cuentaVisible = !cuentaVisible;
        actualizarCuenta();
    }

    @FXML 
    private void onMenu() {
        mostrar(AlertType.INFORMATION, "Cambiar nombre de usuario: Trabajamos en esta función aún. unu");
    }

    @FXML 
    private void onSalir() {
        Sesion.cerrar();
        ir("Login");
    }

    @FXML private void onTransferir() { ir("Transferencia"); }
    @FXML private void onDepositar() { ir("Deposito"); }
    @FXML private void onMovimientos() { ir("Movimientos"); }

    private void actualizarCuenta() {
        if (cuenta == null) {
            lblSaldo.setText(DINERO.format(0));
            lblCuenta.setText("Cuenta: sin alguna cuenta asignada");
            btnOjo.setDisable(true);
            return;
        }
        lblSaldo.setText(DINERO.format(cuenta.getSaldo()));
        String numero = cuentaVisible ? cuenta.getNumero() : NumeroCuenta.enmascarar(cuenta.getNumero());
        lblCuenta.setText("Cuenta: " + numero);

        boolean hayIcono = ponerIcono(imgOjo, cuentaVisible ? ICONO_OJO_OCULTO : ICONO_OJO);
        btnOjo.setText(hayIcono ? "" : (cuentaVisible ? "Ocultar" : "Ver"));
    }

    private boolean ponerIcono(ImageView vista, String archivo) {
        InputStream in = getClass().getResourceAsStream("/assets/icons/" + archivo);
        if (in == null) return false;
        vista.setImage(new Image(in));
        return true;
    }

    private void ir(String vista) {
        try {
            navigator.ir(vista);
        } catch (Exception e) {
            e.printStackTrace();
            mostrar(AlertType.INFORMATION, "Esta pantalla aún no está disponible.");
        }
    }

    private void mostrar(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).show();
    }

}