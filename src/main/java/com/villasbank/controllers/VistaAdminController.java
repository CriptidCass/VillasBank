package com.villasbank.controllers;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import com.villasbank.models.Cliente;
import com.villasbank.models.Rol;
import com.villasbank.models.User;
import com.villasbank.repository.ClienteConsultaRepositoryMySQL;
import com.villasbank.service.ClienteService;
import com.villasbank.service.ClienteServiceImpl;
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
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class VistaAdminController {

    private static final String ICONO_MENU = "menu.png";
    private static final String ICONO_SALIR = "salir.png";
    private static final String ICONO_VER = "eye.png";

    private static final NumberFormat DINERO = NumberFormat.getCurrencyInstance(Locale.US);

    @FXML private TextField txtBuscar;
    @FXML private TableView<Cliente> tabla;
    @FXML private TableColumn<Cliente, String> colUsuario, colCuenta, colSaldo;
    @FXML private TableColumn<Cliente, Void> colAcciones;
    @FXML private Label lblConteo;
    @FXML private Button btnMenu, btnSalir;
    @FXML private ImageView imgMenu, imgSalir;

    private final ClienteService clienteService;

    public VistaAdminController() {
        this(new ClienteServiceImpl(new ClienteConsultaRepositoryMySQL()));
    }

    public VistaAdminController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @FXML
    private void initialize() {
        User admin = Sesion.getUsuario();
        if (admin == null || admin.getRol() != Rol.ADMIN) {
            Platform.runLater(() -> navigator.ir("Login"));
            return;
        }

        if (Iconos.poner(imgMenu, ICONO_MENU)) btnMenu.setText("");
        if (Iconos.poner(imgSalir, ICONO_SALIR)) btnSalir.setText("");

        colUsuario.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getUsuario()));
        colCuenta.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNumeroCuenta()));
        colSaldo.setCellValueFactory(c -> new ReadOnlyStringWrapper(DINERO.format(c.getValue().getSaldo())));
        colAcciones.setCellFactory(col -> new CeldaVer());

        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> cargar(nuevo));
        cargar("");
    }

    @FXML
    private void onMenu() {
        mostrar(AlertType.INFORMATION, "Cambiar nombre de usuario: función aún no disponible.");
    }

    @FXML
    private void onSalir() {
        Sesion.cerrar();
        ir("Login");
    }

    private void cargar(String texto) {
        try {
            List<Cliente> lista = clienteService.buscarClientes(texto);
            tabla.setItems(FXCollections.observableArrayList(lista));

            if (lista.isEmpty()) {
                lblConteo.setText("Sin resultados");
            } else {
                lblConteo.setText(lista.size() + (lista.size() == 1 ? " cliente" : " clientes"));
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
            lblConteo.setText("No se pudieron cargar los clientes");
        }
    }

    private void verDetalle(Cliente cliente) {
        if (cliente == null) return;
        Sesion.seleccionarCliente(cliente.getIdUsuario());
        ir("DetalleCliente");
    }

    private void ir(String vista) {
        try {
            navigator.ir(vista);
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrar(AlertType.INFORMATION, "Esta pantalla aún no está disponible.");
        }
    }

    private void mostrar(AlertType tipo, String mensaje) {
        new Alert(tipo, mensaje).show();
    }

    private class CeldaVer extends TableCell<Cliente, Void> {

        private final Button boton = new Button("Ver");
        private final ImageView icono = new ImageView();

        CeldaVer() {
            boton.getStyleClass().add("btn-icono");
            icono.setFitWidth(22);
            icono.setPreserveRatio(true);
            if (Iconos.poner(icono, ICONO_VER)) {
                boton.setText("");
                boton.setGraphic(icono);
            }
            boton.setOnAction(e -> verDetalle(getTableRow().getItem()));
        }

        @Override
        protected void updateItem(Void item, boolean vacia) {
            super.updateItem(item, vacia);
            setGraphic(vacia ? null : boton);
        }
    }
}