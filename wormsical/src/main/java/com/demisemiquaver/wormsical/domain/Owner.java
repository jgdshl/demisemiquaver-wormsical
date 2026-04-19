package com.demisemiquaver.wormsical.domain;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public abstract class Owner {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    abstract void setName(String name);
    abstract String getName();
    abstract void setBio(String bio); 
    abstract String getBio(); 
}

