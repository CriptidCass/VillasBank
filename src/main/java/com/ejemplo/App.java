package com.ejemplo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.sql.Connection;

import com.ejemplo.DataBase.DBConnect;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        try {
            Connection connection = DBConnect.connect();
            System.out.println("La conexion fue exitosa.");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("No se logro la coneccion unu");
        }

        /* 
        VBox layout = new VBox();
        layout.setSpacing(15);
        layout.setAlignment(Pos.CENTER);

        Label lblname = new Label();
        lblname.setText("Nombre: ");
        TextField inputName = new TextField();

        Label lblEmail = new Label();
        lblEmail.setText("Correo: ");
        TextField inputEmail = new TextField();

        Label lblPhone = new Label();
        lblPhone.setText("Telefono: ");
        TextField inputPhone = new TextField();

        Label lblPassword = new Label();
        lblPassword.setText("Contraseña: ");
        TextField inputPassword = new TextField();

        Label lblPassword2 = new Label();
        lblPassword2.setText("Confirmar Contraseña: ");
        TextField inputPassword2 = new TextField();
        
        Button btnSave = new Button("Guardar");
        btnSave.setOnAction(e ->{
            btnSave.setDisable(true);
            Alert notification = new Alert(Alert.AlertType.ERROR);
            Alert successNotification = new Alert(Alert.AlertType.INFORMATION);
            String name = inputName.getText().toLowerCase().trim();
            String validate = "^[a-z]+$";

            if (name.length() < 3 || name.length() > 20 || !name.matches(validate)) {
                notification.setTitle("Error en el nombre");
                notification.setContentText("El nombre que ingresaste es invalido, recuerda que solo se aceptan nombres mayores de caracteres y de 20 caracteres del abecedario, no se aceptan caracteres especiales");
                notification.showAndWait();
                btnSave.setDisable(false);
                return ;
            }
            String password = inputPassword.getText();
            String password2 = inputPassword2.getText();
            String regexPwd = "^(?=.[a-z])(?=.[A-Z])(?=.\\\\d)(?=.[@$!%?&])[A-Za-z\\\\d@$!%?&]{8,}$";
            if (!password.matches(regexPwd) || !password.equals(password2)) {
                notification.setTitle("Contraseña Invalida");
                notification.setContentText("La contraseña no cumple con los requerimientos basicos, recuerda que solo se aceptan nombres mayores de caracteres y de 20 caracteres del abecedario, no se aceptan caracteres especiales");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }

            //correo electronico, la lógica se hará bajo la lógica antigua porque no quiero arruinar lo nuevo :b
            //Creditos de donde saque lo de email: https://es.stackoverflow.com/questions/236517/programa-que-verifique-si-un-correo-electronico-escrito-por-teclado-es-valido-ja
            String setEmail = inputEmail.getText();
            if (!setEmail.contains("@") && (!setEmail.contains(".com") || !setEmail.contains(".jpg"))) { //la logica es muy simple y la verdad no tiene un orden como example ya que solo son contains, asi que yo podria poner .com@holauwu y estaria correcto
                notification.setTitle("Email no valido");
                notification.setContentText("El email debe contener esta estructura --example@gmail.com");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }

            //numero de telefono, esta vez debere aplicar un regex
            String setTelefono = inputPhone.getText();
            String phoneRegex = "^[0-9]{10}$"; // la logica del regex que agarré del navegador es que solo permite caracteres del 1 al 9, tambien limita a 10 digitos en teoria
            if (!setTelefono.matches(phoneRegex) && setTelefono.length() != 10){ //si el usuario se lo pasa por los cojones, añadimos otra barrera
                notification.setTitle("Tu numero no esta correcto, Pleb");
                notification.setContentText("Por normas implementadas en ya no me acuerdo el numero telefonico debe contener 10 digitos");
                notification.showAndWait();
                btnSave.setDisable(false);
                return;
            }
            //Aqui acaba mi desmadre    
            //Funcion que almacena la db
            successNotification.setTitle("Usuario registrado con exito UnU");
            successNotification.setContentText("El usuario de registro, ya puede iniciar secion -0.o-");
            //redireccionar al login
        });

        layout.getChildren().addAll(lblname,inputName,lblEmail,inputEmail,lblPhone,inputPhone, lblPassword, inputPassword, lblPassword2, inputPassword2, btnSave);
        layout.setSpacing(20); */
        
        getClass().getResource("/pages/Login.fxml");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/pages/Login.fxml"));
        Parent root;

        try {
            root = loader.load();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("No cargo el archivo");
            return;
        }
        Scene scene = new Scene(root, 800, 1600);
        scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
        stage.setScene(scene);
        stage.show(); 

    }
    public static void main(String[] args) {
        launch();
    }

}