package com.demisemiquaver.wormsical.domain;

import java.util.Set;

public interface BookCollection {
    String getName();
    void setName(String name);
    Owner getOwner();
    void setOwner(Owner owner);
    Set<Book> getCollection();
    void addToCollection(Book book);
    void removeFromCollection(Book book);
}
