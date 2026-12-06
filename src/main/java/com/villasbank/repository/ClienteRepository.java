package com.villasbank.repository;

import com.villasbank.models.User;

public interface ClienteRepository {
    int guardarConCuenta(User cliente);

    boolean eliminar(int idUsuario, int idCuenta);
}
