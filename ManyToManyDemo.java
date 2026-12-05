package com.example.hibernate.demo;

import com.example.hibernate.entity.Course;
import com.example.hibernate.entity.Student;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ManyToManyDemo {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Student student = new Student("Priya");
            student.addCourse(new Course("Java"));
            student.addCourse(new Course("Hibernate"));
            session.persist(student); // Cascade persists the courses
            tx.commit();
            System.out.println("Student and courses saved.");
        }
        HibernateUtil.shutdown();
    }
}
