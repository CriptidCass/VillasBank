package com.villasbank.repository;

import java.sql.*;
import java.util.Optional;
import com.villasbank.DataBase.DBConnect;
import com.villasbank.models.Cuenta;

public class CuentaRepositoryMySQL implements CuentaRepository{

    @Override 
    public Optional<Cuenta> findByUsuario(int idUsuario){
    String sql = "SELECT Id_Cuenta, Id_Usuario, Numero_cuenta, Saldo FROM cuentas WHERE Id_Usuario = ?";
    try (Connection conn = DBConnect.connect();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Cuenta(rs.getInt("Id_Cuenta"), rs.getInt("Id_Usuario"), rs.getString("Numero_Cuenta"), rs.getBigDecimal("Saldo")));
                }
            }
        } catch (SQLException e){
            throw new RuntimeException("Error al consultar la cuenta", e);   
        }
        return Optional.empty();
    }
}
