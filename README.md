# Hibernate Employee Tasks (1–9)

A Maven project covering:
1. Create and save an Employee entity.
2. Fetch an employee by primary key.
3. Update salary and delete an employee.
4. Fetch all employees using HQL.
5. Fetch employees whose salary is greater than 50,000.
6. Department–Employee One-to-Many mapping.
7. Employee–Address One-to-One mapping.
8. Student–Course Many-to-Many mapping.
9. Employee pagination using `setFirstResult()` and `setMaxResults()`.

## Requirements
- JDK 17 or newer
- Maven
- MySQL Server
- IntelliJ IDEA / Eclipse / NetBeans

## Database configuration
The project uses this default local MySQL configuration in `HibernateUtil.java`:
- URL: `jdbc:mysql://localhost:3306/hibernate_practice?createDatabaseIfNotExist=true`
- Username: `root`
- Password: empty

Change username/password there if your MySQL setup is different. The database is created automatically if the MySQL user has permission. Hibernate uses `hibernate.hbm2ddl.auto=update` to create/update tables.

## Run
1. Extract the ZIP and open the `HibernateEmployeeTasks` folder as a Maven project.
2. Make sure MySQL is running.
3. Reload Maven dependencies.
4. Run one demo class at a time:
   - `EmployeeCrudDemo`
   - `HqlQueriesDemo`
   - `OneToManyDemo`
   - `OneToOneDemo`
   - `ManyToManyDemo`
   - `PaginationDemo`
5. To test deletion, uncomment the delete block in `EmployeeCrudDemo`.

Each demo closes the SessionFactory at the end. Run each demo as a separate application execution.

## Notes
- All entities use `jakarta.persistence` annotations.
- `Employee` contains both the `ManyToOne` Department mapping and the `OneToOne` Address mapping so all tasks share one Employee entity.
- The Many-to-Many association uses a join table named `student_course`.
- Pagination uses a stable `ORDER BY e.id` so page results have a predictable order.
