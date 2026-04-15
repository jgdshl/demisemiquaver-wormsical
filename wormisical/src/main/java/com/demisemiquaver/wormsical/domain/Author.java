package com.demisemiquaver.wormsical.domain;

import java.util.Optional;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_AUTHORS")
public class Author implements Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "FULL_NAME")
    private String name;

    private String username;
    private String bio;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
    @Override
    public void setBio(String bio) {
        this.bio = bio;
    }
    @Override
    public String getBio() {
        return bio;
    }

    @Override
    public Optional<Set<BookCollection>> getCollections() {
        return Optional.empty();
    }
    
}
