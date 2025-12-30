package com.example.thymeleaftutorial.dao;

import com.example.thymeleaftutorial.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA Repository interface for Teacher entity
 *
 * Extends JpaRepository which provides:
 * - CRUD operations (save, findById, findAll, delete, etc.)
 * - Pagination and sorting support
 * - Query method generation from method names
 *
 * No @Repository annotation needed - Spring Data JPA automatically
 * provides the implementation at runtime.
 *
 * @param Teacher - The entity type
 * @param Integer - The type of the entity's primary key
 */
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    /**
     * Custom query method to find teachers ordered by last name ascending
     *
     * Spring Data JPA will automatically generate the implementation
     * based on the method name convention:
     * findAll + OrderBy + LastName + Asc
     *
     * @return List of teachers sorted by last name in ascending order
     */
    List<Teacher> findAllByOrderByLastNameAsc();

    /**
     * Custom query method to find teachers by last name
     *
     * @param lastName The last name to search for
     * @return List of teachers with matching last name
     */
    List<Teacher> findByLastName(String lastName);

    /**
     * Custom query method to find teachers by email
     *
     * @param email The email to search for
     * @return Teacher with matching email, or null if not found
     */
    Teacher findByEmail(String email);

}
