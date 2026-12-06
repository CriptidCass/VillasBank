package com.villasbank.repository;

import java.sql.*;
import com.villasbank.DataBase.DBConnect;
import com.villasbank.models.User;
import com.villasbank.util.NumeroCuenta;

public class ClienteRepositoryMySQL implements ClienteRepository{

    @Override 
    public int guardarConCuenta(User c) {

        String sqlUsuario = "INSERT INTO usuarios (usuario, nombre, apellido, contrasena, telefono, correo, rol) "
        + "VALUES (?,?,?,?,?,?,?)";
        String sqlCuenta = "INSERT INTO cuentas (Id_Usuario, Numero_cuenta, Saldo) VALUES (?,?,0.00)";

        try (Connection conn = DBConnect.connect()){
            conn.setAutoCommit(false);
        try {
                int idUsuario;

                try (PreparedStatement ps = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, c.getUsuario());
                    ps.setString(2, c.getNombre());
                    ps.setString(3, c.getApellido());
                    ps.setString(4, c.getPassword());
                    ps.setString(5, c.getTelefono());
                    ps.setString(6, c.getCorreo());
                    ps.setString(7, c.getRol().name());
                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("No se obtuvo el id del usuario");
                        idUsuario = keys.getInt(1);
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlCuenta)) {
                    ps.setInt(1, idUsuario);
                    ps.setString(2, generarNumeroUnico(conn));
                    ps.executeUpdate();
                }

                conn.commit();
                return idUsuario;

            } catch (SQLException e) {
                conn.rollback(); 
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar al cliente", e);
        }
        
    }

    //Este metodo funciona para que no se repita un número
        private String generarNumeroUnico(Connection conn) throws SQLException {
            String sql = "SELECT 1 FROM cuentas WHERE Numero_cuenta = ?";
            for (int i = 0; 0 < 10; i++){
                String numero = NumeroCuenta.generar();
                try (PreparedStatement ps = conn. prepareStatement(sql)){
                    ps.setString(1, numero);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) return numero;
                    }
                }
                throw new SQLException("No se pudo generar un número de cuenta único");
            }
        }

        @Override
    public boolean eliminar(int idUsuario, int idCuenta) {
    String sqlTransferencias = "DELETE FROM transferencias WHERE cuenta_origen = ? OR cuenta_destino = ?";
    String sqlDepositos = "DELETE FROM depositos WHERE Id_Cuenta = ?";
    String sqlCuenta = "DELETE FROM cuentas WHERE Id_Cuenta = ? AND Saldo = 0";
    String sqlUsuario = "DELETE FROM usuarios WHERE Id_Usuario = ? AND rol = 'CLIENTE'";

    try (Connection conn = DBConnect.connect()) {
        conn.setAutoCommit(false);
        try {
            try (PreparedStatement ps = conn.prepareStatement(sqlTransferencias)) {
                ps.setInt(1, idCuenta);
                ps.setInt(2, idCuenta);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlDepositos)) {
                ps.setInt(1, idCuenta);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlCuenta)) {
                ps.setInt(1, idCuenta);
                if (ps.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlUsuario)) {
                ps.setInt(1, idUsuario);
                if (ps.executeUpdate() == 0)
                    throw new SQLException("El usuario no existe o no es cliente ._.?");
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            conn.rollback();
            throw e;
        }
    } catch (SQLException e) {
        throw new RuntimeException("Error al eliminar al cliente x-x", e);
    }
}
    
}
