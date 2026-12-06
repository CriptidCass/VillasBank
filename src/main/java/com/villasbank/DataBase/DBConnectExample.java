package com.villasbank.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectExample {
    //quiten Example en el nombre del codigo
    private static final String urlConnection= "jdbc:mysql://localhost:3306/proyectofinalbancario";
    private static final String user = "User";
    private static final String password = "Password";

    public static Connection connect(){
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(urlConnection, user, password);
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return conn;
        }
    }
}