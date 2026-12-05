package com.villasbank.repository;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.Optional;

import com.villasbank.DataBase.DBConnect;
import com.villasbank.models.Destinatario;

public class TransferenciaRepositoryMySQL implements TransferenciaRepository {
 
    @Override
    public Optional<Destinatario> buscarDestinatario(String texto) {
        String sql = "SELECT u.Id_Usuario, u.usuario, u.nombre, u.apellido, c.Id_Cuenta, c.Numero_cuenta "
                   + "FROM cuentas c JOIN usuarios u ON u.Id_Usuario = c.Id_Usuario "
                   + "WHERE u.usuario = ? OR c.Numero_cuenta = ? LIMIT 1";
        try (Connection conn = DBConnect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, texto);
            ps.setString(2, texto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Destinatario(
                        rs.getInt("Id_Usuario"), rs.getInt("Id_Cuenta"),
                        rs.getString("usuario"), rs.getString("nombre"),
                        rs.getString("apellido"), rs.getString("Numero_cuenta")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar al destinatario", e);
        }
        return Optional.empty();
    }

    @Override 
    public boolean transferir(int idOrigen, int idDestino, BigDecimal monto, LocalDateTime ahora) {
        String sqlDescontar = "UPDATE cuentas SET Saldo = Saldo - ? WHERE Id_Cuenta = ? AND Saldo >= ?";
        String sqlAbonar = "UPDATE cuentas SET Saldo = Saldo + ? WHERE Id_Cuenta = ?";
        String sqlMovimiento = "INSERT INTO transferencias (cuenta_origen, cuenta_destino, cantidad, fecha_transferencia) VALUES (?, ?, ?, ?)";

                try (Connection conn = DBConnect.connect()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(sqlDescontar)) {
                    ps.setBigDecimal(1, monto);
                    ps.setInt(2, idOrigen);
                    ps.setBigDecimal(3, monto);
                    if (ps.executeUpdate() == 0) { 
                        conn.rollback();
                        return false;
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlAbonar)) {
                    ps.setBigDecimal(1, monto);
                    ps.setInt(2, idDestino);
                    if (ps.executeUpdate() == 0)
                        throw new SQLException("La cuenta de destino no existe");
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlMovimiento)) {
                    ps.setInt(1, idOrigen);
                    ps.setInt(2, idDestino);
                    ps.setBigDecimal(3, monto);
                    ps.setTimestamp(4, Timestamp.valueOf(ahora));
                    ps.executeUpdate();
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al realizar la transferencia", e);
        }

    }

}
