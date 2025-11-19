package com.example.Course.Registration.System.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CourseRegister {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //no need for provide value for this variable
    private int id;


    private String name;
    private String email;
    private  String coursename;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public CourseRegister(String email, String name, String coursename) {
        this.email = email;
        this.name = name;
        this.coursename = coursename;
    }

    public CourseRegister() {
    }
}
