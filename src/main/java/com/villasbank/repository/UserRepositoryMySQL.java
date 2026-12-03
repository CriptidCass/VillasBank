package com.villasbank.repository;

import java.sql.*;
import java.util.Optional;
import com.villasbank.DataBase.DBConnect;
import com.villasbank.models.Rol;
import com.villasbank.models.User;

public class UserRepositoryMySQL implements UserRepository {

    @Override
    public Optional<User> findByUsername(String usuario) {
        String sql = "SELECT * FROM usuarios WHERE usuario = ?";
        try (Connection conn = DBConnect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new User(
                        rs.getInt("Id_Usuario"), rs.getString("usuario"),
                        rs.getString("nombre"), rs.getString("apellido"),
                        rs.getString("contrasena"), rs.getString("telefono"),
                        rs.getString("correo"), Rol.valueOf(rs.getString("rol"))));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar el usuario", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean existsByUsername(String usuario) {
        String sql = "SELECT 1 FROM usuarios WHERE usuario = ?";
        try (Connection conn = DBConnect.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar el usuario", e);
        }
    }

    @Override
    public int save(User u) {
        String sql = "INSERT INTO usuarios (usuario, nombre, apellido, contrasena, telefono, correo, rol) "
                   + "VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBConnect.connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsuario());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getApellido());
            ps.setString(4, u.getPassword());
            ps.setString(5, u.getTelefono());
            ps.setString(6, u.getCorreo());
            ps.setString(7, u.getRol().name());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el usuario", e);
        }
    }
}