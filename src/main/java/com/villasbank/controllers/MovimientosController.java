package com.villasbank.controllers;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import com.villasbank.models.Movimiento;
import com.villasbank.models.User;
import com.villasbank.repository.CuentaRepositoryMySQL;
import com.villasbank.repository.MovimientoRepositoryMySQL;
import com.villasbank.service.MovimientoService;
import com.villasbank.service.MovimientoServiceImpl;
import com.villasbank.util.Iconos;
import com.villasbank.util.Sesion;
import com.villasbank.util.navigator;
import javafx.application.Platform;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;

public class MovimientosController {

    private static final String ICONO_VOLVER = "salir.png";
    private static final NumberFormat DINERO = NumberFormat.getCurrencyInstance(Locale.US);
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML private TableView<Movimiento> tabla;
    @FXML private TableColumn<Movimiento, String> colFecha, colTipo, colCantidad, colDestinatario;
    @FXML private Label lblPie;
    @FXML private Button btnVolver;
    @FXML private ImageView imgVolver;

    private final MovimientoService movimientoService;
    private User usuario;

    public MovimientosController() {
        this(new MovimientoServiceImpl(
                new CuentaRepositoryMySQL(),
                new MovimientoRepositoryMySQL()));
    }

    public MovimientosController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @FXML
    private void initialize() {
        usuario = Sesion.getUsuario();
        if (usuario == null) {
            Platform.runLater(() -> navigator.ir("Login"));
            return;
        }
        if (Iconos.poner(imgVolver, ICONO_VOLVER)) btnVolver.setText("");

        colFecha.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(c.getValue().getFecha().format(FECHA)));
        colTipo.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(c.getValue().getTipo().getEtiqueta()));
        colCantidad.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(formatear(c.getValue().getCantidad())));
        colDestinatario.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(c.getValue().getDestinatario()));

        tabla.setPlaceholder(new Label(""));
        cargar();
    }

    @FXML
    private void onVolver() {
        try {
            navigator.ir("VistaUsuario");
        } catch (RuntimeException e) {
            e.printStackTrace();
            new Alert(AlertType.ERROR, "No se pudo abrir la pantalla.").show();
        }
    }

    private void cargar() {
        try {
            List<Movimiento> lista = movimientoService.obtenerMovimientos(usuario);
            tabla.setItems(FXCollections.observableArrayList(lista));

            if (lista.isEmpty()) {
                lblPie.setText("Aún no tienes movimientos");
            } else if (lista.size() >= MovimientoService.LIMITE) {
                lblPie.setText("Mostrando tus últimos " + MovimientoService.LIMITE + " movimientos");
            } else {
                lblPie.setText("Sin más movimientos");
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
            lblPie.setText("No se pudieron cargar los movimientos");
            Platform.runLater(() -> new Alert(AlertType.ERROR,
                    "No se pudo consultar unu").show());
        }
    }

    private String formatear(BigDecimal cantidad) {
        String signo = cantidad.signum() >= 0 ? "+" : "-";
        return signo + DINERO.format(cantidad.abs());
    }
}