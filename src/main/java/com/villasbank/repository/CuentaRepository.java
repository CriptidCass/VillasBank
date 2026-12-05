package com.villasbank.repository;

import java.util.Optional;
import com.villasbank.models.Cuenta;

public interface CuentaRepository {
    Optional<Cuenta> findByUsuario(int idUsuario);
}
