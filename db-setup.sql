-- ============================================================
-- ApproveX Database Setup Script
-- Run this in MySQL Workbench BEFORE starting the application
-- ============================================================

CREATE DATABASE IF NOT EXISTS approvex_db;
USE approvex_db;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(100) NOT NULL,
  username VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL,
  department VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS requests (
  id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT NOT NULL,
  request_type VARCHAR(100) NOT NULL,
  description TEXT,
  status VARCHAR(30) DEFAULT 'PENDING',
  faculty_remark VARCHAR(255),
  hod_remark VARCHAR(255),
  admin_remark VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (student_id) REFERENCES users(id)
);

-- Demo seed data (insert after tables are created)
-- All demo passwords are: password123
INSERT INTO users (full_name, username, password, role, department) VALUES
('Admin User', 'admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN', NULL),
('Dr. Ramesh Kumar', 'faculty', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'FACULTY', 'Computer Science'),
('Prof. Meena Sundar', 'hod', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'HOD', 'Computer Science'),
('Arjun Krishnan', 'student', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'STUDENT', 'Computer Science');
