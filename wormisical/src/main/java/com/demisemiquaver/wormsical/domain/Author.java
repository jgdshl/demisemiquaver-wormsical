package com.demisemiquaver.wormsical.domain;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SecondaryTable;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_AUTHOR")
public class Author implements Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "FULL_NAME")
    private String name;

    @CreationTimestamp
    private LocalDateTime createdOn;

    @UpdateTimestamp
    private LocalDateTime updatedTime;

    @ManyToMany(mappedBy = "authors", fetch = FetchType.EAGER)
    private Set<Book> books;

    @OneToOne(mappedBy = "author")
    private User user;

    private String bio;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public boolean isUser() {
        return user != null;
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
        if (user != null) { 
            user.setBio(bio);
            return;
        }
        this.bio = bio;
    }

    @Override
    public String getBio() {
        if (user != null) return user.getBio();
        return bio;
    }

    public Set<Book> getAuthoredBooks() {
        return books;
    }

    @Override
    public Optional<Set<BookCollection>> getCollections() {
        var pile = new Pile();
        var collections = new HashSet<BookCollection>();
        collections.add(pile);
        return Optional.of(collections);
    }
    
}
