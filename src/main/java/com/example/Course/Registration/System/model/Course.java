package com.example.Course.Registration.System.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Course {
    @Id
    private String courseid;
    private String coursename;
    private String traineer;
    private int duriationInWeeks;


    public String getCourseid() {
        return courseid;
    }

    public void setCourseid(String courseid) {
        this.courseid = courseid;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public String getTraineer() {
        return traineer;
    }

    public void setTraineer(String traineer) {
        this.traineer = traineer;
    }

    public int getDuriationInWeeks() {
        return duriationInWeeks;
    }

    public void setDuriationInWeeks(int duriationInWeeks) {
        this.duriationInWeeks = duriationInWeeks;
    }
}
