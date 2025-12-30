-- SQL script to create teacher_directory database and populate with sample data
-- Run this script in MySQL before starting the application

-- Create the database
CREATE DATABASE IF NOT EXISTS `teacher_directory`;
USE `teacher_directory`;

-- Drop table if exists (for clean setup)
DROP TABLE IF EXISTS `teacher`;

-- Create teacher table
CREATE TABLE `teacher` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `first_name` VARCHAR(45) DEFAULT NULL,
    `last_name` VARCHAR(45) DEFAULT NULL,
    `email` VARCHAR(45) DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4;

-- Insert sample data
INSERT INTO `teacher` (`first_name`, `last_name`, `email`) VALUES
    ('John', 'Smith', 'john.smith@school.edu'),
    ('Mary', 'Johnson', 'mary.johnson@school.edu'),
    ('David', 'Williams', 'david.williams@school.edu'),
    ('Sarah', 'Brown', 'sarah.brown@school.edu'),
    ('Michael', 'Davis', 'michael.davis@school.edu');

-- Verify data
SELECT * FROM `teacher`;
