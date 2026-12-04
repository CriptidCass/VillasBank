package com.villasbank.service;

import java.util.Set;

public class CodigoAdminServiceImpl implements  CodigoAdminService{
    private static final Set <String> CODIGOS = Set.of("org123", "contraseña");
    
    @Override 
    public boolean isValid(String codigo) {
        return codigo != null && CODIGOS.contains(codigo.trim());    }
}
