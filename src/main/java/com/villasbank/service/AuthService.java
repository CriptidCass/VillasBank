package com.villasbank.service;

import java.util.Optional;
import com.villasbank.models.User;

public interface AuthService {
    Optional<User> login(String usuario, String password);
    boolean validarCodigoAdmin(String codigo);
}