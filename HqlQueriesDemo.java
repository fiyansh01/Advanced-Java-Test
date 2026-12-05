package com.example.hibernate.demo;

import com.example.hibernate.entity.Employee;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

public class HqlQueriesDemo {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // 4. Fetch all employees using HQL
            List<Employee> allEmployees = session
                    .createQuery("FROM Employee", Employee.class)
                    .getResultList();
            System.out.println("All employees:");
            allEmployees.forEach(System.out::println);

            // 5. Fetch employees whose salary exceeds 50,000
            List<Employee> highSalaryEmployees = session
                    .createQuery("FROM Employee e WHERE e.salary > :minimumSalary", Employee.class)
                    .setParameter("minimumSalary", 50000.0)
                    .getResultList();
            System.out.println("Employees with salary > 50000:");
            highSalaryEmployees.forEach(System.out::println);
        }
        HibernateUtil.shutdown();
    }
}
