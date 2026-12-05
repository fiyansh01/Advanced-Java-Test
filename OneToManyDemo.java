package com.example.hibernate.demo;

import com.example.hibernate.entity.Department;
import com.example.hibernate.entity.Employee;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OneToManyDemo {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Department department = new Department("IT");
            department.addEmployee(new Employee("Amit", 55000));
            department.addEmployee(new Employee("Neha", 62000));
            session.persist(department); // Cascade saves its employees
            tx.commit();
            System.out.println("Department and employees saved.");
        }
        HibernateUtil.shutdown();
    }
}
