package com.villasbank.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.villasbank.DataBase.DBConnect;
import com.villasbank.models.Cliente;

public class ClienteConsultaRepositoryMySQL implements ClienteConsultaRepository{

    @Override
    public List<Cliente> buscar(String texto) {
        String sql = "SELECT u.Id_Usuario, u.usuario, u.nombre, u.apellido, "
                   + "c.Id_Cuenta, c.Numero_cuenta, c.Saldo "
                   + "FROM usuarios u "
                   + "INNER JOIN cuentas c ON c.Id_Usuario = u.Id_Usuario "
                   + "WHERE u.rol = 'CLIENTE' "
                   + "AND (u.usuario LIKE ? "
                   + "OR CONCAT(u.nombre, ' ', u.apellido) LIKE ? "
                   + "OR c.Numero_cuenta LIKE ?) "
                   + "ORDER BY u.nombre, u.apellido";
        
        String patron = "%" + texto + "%";
        List<Cliente> lista = new ArrayList<>();

        try (Connection conn = DBConnect.connect(); 
        PreparedStatement ps = conn.prepareStatement(sql)){
             ps.setString(1, patron);
             ps.setString(2, patron);
             ps.setString(3, patron);
        
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Cliente(
                        rs.getInt("Id_Usuario"), rs.getString("usuario"), rs.getString("nombre"),
                        rs.getString("apellido"), rs.getInt("Id_Cuenta"), rs.getString("Numero_cuenta"),
                        rs.getBigDecimal("Saldo")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar los clientes", e);
        }
        return lista;
    }

     @Override
    public Optional<Cliente> findById(int idUsuario) {
        String sql = "SELECT u.Id_Usuario, u.usuario, u.nombre, u.apellido, "
                   + "c.Id_Cuenta, c.Numero_cuenta, c.Saldo "
                   + "FROM usuarios u "
                   + "INNER JOIN cuentas c ON c.Id_Usuario = u.Id_Usuario "
                   + "WHERE u.Id_Usuario = ? AND u.rol = 'CLIENTE'";

        try (Connection conn = DBConnect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar el cliente", e);
        }
        return Optional.empty();
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(
            rs.getInt("Id_Usuario"), rs.getString("usuario"),
            rs.getString("nombre"), rs.getString("apellido"),
            rs.getInt("Id_Cuenta"), rs.getString("Numero_cuenta"),
            rs.getBigDecimal("Saldo"));
    }

}
