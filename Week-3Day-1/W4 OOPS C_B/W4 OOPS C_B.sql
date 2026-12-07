USE student_db;
CREATE TABLE students_db (
student_id INT Primary Key,
student_name VARCHAR(100),
email VARCHAR(100), 
department VARCHAR(50),
age INT,
marks DECIMAL(5,2)
);
INSERT INTO students_db 
(student_id,student_name, email, department, age, marks)VALUES
(1,'sandhya','sandhya@gmail.com','AIDS',21,23.2),
(2,'sandhy','sandhy@gmail.com','AI',22,78.2),
(3,'sandh','sandh@gmail.com','DS',23,25.2),
(4,'sand','sand@gmail.com','CSE',24,47.2),
(5,'san','san@gmail.com','AIDS',25,34.2),
(6,'sa','sa@gmail.com','AI',26,25.2),
(7,'s','s@gmail.com','DS',21,67.2),
(8,'andhya','andhya@gmail.com','AIDS',28,54.2),
(9,'ndhya','ndhya@gmail.com','DS',29,98.2),
(10,'dhya','dhya@gmail.com','AI',21,90.2);
SELECT * FROM students_db;

CREATE DATABASE company_db;
USE company_db;
CREATE TABLE employees (
employee_id INT Primary Key,
employee_name VARCHAR(100),
designation VARCHAR(100), 
department VARCHAR(50),
salary DECIMAL(5,2),
joining_date DATE
);
INSERT INTO employees
(employee_id,employee_name, designation, department, salary, joining_date)
VALUES
('Ravi', 'Manager', 'HR', 55000.00, '2022-01-15'),
('Priya', 'Developer', 'IT', 45000.00, '2023-03-10'),
('Kiran', 'Tester', 'IT', 35000.00, '2022-06-20'),
('Sneha', 'HR Executive', 'HR', 30000.00, '2023-02-05'),
('Arjun', 'Team Leader', 'IT', 60000.00, '2021-11-12'),
('Divya', 'Accountant', 'Finance', 40000.00, '2022-09-18'),
('Manoj', 'Designer', 'Design', 38000.00, '2023-05-25'),
('Pooja', 'Developer', 'IT', 48000.00, '2021-08-14'),
('Rahul', 'Sales Executive', 'Sales', 32000.00, '2022-12-01'),
('Anjali', 'Manager', 'Finance', 65000.00, '2020-04-22');

SELECT * FROM employees;
