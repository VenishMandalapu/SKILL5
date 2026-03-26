package com.example.skill5.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id;
    private String name;
    private String dateOfCompletion;

    // Default constructor for Spring
    public Certification() {}

    // Constructor for testing
    public Certification(int id, String name, String dateOfCompletion) {
        this.id = id;
        this.name = name;
        this.dateOfCompletion = dateOfCompletion;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfCompletion() {
        return dateOfCompletion;
    }

    public void setDateOfCompletion(String dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification{id=" + id + ", name='" + name + "', dateOfCompletion='" + dateOfCompletion + "'}";
    }
}

