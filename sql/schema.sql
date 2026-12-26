CREATE DATABASE payroll_db;

USE payroll_db;

-- USER TABLE
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('ADMIN','EMPLOYEE') NOT NULL DEFAULT 'EMPLOYEE'
);

DESC users;

-- EMPLOYEES TABLE (1:1 with users)
CREATE TABLE employees(
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    designation VARCHAR(50) NOT NULL,
    basic_salary DECIMAL(10,2) NOT NULL CHECK(basic_salary > 0),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

DESC employees;

INSERT INTO users (email, password, role) VALUES
('admin@gmail.com', 'admin123', 'ADMIN'),
('bhushan@gmail.com', 'bhushan123', 'EMPLOYEE');

SELECT * FROM users;

INSERT INTO users (email, password) VALUES
('sarthak@gmail.com', 'sarthak123'),
('shubham@gmail.com', 'shubham123');


INSERT INTO employees (user_id, name, department, designation, basic_salary) VALUES
(2, 'Bhushan Khade', 'IT', 'Java Developer', 30000.00),
(3, 'Sarthak Pote', 'IT', 'Frontend Developer', 28000.00),
(4, 'Shubham Kamble', 'HR', 'React Developer', 25000.00);

SELECT * FROM employees;

-- find email of each employee
SELECT e.id, e.name, u.email, e.department, e.designation, e.basic_salary
FROM employees e JOIN users u 
ON e.user_id = u.id;

-- ATTENDANCE TABLE (1:N with employees)
CREATE TABLE attendance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT NOT NULL,
    att_date DATE NOT NULL,
    status ENUM('PRESENT', 'ABSENT', 'HALF_DAY', 'LEAVE') NOT NULL,
    UNIQUE KEY unique_emp_date (emp_id, att_date), -- It prevents duplicate attendance for the same employee on the same date.
    FOREIGN KEY (emp_id) REFERENCES employees(id) ON DELETE CASCADE -- deleting the parent record will delete the child records
);

DESC attendance;

-- PAYROLL TABLE (1:N with employees)
CREATE TABLE payroll (
    id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT NOT NULL,
    month VARCHAR(20) NOT NULL,
    present_days DECIMAL(4, 1) NOT NULL,
    gross_salary DECIMAL(10, 2) NOT NULL,
    deductions DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    net_salary DECIMAL(10, 2) NOT NULL,
    generated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY unique_emp_month (emp_id, month), -- Prevents duplicate entries for an employee in the same month
    FOREIGN KEY (emp_id) REFERENCES employees(id) ON DELETE CASCADE
);

DESC payroll;


SHOW TABLES;