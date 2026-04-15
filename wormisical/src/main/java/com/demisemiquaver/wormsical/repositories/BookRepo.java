package com.demisemiquaver.wormsical.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demisemiquaver.wormsical.domain.Book;

public interface BookRepo extends JpaRepository<Book, Long> {
    
}
