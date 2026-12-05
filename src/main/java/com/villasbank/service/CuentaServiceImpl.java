package com.villasbank.service;

import java.util.Optional;
import com.villasbank.models.Cuenta;
import com.villasbank.models.User;
import com.villasbank.repository.CuentaRepository;

public class CuentaServiceImpl implements CuentaService{
    
    private final CuentaRepository repo;

    public CuentaServiceImpl(CuentaRepository repo) {
        this.repo = repo;
    }

    @Override 
    public Optional<Cuenta> obtenerCuentaDe(User usuario) {
        return repo.findByUsuario(usuario.getId());
    }
}
