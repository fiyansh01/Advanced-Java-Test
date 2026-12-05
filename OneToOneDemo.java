package com.example.hibernate.demo;

import com.example.hibernate.entity.Address;
import com.example.hibernate.entity.Employee;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OneToOneDemo {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Employee employee = new Employee("Rohit", 58000);
            employee.setAddress(new Address("Jaipur", "Rajasthan"));
            session.persist(employee); // Cascade saves the address
            tx.commit();
            System.out.println("Employee and address saved.");
        }
        HibernateUtil.shutdown();
    }
}
