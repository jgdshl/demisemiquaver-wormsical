package com.demisemiquaver.wormsical.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_PILE")
public class Pile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "PILE_ID")
    private User user;

    @ManyToMany
    @JoinTable(
        name = "T_PILE_BOOK",
        joinColumns = @JoinColumn(name = "PILE_ID"),
        inverseJoinColumns = @JoinColumn(name = "BOOK_ID")
    )
    private Set<Book> books = new HashSet<>();

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public Set<Book> getCollection() {
        return Collections.unmodifiableSet(books);
    }

    public void addToCollection(Book book) {
        if (books.contains(book)) return;
        this.books.add(book);
    }

    public void removeFromCollection(Book book) {
        if (!books.contains(book)) return;
        this.books.remove(book);
    }

}
