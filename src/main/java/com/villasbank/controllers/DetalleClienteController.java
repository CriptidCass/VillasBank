package com.villasbank.controllers;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Cliente;
import com.villasbank.models.Movimiento;
import com.villasbank.models.Rol;
import com.villasbank.models.User;
import com.villasbank.repository.ClienteConsultaRepositoryMySQL;
import com.villasbank.repository.ClienteRepositoryMySQL;
import com.villasbank.repository.MovimientoRepositoryMySQL;
import com.villasbank.service.DetalleClienteService;
import com.villasbank.service.DetalleClienteServiceImpl;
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
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;

public class DetalleClienteController {
    private static final String ICONO_VOLVER = "salir.png";
    private static final String ICONO_AVATAR = "usuario.png";

    private static final NumberFormat DINERO = NumberFormat.getCurrencyInstance(Locale.US);
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML private Label lblNombre, lblUsuario, lblCuenta, lblSaldo;
    @FXML private TableView<Movimiento> tabla;
    @FXML private TableColumn<Movimiento, String> colFecha, colTipo, colCantidad;
    @FXML private Button btnVolver, btnEliminar;
    @FXML private ImageView imgVolver, imgAvatar;

    private final DetalleClienteService detalleService;
    private Cliente cliente;

    public DetalleClienteController() {
        this(new DetalleClienteServiceImpl(
                new ClienteConsultaRepositoryMySQL(),
                new MovimientoRepositoryMySQL(),
                new ClienteRepositoryMySQL()));
    }

    public DetalleClienteController(DetalleClienteService detalleService) {
        this.detalleService = detalleService;
    }

    @FXML
    private void initialize() {
        User admin = Sesion.getUsuario();
        if (admin == null || admin.getRol() != Rol.ADMIN) {
            Platform.runLater(() -> navigator.ir("Login"));
            return;
        }

        if (Iconos.poner(imgVolver, ICONO_VOLVER)) btnVolver.setText("");
        Iconos.poner(imgAvatar, ICONO_AVATAR);

        colFecha.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(c.getValue().getFecha().format(FECHA)));
        colTipo.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(c.getValue().getTipo().getEtiqueta()));
        colCantidad.setCellValueFactory(c ->
                new ReadOnlyStringWrapper(formatear(c.getValue().getCantidad())));
        tabla.setPlaceholder(new Label("Sin movimientos"));

        btnEliminar.setDisable(true);

        try {
            cliente = detalleService.obtenerCliente(Sesion.getClienteSeleccionado());
            mostrarCliente();
        } catch (ValidacionException e) {
            Platform.runLater(() -> {
                mostrar(AlertType.WARNING, e.getMessage());
                ir("VistaAdmin");
            });
        } catch (RuntimeException e) {
            e.printStackTrace();
            Platform.runLater(() -> mostrar(AlertType.ERROR,
                    "No se pudo cargar al cliente. Revisa la conexión a la base de datos."));
        }
    }

    @FXML
    private void onEliminar() {
        if (cliente == null) return;

        Alert confirmar = new Alert(AlertType.CONFIRMATION);
        confirmar.setTitle("Eliminar cliente");
        confirmar.setHeaderText("¿Eliminar a " + cliente.getNombreCompleto() + "?");
        confirmar.setContentText("Se eliminarán su cuenta y su historial de movimientos. "
                + "Esta acción no se puede deshacer.");
        if (confirmar.showAndWait().filter(b -> b == ButtonType.OK).isEmpty()) return;

        try {
            detalleService.eliminarCliente(cliente);
        } catch (ValidacionException e) {
            mostrar(AlertType.WARNING, e.getMessage());
            return;
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.ERROR, "No se pudo eliminar. Revisa la conexión a la base de datos.");
            return;
        }

        new Alert(AlertType.INFORMATION, "Cliente eliminado.").showAndWait();
        ir("VistaAdmin");
    }

    @FXML
    private void onVolver() {
        ir("VistaAdmin");
    }

    private void mostrarCliente() {
        lblNombre.setText(cliente.getNombreCompleto());
        lblUsuario.setText("Usuario: " + cliente.getUsuario());
        lblCuenta.setText("Cuenta: " + cliente.getNumeroCuenta());
        lblSaldo.setText("Saldo: " + DINERO.format(cliente.getSaldo()));
        tabla.setItems(FXCollections.observableArrayList(
                detalleService.movimientosRecientes(cliente)));
        btnEliminar.setDisable(cliente.getSaldo().signum() != 0);
    }

    private String formatear(BigDecimal cantidad) {
        String signo = cantidad.signum() >= 0 ? "+" : "-";
        return signo + DINERO.format(cantidad.abs());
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