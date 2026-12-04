package com.villasbank.service;

import java.util.regex.Pattern;
import com.villasbank.exception.ValidacionException;
import com.villasbank.models.*;
import com.villasbank.repository.ClienteRepository;
import com.villasbank.repository.UserRepository;

public class RegistroServiceImpl implements RegistroService {

    private static final Pattern CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final String DOMINIO_ADMIN = "@villasbank.com";

    private final UserRepository repo;
    private final ClienteRepository clienteRepo;
    private final CodigoAdminService codigos;

    public RegistroServiceImpl(UserRepository repo, ClienteRepository clienteRepo, CodigoAdminService codigos) {
        this.repo = repo;
        this.clienteRepo = clienteRepo;
        this.codigos = codigos;
    }

    @Override
    public boolean esCorreoAdmin(String correo) {
        return correo != null && correo.trim().toLowerCase().endsWith(DOMINIO_ADMIN);
    }

    @Override
    public User registrar(RegistroRequest r) throws ValidacionException {
        validarObligatorios(r);
        validarCorreo(r.correo());
        if (!r.telefono().matches("\\d{10}"))
            throw new ValidacionException("El teléfono debe tener 10 dígitos");
        if (r.password().length() < 6)
            throw new ValidacionException("La contraseña debe tener al menos 6 caracteres");
        if (!r.password().equals(r.confirmar()))
            throw new ValidacionException("Las contraseñas no coinciden");
        if (repo.existsByUsername(r.usuario().trim()))
            throw new ValidacionException("Ese nombre de usuario ya existe");

        Rol rol = Rol.CLIENTE;
        if (esCorreoAdmin(r.correo())) {
            if (!codigos.isValid(r.codigoAdmin()))
                throw new ValidacionException("Código de administrador incorrecto");
            rol = Rol.ADMIN;
        }

        User nuevo = new User(0, r.usuario().trim(), r.nombre().trim(), r.apellido().trim(),
                r.password(), r.telefono().trim(), r.correo().trim().toLowerCase(), rol);
                int id = (rol == Rol.CLIENTE)
                ? clienteRepo.guardarConCuenta(nuevo)
                : repo.save(nuevo);    
                nuevo.setId(id);
        return nuevo;
    }

    private void validarObligatorios(RegistroRequest r) throws ValidacionException {
        if (vacio(r.usuario()) || vacio(r.nombre()) || vacio(r.apellido())
                || vacio(r.correo()) || vacio(r.telefono()) || vacio(r.password()))
            throw new ValidacionException("Completa todos los campos");
    }

    private void validarCorreo(String correo) throws ValidacionException {
        if (!CORREO.matcher(correo.trim()).matches())
            throw new ValidacionException("Ingresa un correo válido");
    }

    private boolean vacio(String s) { return s == null || s.isBlank(); }

}