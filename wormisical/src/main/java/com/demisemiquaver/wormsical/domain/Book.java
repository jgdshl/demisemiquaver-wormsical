package com.demisemiquaver.wormsical.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Book {
    private String name;
    private Set<Author> authors = new HashSet<>(); 

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addAuthor(Author author) {
        this.authors.add(author);
    }

    public void removeAuthor(Author author) {
        this.authors.remove(author);
    }

    public Set<Author> getAuthors() {
        return Collections.unmodifiableSet(authors);
    }

    public void setAuthors(Set<Author> authors) {
        this.authors = authors;
    }

}
