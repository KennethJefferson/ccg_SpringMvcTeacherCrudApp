package com.example.thymeleaftutorial.entity;

import jakarta.persistence.*;

/**
 * JPA Entity class representing teacher data
 *
 * This entity maps to the 'teacher' table in the 'teacher_directory' database.
 * Uses JPA annotations for ORM (Object-Relational Mapping).
 *
 * Fields:
 * - id: Primary key, auto-generated
 * - firstName: Teacher's first name
 * - lastName: Teacher's last name
 * - email: Teacher's email address
 */
@Entity
@Table(name = "teacher")
public class Teacher {

    // Primary key with auto-increment strategy
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    // First name field mapped to 'first_name' column
    @Column(name = "first_name")
    private String firstName;

    // Last name field mapped to 'last_name' column
    @Column(name = "last_name")
    private String lastName;

    // Email field mapped to 'email' column
    @Column(name = "email")
    private String email;

    /**
     * Default no-arg constructor
     * Required by JPA/Hibernate
     */
    public Teacher() {
    }

    /**
     * Constructor with all fields except id
     * Used for creating new Teacher instances
     *
     * @param firstName Teacher's first name
     * @param lastName  Teacher's last name
     * @param email     Teacher's email address
     */
    public Teacher(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // ==================== GETTERS AND SETTERS ====================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // ==================== TOSTRING ====================

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
