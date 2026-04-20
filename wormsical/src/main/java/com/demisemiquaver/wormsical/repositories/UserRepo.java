package com.demisemiquaver.wormsical.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demisemiquaver.wormsical.domain.User;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    
}
