package com.demisemiquaver.wormsical.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demisemiquaver.wormsical.domain.Author;

public interface AuthorRepo extends JpaRepository<Author, Long> {
    
}
