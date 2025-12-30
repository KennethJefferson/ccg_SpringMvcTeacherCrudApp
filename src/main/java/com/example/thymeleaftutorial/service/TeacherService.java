package com.example.thymeleaftutorial.service;

import com.example.thymeleaftutorial.entity.Teacher;

import java.util.List;

/**
 * Service interface defining business logic methods for Teacher CRUD operations
 *
 * This interface defines the contract for teacher-related business operations.
 * The implementation (TeacherServiceImpl) will contain the actual business logic
 * and delegate data access to the TeacherRepository.
 *
 * Following the MVC Architecture pattern:
 * Controller -> Service -> Repository -> Database
 *
 * Benefits of using a Service layer:
 * - Separation of concerns
 * - Business logic encapsulation
 * - Transaction management
 * - Easy to test and mock
 */
public interface TeacherService {

    /**
     * Retrieve all teachers from the database
     *
     * @return List of all teachers sorted by last name ascending
     */
    List<Teacher> findAll();

    /**
     * Find a specific teacher by their ID
     *
     * @param id The teacher's unique identifier
     * @return The teacher if found, or null if not found
     */
    Teacher findById(int id);

    /**
     * Save a teacher (create new or update existing)
     *
     * If the teacher has id = 0, a new teacher is created.
     * If the teacher has an existing id, the teacher is updated.
     *
     * @param teacher The teacher entity to save
     * @return The saved teacher with generated id (if new)
     */
    Teacher save(Teacher teacher);

    /**
     * Delete a teacher by their ID
     *
     * @param id The unique identifier of the teacher to delete
     */
    void deleteById(int id);

}
