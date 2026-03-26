package com.example.skill5.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    private int id;
    private String name;
    private String gender;
    private Certification certification;

    // Constructor with @Autowired for dependency injection
    @Autowired
    public Student(Certification certification) {
        this.certification = certification;
    }

    // Default constructor for Spring if needed
    public Student() {}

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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Certification getCertification() {
        return certification;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', gender='" + gender + "', certification=" + certification + "}";
    }
}

