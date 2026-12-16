package com.aprendizaje.loginlab.repository;

import java.util.Optional;

import com.aprendizaje.loginlab.model.UserAccount;

public interface UserRepository {

    Optional<UserAccount> findByUsername(String name);

    void save(UserAccount userAccount);

    
} 
