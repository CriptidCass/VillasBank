package com.villasbank;

import javafx.application.Application;
import javafx.stage.Stage;
import com.villasbank.util.navigator;


public class App extends Application {

    @Override
    public void start(Stage stage) {
        navigator.init(stage);
        navigator.ir("Login");
        stage.setTitle("VillasBank");
        stage.setWidth(480);  
        stage.setHeight(780);
        stage.show();
    }

    
    public static void main(String[] args) {
        launch();
    }
}