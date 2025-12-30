# Spring MVC Teacher CRUD Application

## Project Overview

A complete Spring MVC CRUD application demonstrating the Teacher Directory pattern with:
- **Spring Boot 3.2** - Modern Java framework
- **Spring MVC** - Web layer using @Controller
- **Thymeleaf** - Server-side templating
- **Spring Data JPA** - Database access
- **MySQL** - Relational database
- **Bootstrap 5** - CSS styling

## Architecture

```
┌─────────────────────────────────────────────────────────────────────┐
│                           Browser (Client)                          │
│                     HTTP Request → HTML Response                    │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                    TeacherController (@Controller)                   │
│                                                                      │
│  GET  /teachers/list           → Display teacher list               │
│  GET  /teachers/showFormForAdd → Show empty form                    │
│  GET  /teachers/showFormForUpdate?teacherId=X → Pre-filled form     │
│  POST /teachers/save           → Create or update teacher           │
│  GET  /teachers/delete?teacherId=X → Delete teacher                 │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                    TeacherService (Interface)                        │
│                    TeacherServiceImpl (@Service)                     │
│                                                                      │
│  findAll()      → Returns List<Teacher> sorted by lastName          │
│  findById(id)   → Returns Teacher or throws exception               │
│  save(teacher)  → Creates new or updates existing                   │
│  deleteById(id) → Removes teacher from database                     │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│              TeacherRepository (extends JpaRepository)               │
│                                                                      │
│  findAllByOrderByLastNameAsc() → Custom query method                │
│  + Inherited: save(), findById(), deleteById(), findAll()           │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────┐
│                         MySQL Database                               │
│                    teacher_directory.teacher                         │
└─────────────────────────────────────────────────────────────────────┘
```

## Key Files

| File | Purpose |
|------|---------|
| `TeacherController.java` | Handles HTTP requests, prepares model, returns view names |
| `TeacherService.java` | Service interface defining business operations |
| `TeacherServiceImpl.java` | Service implementation with business logic |
| `TeacherRepository.java` | Spring Data JPA repository for database access |
| `Teacher.java` | JPA Entity mapping to database table |
| `get-teachers.html` | Thymeleaf template for teacher list |
| `teacher-form.html` | Thymeleaf template for add/update form |
| `application.properties` | Database and Thymeleaf configuration |

## Quick Start

```bash
# 1. Create MySQL database
mysql -u root -p < sql/teacher-directory.sql

# 2. Update credentials in application.properties if needed
# spring.datasource.username=springstudent
# spring.datasource.password=springstudent

# 3. Run the application
./mvnw spring-boot:run

# 4. Open browser
# http://localhost:8080
```

## Key Design Patterns

### 1. MVC Architecture
- **Model**: Teacher entity + Model attributes
- **View**: Thymeleaf templates
- **Controller**: TeacherController handling request/response

### 2. Constructor Injection
```java
// @Autowired is OPTIONAL with single constructor (Spring 4.3+)
public TeacherController(TeacherService teacherService) {
    this.teacherService = teacherService;
}
```

### 3. Spring Data JPA Query Methods
```java
// Spring automatically generates SQL from method name
List<Teacher> findAllByOrderByLastNameAsc();
// Translates to: SELECT * FROM teacher ORDER BY last_name ASC
```

### 4. Form Data Binding
```html
<!-- Thymeleaf binds form fields to model object -->
<form th:action="@{/teachers/save}" th:object="${teacher}" method="POST">
    <input type="hidden" th:field="*{id}">
    <input type="text" th:field="*{firstName}">
    <input type="text" th:field="*{lastName}">
    <input type="email" th:field="*{email}">
</form>
```

### 5. Post/Redirect/Get Pattern
```java
// Prevents duplicate form submission on browser refresh
return "redirect:/teachers/list";
```

## Database Schema

```sql
CREATE TABLE `teacher` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `first_name` VARCHAR(45),
    `last_name` VARCHAR(45),
    `email` VARCHAR(45),
    PRIMARY KEY (`id`)
);
```

## Endpoints Reference

| Method | URL | Action |
|--------|-----|--------|
| GET | `/` | Redirect to teacher list |
| GET | `/teachers/list` | Show all teachers |
| GET | `/teachers/showFormForAdd` | Show add form |
| GET | `/teachers/showFormForUpdate?teacherId=X` | Show update form |
| POST | `/teachers/save` | Save teacher |
| GET | `/teachers/delete?teacherId=X` | Delete teacher |

## Tech Stack

- **Java 17+**
- **Spring Boot 3.2.0**
- **Spring MVC**
- **Thymeleaf 3.x**
- **Spring Data JPA**
- **MySQL 8.x**
- **Bootstrap 5.3**
- **Maven**
