package com.villasbank.repository;

import java.sql.*;
import java.time.LocalDateTime;
import com.villasbank.DataBase.DBConnect;

public class CodigoRepositoryMySQL implements CodigoRepository {

    @Override 
    public boolean existe(String codigo){
    String sql = "SELECT 1 FROM codigos WHERE codigo = ?";
        try (Connection conn = DBConnect.connect();
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
            return rs.next();
            }
        } catch(SQLException e){
            throw new RuntimeException("Error al consultar el código", e);
        }
    }

    @Override 
    public void guardar(String codigo, LocalDateTime expiracion) {
        String sql = "INSERT INTO codigos (codigo, expiracion, utilizado, tipo) VALUES (?,?,0, 'DEPOSITO')";
        try (Connection conn = DBConnect.connect();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, codigo);
                ps.setTimestamp(2, Timestamp.valueOf(expiracion));
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Error al cargar el código", e);
            }
    }
}
