package com.villasbank.service;

import java.util.Optional;
import com.villasbank.models.User;
import com.villasbank.repository.UserRepository;

public class AuthServiceImpl implements AuthService {
    private final UserRepository repo;
    private final CodigoAdminService codigos;

    public AuthServiceImpl(UserRepository repo, CodigoAdminService codigos) {
        this.repo = repo;
        this.codigos = codigos;
    }

    @Override
    public Optional<User> login(String usuario, String password) {
        if (usuario == null || usuario.isBlank() || password == null || password.isBlank())
            return Optional.empty();
        return repo.findByUsername(usuario.trim())
                   .filter(u -> u.getPassword().equals(password));
    }

    @Override
    public boolean validarCodigoAdmin(String codigo) {
        return codigos.isValid(codigo);
    }
}