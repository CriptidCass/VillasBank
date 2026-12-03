package com.villasbank.repository;

import java.util.Optional;
import com.villasbank.models.User;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String usuario);
    int save(User user);
} 

