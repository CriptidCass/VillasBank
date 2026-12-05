package com.villasbank.repository;

import java.time.LocalDateTime;

public interface CodigoRepository {
    boolean existe(String codigo);
    void guardar(String codigo, LocalDateTime expiration);
}
