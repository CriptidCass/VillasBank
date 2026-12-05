package com.villasbank.service;

import java.util.Optional;
import com.villasbank.models.Cuenta;
import com.villasbank.models.User;

public interface CuentaService {
    Optional<Cuenta> obtenerCuentaDe(User usuario);
}
