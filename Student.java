package com.example.hibernate.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id"))
    private List<Course> courses = new ArrayList<>();

    public Student() { }
    public Student(String name) { this.name = name; }
    public int getId() { return id; }
    public String getName() { return name; }
    public List<Course> getCourses() { return courses; }

    public void addCourse(Course course) {
        courses.add(course);
        course.getStudents().add(this);
    }
}
