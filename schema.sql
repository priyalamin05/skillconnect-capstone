CREATE DATABASE IF NOT EXISTS skillconnect_db;
USE skillconnect_db;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(120) NOT NULL,
  email VARCHAR(180) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'STUDENT'
);

CREATE TABLE IF NOT EXISTS courses (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(180) NOT NULL,
  category VARCHAR(100) NOT NULL,
  description TEXT,
  duration VARCHAR(80),
  trainer VARCHAR(120),
  fee DECIMAL(10,2) NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS enrollments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  student_id BIGINT NOT NULL,
  course_id BIGINT NOT NULL,
  enrollment_date DATE NOT NULL,
  status VARCHAR(30) NOT NULL DEFAULT 'ENROLLED',
  CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
);

INSERT IGNORE INTO users (id, name, email, password, role) VALUES
(1, 'Demo Student', 'student@skillconnect.com', 'student123', 'STUDENT'),
(2, 'Demo Admin', 'admin@skillconnect.com', 'admin123', 'ADMIN');

INSERT IGNORE INTO courses (id, title, category, description, duration, trainer, fee) VALUES
(1, 'React Fundamentals', 'Frontend', 'Learn components, props, state, hooks and routing by building a practical interface.', '4 weeks', 'Ananya Sharma', 2499.00),
(2, 'Java Backend Development', 'Backend', 'Build REST APIs with Java, Spring Boot, Spring Data JPA and MySQL.', '6 weeks', 'Rahul Verma', 3999.00),
(3, 'Full Stack Web Development', 'Full Stack', 'Understand frontend, backend integration, databases and deployment basics.', '8 weeks', 'Priya Nair', 5499.00);
