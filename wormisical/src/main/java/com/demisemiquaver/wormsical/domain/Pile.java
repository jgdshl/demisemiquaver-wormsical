package com.demisemiquaver.wormsical.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Pile implements BookCollection{
    private String name;
    private Owner owner;
    private Set<Book> books = new HashSet<>();

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    @Override
    public Owner getOwner() {
        return owner;
    }

    @Override
    public Set<Book> getCollection() {
        return Collections.unmodifiableSet(books);
    }

    @Override
    public void addToCollection(Book book) {
        if (books.contains(book)) return;
        this.books.add(book);
    }

    @Override
    public void removeFromCollection(Book book) {
        if (!books.contains(book)) return;
        this.books.remove(book);
    }

}
