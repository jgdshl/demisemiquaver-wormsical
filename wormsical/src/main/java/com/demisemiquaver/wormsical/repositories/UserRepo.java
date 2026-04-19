package com.demisemiquaver.wormsical.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demisemiquaver.wormsical.domain.User;

public interface UserRepo extends JpaRepository<User, Long> {
    
}
