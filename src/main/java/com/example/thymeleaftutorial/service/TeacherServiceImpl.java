package com.example.thymeleaftutorial.service;

import com.example.thymeleaftutorial.dao.TeacherRepository;
import com.example.thymeleaftutorial.entity.Teacher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service implementation for Teacher CRUD operations
 *
 * This class implements the TeacherService interface and contains
 * the actual business logic for teacher-related operations.
 *
 * Uses Constructor Injection for the TeacherRepository dependency.
 * Note: @Autowired is optional when there's only one constructor
 * (Spring 4.3+ feature).
 *
 * The @Service annotation:
 * - Marks this as a Spring service component
 * - Enables component scanning to detect this class
 * - Semantically indicates this is a service layer class
 */
@Service
public class TeacherServiceImpl implements TeacherService {

    // Repository dependency injected via constructor
    private final TeacherRepository teacherRepository;

    /**
     * Constructor injection for TeacherRepository
     *
     * When there is only one constructor, @Autowired is optional.
     * Spring will automatically inject the dependency.
     *
     * @param teacherRepository The JPA repository for teacher data access
     */
    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    /**
     * Retrieve all teachers sorted by last name
     *
     * Uses the custom repository method that orders results
     * by last name in ascending order.
     *
     * @return List of all teachers sorted by last name
     */
    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAllByOrderByLastNameAsc();
    }

    /**
     * Find a teacher by their unique ID
     *
     * Uses Optional to handle the case where teacher is not found.
     * Throws RuntimeException if teacher doesn't exist.
     *
     * @param id The teacher's unique identifier
     * @return The teacher if found
     * @throws RuntimeException if teacher not found
     */
    @Override
    public Teacher findById(int id) {
        Optional<Teacher> result = teacherRepository.findById(id);

        Teacher teacher = null;

        if (result.isPresent()) {
            teacher = result.get();
        } else {
            // Teacher not found - throw exception
            throw new RuntimeException("Did not find teacher id - " + id);
        }

        return teacher;
    }

    /**
     * Save a teacher (create or update)
     *
     * The JpaRepository.save() method handles both:
     * - INSERT: When id is 0 or null (new teacher)
     * - UPDATE: When id exists (existing teacher)
     *
     * @param teacher The teacher entity to save
     * @return The saved teacher with generated id (if new)
     */
    @Override
    public Teacher save(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    /**
     * Delete a teacher by their ID
     *
     * Uses JpaRepository.deleteById() to remove the teacher.
     * If the teacher doesn't exist, Spring Data JPA will throw
     * an EmptyResultDataAccessException.
     *
     * @param id The unique identifier of the teacher to delete
     */
    @Override
    public void deleteById(int id) {
        teacherRepository.deleteById(id);
    }

}
