package com.example.hibernate.demo;

import com.example.hibernate.entity.Employee;
import com.example.hibernate.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

public class PaginationDemo {
    public static void main(String[] args) {
        int pageNumber = 1; // Change to 2, 3, ... to view another page
        int pageSize = 5;
        int offset = (pageNumber - 1) * pageSize;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Employee> employees = session
                    .createQuery("FROM Employee e ORDER BY e.id", Employee.class)
                    .setFirstResult(offset)
                    .setMaxResults(pageSize)
                    .getResultList();

            System.out.println("Page " + pageNumber + ":");
            employees.forEach(System.out::println);
        }
        HibernateUtil.shutdown();
    }
}
