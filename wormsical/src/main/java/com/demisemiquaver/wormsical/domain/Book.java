package com.demisemiquaver.wormsical.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_BOOK")
public class Book {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "T_BOOK_AUTHOR",
        joinColumns = @JoinColumn(name = "AUTHOR_ID"),
        inverseJoinColumns = @JoinColumn(name = "BOOK_ID")
    )
    private Set<Author> authors = new HashSet<>(); 

    @ManyToMany(mappedBy = "books")
    private Set<Pile> inCollections = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Set<Pile> getInCollections() {
        return inCollections;
    }

    public void addToInCollections(Pile collection) {
        this.inCollections.add(collection);
    }

    public void removeFromInCollections(Pile collection) {
        this.inCollections.remove(collection);
    }

}
