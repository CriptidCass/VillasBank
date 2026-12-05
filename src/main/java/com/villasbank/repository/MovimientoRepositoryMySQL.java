package com.villasbank.repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.villasbank.DataBase.DBConnect;
import com.villasbank.models.Movimiento;
import com.villasbank.models.TipoMovimiento;

public class MovimientoRepositoryMySQL implements MovimientoRepository {

    @Override
    public List<Movimiento> findByCuenta(int idCuenta, int limite) {
        String sql =
              "SELECT d.fecha_depositos AS fecha, 'DEPOSITO' AS tipo, d.depositos AS cantidad, 'Mi cuenta' AS destinatario "
            + "FROM depositos d WHERE d.Id_Cuenta = ? "
            + "UNION ALL "
            + "SELECT t.fecha_transferencia, 'ENVIADA', -t.cantidad, CONCAT(u.nombre, ' ', u.apellido) "
            + "FROM transferencias t JOIN cuentas c ON c.Id_Cuenta = t.cuenta_destino "
            + "JOIN usuarios u ON u.Id_Usuario = c.Id_Usuario WHERE t.cuenta_origen = ? "
            + "UNION ALL "
            + "SELECT t.fecha_transferencia, 'RECIBIDA', t.cantidad, 'Mi cuenta' "
            + "FROM transferencias t WHERE t.cuenta_destino = ? "
            + "ORDER BY fecha DESC LIMIT ?";

        List<Movimiento> lista = new ArrayList<>();
        try (Connection conn = DBConnect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            ps.setInt(2, idCuenta);
            ps.setInt(3, idCuenta);
            ps.setInt(4, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Movimiento(
                        rs.getTimestamp("fecha").toLocalDateTime(),
                        TipoMovimiento.valueOf(rs.getString("tipo")),
                        rs.getBigDecimal("cantidad"),
                        rs.getString("destinatario")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar los movimientos", e);
        }
        return lista;
    }
}