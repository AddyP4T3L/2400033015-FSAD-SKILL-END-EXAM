package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.util.Date;


@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private int id;

    @Column(name = "course_name", nullable = false, length = 100)
    private String name;

    @Column(name = "course_description", length = 500)
    private String description;

    @Temporal(TemporalType.DATE)
    @Column(name = "course_date")
    private Date date;

    @Column(name = "course_status", length = 50)
    private String status;

    @Column(name = "course_instructor", length = 100)
    private String instructor;

    @Column(name = "course_duration")
    private int duration; 

    @Column(name = "course_credits")
    private int credits;

    
    public Course() {
    }

    
    public Course(String name, String description, Date date, String status, String instructor, int duration, int credits) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.instructor = instructor;
        this.duration = duration;
        this.credits = credits;
    }

    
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Course [ID=" + id +
                ", Name=" + name +
                ", Description=" + description +
                ", Date=" + date +
                ", Status=" + status +
                ", Instructor=" + instructor +
                ", Duration=" + duration + " hrs" +
                ", Credits=" + credits + "]";
    }
}
