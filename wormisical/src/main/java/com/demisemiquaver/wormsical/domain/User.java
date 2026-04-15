package com.demisemiquaver.wormsical.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class User implements Owner {

    private Long id;
    private String username;
    private String preferredName;
    private String bio;
    private Set<Role> roles = new HashSet<>();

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
    public void setName(String preferredName) {
        this.preferredName = preferredName;
    }

    @Override
    public String getName() {
        return preferredName;
    }

    @Override
    public void setBio(String bio) {
        this.bio = bio;
    }

    @Override
    public String getBio() {
        return bio;
    }

    public Set<Role> getRoles() {
        return Collections.unmodifiableSet(roles);
    }

    public void addRole(Role role) {
        roles.add(role);
    }

    public void removeRole(Role role) {
        roles.remove(role);
    }

    @Override
    public Optional<Set<BookCollection>> getCollections() {
        return Optional.empty();
    }
    
}
