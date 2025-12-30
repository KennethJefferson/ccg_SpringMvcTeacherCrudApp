package com.example.thymeleaftutorial.controller;

import com.example.thymeleaftutorial.entity.Teacher;
import com.example.thymeleaftutorial.service.TeacherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Spring MVC Controller handling web UI requests for Teacher CRUD operations
 *
 * This controller follows the MVC Architecture pattern:
 * - Handles HTTP requests from the browser
 * - Delegates business logic to TeacherService
 * - Prepares Model data for Thymeleaf views
 * - Returns view template names for rendering
 *
 * Key Spring MVC Annotations Used:
 * - @Controller: Marks this class as a Spring MVC controller
 * - @GetMapping: Handles HTTP GET requests (display pages)
 * - @PostMapping: Handles HTTP POST requests (form submissions)
 * - @RequestMapping: Base URL mapping for all endpoints
 * - @ModelAttribute: Binds form data to Java objects
 * - @RequestParam: Reads URL query parameters
 *
 * Endpoints:
 * - GET  /teachers/list          - Display all teachers
 * - GET  /teachers/showFormForAdd - Show empty form to add new teacher
 * - GET  /teachers/showFormForUpdate - Show pre-filled form to update teacher
 * - POST /teachers/save          - Save teacher (create or update)
 * - GET  /teachers/delete        - Delete a teacher by ID
 */
@Controller
@RequestMapping("/teachers")
public class TeacherController {

    // Inject TeacherService using Constructor Injection
    // With single constructor, @Autowired is optional (Spring 4.3+)
    private final TeacherService teacherService;

    /**
     * Constructor injection for TeacherService dependency
     * Constructor injection is preferred over field injection because:
     * - Dependencies are clearly visible
     * - Makes testing easier (can pass mock service)
     * - Ensures required dependencies are available at object creation
     *
     * @param teacherService The service layer handling teacher business logic
     */
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    // ==================== LIST ALL TEACHERS ====================

    /**
     * Display list of all teachers
     *
     * GET /teachers/list
     *
     * Process:
     * 1. Call service to get all teachers from database
     * 2. Add the list to the Model (container for view data)
     * 3. Return the view template name
     *
     * Model Attribute:
     * - "teachers": List of Teacher objects for display in table
     *
     * @param model Spring MVC Model to hold data for the view
     * @return View template name "teachers/get-teachers"
     */
    @GetMapping("/list")
    public String listTeachers(Model model) {

        // Get all teachers from the service (sorted by last name)
        List<Teacher> teachers = teacherService.findAll();

        // Add the list to the model for Thymeleaf to access
        // In the view, access with: ${teachers}
        model.addAttribute("teachers", teachers);

        // Return the view template name
        // Thymeleaf will look for: templates/teachers/get-teachers.html
        return "teachers/get-teachers";
    }

    // ==================== SHOW FORM FOR ADD ====================

    /**
     * Show form to add a new teacher
     *
     * GET /teachers/showFormForAdd
     *
     * Process:
     * 1. Create a new empty Teacher object (for data binding)
     * 2. Add it to the Model as "teacher" attribute
     * 3. Return the form view template
     *
     * Data Binding:
     * - The empty Teacher object will be populated when form submits
     * - Thymeleaf binds form fields to Teacher properties via th:field
     *
     * @param model Spring MVC Model to hold the empty Teacher for form binding
     * @return View template name "teachers/teacher-form"
     */
    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model model) {

        // Create an empty Teacher object for form data binding
        // This will be populated by Thymeleaf when the form is submitted
        Teacher teacher = new Teacher();

        // Add to model as "teacher" - this name must match th:object="${teacher}"
        model.addAttribute("teacher", teacher);

        // Return the form view template
        return "teachers/teacher-form";
    }

    // ==================== SHOW FORM FOR UPDATE ====================

    /**
     * Show form to update an existing teacher
     *
     * GET /teachers/showFormForUpdate?teacherId=xxx
     *
     * Process:
     * 1. Read teacher ID from request parameter
     * 2. Fetch the existing teacher from database
     * 3. Pre-populate the form with existing data
     * 4. Return the same form view (reused for add and update)
     *
     * @RequestParam reads the teacherId from URL query string
     * Example URL: /teachers/showFormForUpdate?teacherId=5
     *
     * @param teacherId The ID of the teacher to update (from URL parameter)
     * @param model Spring MVC Model to hold the existing Teacher for form binding
     * @return View template name "teachers/teacher-form"
     */
    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("teacherId") int teacherId, Model model) {

        // Fetch the teacher from the database using the ID
        Teacher teacher = teacherService.findById(teacherId);

        // Add to model - form will be pre-populated with this teacher's data
        // Thymeleaf will call getters (getFirstName, getLastName, getEmail)
        model.addAttribute("teacher", teacher);

        // Return the same form view - it handles both add and update
        // The hidden field for ID determines if it's create (id=0) or update
        return "teachers/teacher-form";
    }

    // ==================== SAVE TEACHER ====================

    /**
     * Save a teacher (handles both create and update)
     *
     * POST /teachers/save
     *
     * Process:
     * 1. Receive Teacher object populated from form data via @ModelAttribute
     * 2. Call service to save (creates new if id=0, updates if id exists)
     * 3. Redirect to the list page to show updated data
     *
     * Data Binding with @ModelAttribute:
     * - Spring automatically creates Teacher object
     * - Calls setter methods for each form field
     * - teacher.setFirstName(), teacher.setLastName(), teacher.setEmail()
     *
     * Redirect Pattern:
     * - Using "redirect:" prevents duplicate form submission on refresh
     * - Browser makes a new GET request to /teachers/list
     *
     * @param teacher The Teacher object populated from form data
     * @return Redirect to teacher list page
     */
    @PostMapping("/save")
    public String saveTeacher(@ModelAttribute("teacher") Teacher teacher) {

        // Save the teacher using the service
        // If id=0 (hidden field not set or set to 0), creates new teacher
        // If id>0 (hidden field has existing ID), updates existing teacher
        teacherService.save(teacher);

        // Redirect to the list page using Post/Redirect/Get pattern
        // This prevents duplicate form submissions on browser refresh
        return "redirect:/teachers/list";
    }

    // ==================== DELETE TEACHER ====================

    /**
     * Delete a teacher by ID
     *
     * GET /teachers/delete?teacherId=xxx
     *
     * Process:
     * 1. Read teacher ID from request parameter
     * 2. Call service to delete the teacher
     * 3. Redirect to the list page
     *
     * Note: In a production app, you might want to use:
     * - DELETE HTTP method (RESTful)
     * - Confirmation dialog before delete
     * - Soft delete (set active=false) instead of hard delete
     *
     * @param teacherId The ID of the teacher to delete (from URL parameter)
     * @return Redirect to teacher list page
     */
    @GetMapping("/delete")
    public String deleteTeacher(@RequestParam("teacherId") int teacherId) {

        // Delete the teacher using the service
        teacherService.deleteById(teacherId);

        // Redirect to the list page to show updated data
        return "redirect:/teachers/list";
    }

}
