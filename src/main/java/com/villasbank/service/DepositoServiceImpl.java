package com.villasbank.service;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Cuenta;
import com.villasbank.models.User;
import com.villasbank.repository.CodigoRepository;
import com.villasbank.repository.CuentaRepository;
import com.villasbank.repository.DepositoRepository;
import com.villasbank.util.Montos;

public class DepositoServiceImpl implements DepositoService {
    
    private static final SecureRandom RANDOM = new SecureRandom();

    private final CuentaRepository cuentaRepo;
    private final CodigoRepository codigoRepo;
    private final DepositoRepository depositoRepo;

    public DepositoServiceImpl(CuentaRepository cuentaRepo, CodigoRepository codigoRepo,
                               DepositoRepository depositoRepo) {
        this.cuentaRepo = cuentaRepo;
        this.codigoRepo = codigoRepo;
        this.depositoRepo = depositoRepo;
    }

    @Override
    public String generarCodigo() {
        LocalDateTime vence = LocalDateTime.now().plusMinutes(MINUTOS_VIGENCIA);
        for (int i = 0; i < 10; i++) {
            String codigo = String.format("%06d", RANDOM.nextInt(1_000_000));
            if (!codigoRepo.existe(codigo)) {
                codigoRepo.guardar(codigo, vence);
                return codigo;
            }
        }
        throw new IllegalStateException("No se pudo generar un código único");
    }

    @Override
    public void depositar(User usuario, String cantidad, String codigo) throws ValidacionException {
        BigDecimal monto = Montos.leer(cantidad);

        if (codigo == null || codigo.isBlank())
            throw new ValidacionException("Ingresa el código de verificación");

        Cuenta cuenta = cuentaRepo.findByUsuario(usuario.getId())
                .orElseThrow(() -> new ValidacionException("No tienes una cuenta asignada"));

        boolean ok = depositoRepo.registrar(cuenta.getId(), monto, codigo.trim(), LocalDateTime.now());
        if (!ok)
            throw new ValidacionException("El código es incorrecto, venció o ya fue utilizado");
    }


}
