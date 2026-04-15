package com.demisemiquaver.wormsical.domain;

import java.util.Optional;
import java.util.Set;

public interface Owner {
    public void setName(String name);
    public String getName();
    public void setBio(String bio); 
    public String getBio(); 
    public Optional<Set<BookCollection>> getCollections();
}

