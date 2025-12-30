# Teacher Directory - Spring MVC CRUD Application

A complete web application demonstrating CRUD operations using Spring Boot, Spring MVC, Thymeleaf, and MySQL.

## Features

- **Create**: Add new teachers with first name, last name, and email
- **Read**: View all teachers in a styled Bootstrap table
- **Update**: Modify existing teacher information
- **Delete**: Remove teachers with confirmation dialog

## Screenshots

### Teacher List View
The main page displays all teachers in a responsive Bootstrap table with action buttons for each record.

### Add/Update Form
A reusable form handles both adding new teachers and updating existing records. The form dynamically changes its title and button text based on the operation.

## Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17+ | Programming Language |
| Spring Boot | 3.2.0 | Application Framework |
| Spring MVC | 6.x | Web Layer |
| Thymeleaf | 3.x | Template Engine |
| Spring Data JPA | 3.x | Data Access Layer |
| Hibernate | 6.x | ORM Framework |
| MySQL | 8.x | Database |
| Bootstrap | 5.3 | CSS Framework |
| Maven | 3.x | Build Tool |

## Project Structure

```
Project_SpringMvcTeacherCrudApp/
├── pom.xml                                    # Maven configuration
├── sql/
│   └── teacher-directory.sql                  # Database setup script
├── src/
│   └── main/
│       ├── java/com/example/thymeleaftutorial/
│       │   ├── ThymeleafTutorialApplication.java  # Main class
│       │   ├── controller/
│       │   │   └── TeacherController.java         # Web controller
│       │   ├── dao/
│       │   │   └── TeacherRepository.java         # JPA repository
│       │   ├── entity/
│       │   │   └── Teacher.java                   # Entity class
│       │   └── service/
│       │       ├── TeacherService.java            # Service interface
│       │       └── TeacherServiceImpl.java        # Service implementation
│       └── resources/
│           ├── application.properties             # Configuration
│           ├── static/
│           │   ├── css/
│           │   │   └── style.css                  # Custom styles
│           │   └── index.html                     # Landing page
│           └── templates/
│               └── teachers/
│                   ├── get-teachers.html          # List view
│                   └── teacher-form.html          # Form view
└── docs/
    ├── CLAUDE.md                              # Development guide
    ├── USAGE.md                               # User guide
    └── CHANGELOG.md                           # Version history
```

## Prerequisites

1. **Java 17 or higher**
   ```bash
   java -version
   ```

2. **Maven 3.x**
   ```bash
   mvn -version
   ```

3. **MySQL 8.x** running on localhost:3306

## Installation

### Step 1: Clone or Download

```bash
cd Project_SpringMvcTeacherCrudApp
```

### Step 2: Set Up Database

```bash
# Login to MySQL
mysql -u root -p

# Run the setup script
source sql/teacher-directory.sql
```

This creates:
- Database: `teacher_directory`
- Table: `teacher` with columns (id, first_name, last_name, email)
- Sample data: 5 teacher records

### Step 3: Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
# Update these if your MySQL credentials are different
spring.datasource.username=springstudent
spring.datasource.password=springstudent
```

### Step 4: Run the Application

Using Maven wrapper:
```bash
./mvnw spring-boot:run
```

Or with Maven:
```bash
mvn spring-boot:run
```

### Step 5: Access the Application

Open your browser and navigate to:
```
http://localhost:8080
```

You will be automatically redirected to the teacher list page.

## API Endpoints

| HTTP Method | URL | Description |
|-------------|-----|-------------|
| GET | `/` | Redirects to teacher list |
| GET | `/teachers/list` | Display all teachers |
| GET | `/teachers/showFormForAdd` | Show form to add new teacher |
| GET | `/teachers/showFormForUpdate?teacherId={id}` | Show form to update teacher |
| POST | `/teachers/save` | Save teacher (create or update) |
| GET | `/teachers/delete?teacherId={id}` | Delete teacher by ID |

## Key Concepts Demonstrated

### 1. MVC Architecture
- **Model**: Teacher entity + Model attributes
- **View**: Thymeleaf HTML templates
- **Controller**: Request handling and response generation

### 2. Constructor Injection
```java
// Spring 4.3+: @Autowired optional with single constructor
public TeacherController(TeacherService teacherService) {
    this.teacherService = teacherService;
}
```

### 3. Thymeleaf Data Binding
```html
<form th:object="${teacher}" method="POST">
    <input type="hidden" th:field="*{id}">
    <input type="text" th:field="*{firstName}">
</form>
```

### 4. Spring Data JPA Query Methods
```java
// Automatically generates: SELECT * FROM teacher ORDER BY last_name ASC
List<Teacher> findAllByOrderByLastNameAsc();
```

### 5. Post/Redirect/Get Pattern
```java
// Prevents duplicate form submission on refresh
return "redirect:/teachers/list";
```

## Customization

### Change Database
Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://your-host:3306/your-database
spring.datasource.username=your-username
spring.datasource.password=your-password
```

### Change Server Port
```properties
server.port=9090
```

### Disable Template Caching (Development)
```properties
spring.thymeleaf.cache=false
```

## Troubleshooting

### Database Connection Failed
- Verify MySQL is running
- Check credentials in application.properties
- Ensure database `teacher_directory` exists

### Port Already in Use
```bash
# Find process using port 8080
netstat -ano | findstr :8080

# Or change port in application.properties
server.port=8081
```

### Template Not Found
- Ensure templates are in `src/main/resources/templates/`
- Check file extension is `.html`

## License

This project is for educational purposes, created from course materials.

## Acknowledgments

- Course: "All in One! Java + Spring Boot, Spring and Hibernate"
- Template Engine: Thymeleaf
- CSS Framework: Bootstrap 5
