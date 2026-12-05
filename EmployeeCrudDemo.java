package com.example.hibernate.demo;

import com.example.hibernate.entity.Employee;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmployeeCrudDemo {
    public static void main(String[] args) {
        // 1. INSERT: create and save an employee
        int savedEmployeeId;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Employee employee = new Employee("Rahul", 45000);
            session.persist(employee);
            tx.commit();
            savedEmployeeId = employee.getId();
            System.out.println("Saved: " + employee);
        }

        // 2. FETCH by primary key
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Employee employee = session.get(Employee.class, savedEmployeeId);
            System.out.println("Fetched by ID: " + employee);
        }

        // 3A. UPDATE salary
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Employee employee = session.get(Employee.class, savedEmployeeId);
            if (employee != null) {
                employee.setSalary(60000);
                System.out.println("Updated salary: " + employee);
            }
            tx.commit();
        }

        // 3B. DELETE employee (uncomment to execute deletion)
        // try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        //     Transaction tx = session.beginTransaction();
        //     Employee employee = session.get(Employee.class, savedEmployeeId);
        //     if (employee != null) session.remove(employee);
        //     tx.commit();
        // }

        HibernateUtil.shutdown();
    }
}
