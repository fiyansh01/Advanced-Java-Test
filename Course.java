package com.example.hibernate.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String courseName;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students = new ArrayList<>();

    public Course() { }
    public Course(String courseName) { this.courseName = courseName; }
    public int getId() { return id; }
    public String getCourseName() { return courseName; }
    public List<Student> getStudents() { return students; }
}
