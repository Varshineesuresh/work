package com.example.work.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class file {
    @Id
    private Long id;
    private String filename;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }
}
