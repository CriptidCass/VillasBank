package com.villasbank.repository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import com.villasbank.DataBase.DBConnect;

public class DepositoRepositoryMySQL implements DepositoRepository{
    
    @Override 
    public boolean registrar(int idCuenta, BigDecimal monto, String codigo, LocalDateTime ahora){
        String sqlCodigo = "UPDATE codigos SET utilizado = 1 "
                + "WHERE codigo = ? AND tipo = 'DEPOSITO' AND utilizado = 0 AND expiracion > ?";
        String sqlDeposito = "INSERT INTO depositos (Id_Cuenta, depositos, fecha_depositos) VALUES (?, ?, ?)";
        String sqlSaldo = "UPDATE cuentas SET Saldo = Saldo + ? WHERE Id_Cuenta = ?";

        try (Connection conn = DBConnect.connect()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(sqlCodigo)) {
                  ps.setString(1, codigo);
                  ps.setTimestamp(2, Timestamp.valueOf(ahora));
                  if (ps.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                  }  
                }
                try (PreparedStatement ps = conn.prepareStatement(sqlDeposito)) {
                    ps.setInt(1, idCuenta);
                    ps.setBigDecimal(2, monto);
                    ps.setTimestamp(3, Timestamp.valueOf(ahora));
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = conn.prepareStatement(sqlSaldo)) {
                    ps.setBigDecimal(1, monto);
                    ps.setInt(2, idCuenta);
                    ps.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el deposito", e);
        }
    }
}
