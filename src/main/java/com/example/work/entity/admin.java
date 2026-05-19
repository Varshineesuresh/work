package com.example.work.entity;

import jakarta.persistence.*;

@Entity
public class admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // GETTERS
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // SETTERS
    public void setName(String name) {
        this.name=name;
    }
}
