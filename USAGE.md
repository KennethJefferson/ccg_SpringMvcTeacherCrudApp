# Usage Guide - Teacher Directory Application

This guide explains how to use the Teacher Directory application to manage teacher records.

## Getting Started

### Starting the Application

1. **Ensure MySQL is running** with the `teacher_directory` database created
2. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```
3. **Open your browser** and go to: `http://localhost:8080`

### Application Home

When you visit `http://localhost:8080`, you are automatically redirected to the Teacher List page.

---

## Features

### 1. View All Teachers

**URL**: `http://localhost:8080/teachers/list`

The main page displays all teachers in a formatted table:

| Column | Description |
|--------|-------------|
| ID | Unique identifier (auto-generated) |
| First Name | Teacher's first name |
| Last Name | Teacher's last name |
| Email | Teacher's email address |
| Actions | Update and Delete buttons |

**Features**:
- Teachers are sorted alphabetically by last name
- Hover over rows to highlight them
- Empty state message if no teachers exist

---

### 2. Add a New Teacher

**Steps**:
1. Click the **"Add New Teacher"** button (green button at top)
2. Fill in the form:
   - **First Name**: Required
   - **Last Name**: Required
   - **Email**: Required (must be valid email format)
3. Click **"Save"** to add the teacher
4. You will be redirected to the teacher list

**Form Validation**:
- All fields are required (HTML5 validation)
- Email field validates email format

---

### 3. Update an Existing Teacher

**Steps**:
1. Find the teacher in the list
2. Click the **"Update"** button (blue button in Actions column)
3. The form opens with the teacher's current information
4. Modify any fields as needed
5. Click **"Update"** to save changes
6. You will be redirected to the teacher list

**How it Works**:
- Hidden field stores the teacher's ID
- Spring recognizes ID > 0 as an update operation
- Same form is used for both Add and Update

---

### 4. Delete a Teacher

**Steps**:
1. Find the teacher in the list
2. Click the **"Delete"** button (red button in Actions column)
3. A confirmation dialog appears: *"Are you sure you want to delete this teacher?"*
4. Click **OK** to confirm deletion, or **Cancel** to abort
5. If confirmed, teacher is removed from the database

**Safety Features**:
- Confirmation dialog prevents accidental deletion
- Browser's native confirm() dialog is used

---

## Navigation

| Element | Destination |
|---------|-------------|
| "Add New Teacher" button | Add Teacher form |
| "Update" button | Update Teacher form (pre-filled) |
| "Delete" button | Deletes teacher after confirmation |
| "Cancel" button (on form) | Returns to teacher list |
| "Back to Teacher List" link | Returns to teacher list |
| "Back to Home" link | Returns to teacher list |

---

## Data Persistence

All data is stored in the MySQL database:

- **Database**: `teacher_directory`
- **Table**: `teacher`
- **Columns**: id, first_name, last_name, email

Data persists across application restarts.

---

## Common Tasks

### Reset Sample Data

```bash
# Reconnect to MySQL and re-run the setup script
mysql -u root -p < sql/teacher-directory.sql
```

This will:
- Drop the existing teacher table
- Create a fresh table
- Insert 5 sample teachers

### View Raw Database Data

```sql
USE teacher_directory;
SELECT * FROM teacher;
```

### Clear All Teachers

```sql
USE teacher_directory;
TRUNCATE TABLE teacher;
```

---

## URL Quick Reference

| Action | URL |
|--------|-----|
| View all teachers | `http://localhost:8080/teachers/list` |
| Add new teacher | `http://localhost:8080/teachers/showFormForAdd` |
| Update teacher | `http://localhost:8080/teachers/showFormForUpdate?teacherId=1` |
| Delete teacher | `http://localhost:8080/teachers/delete?teacherId=1` |

---

## Troubleshooting

### "Whitelabel Error Page" on startup
- Make sure MySQL is running
- Verify database credentials in `application.properties`
- Check that `teacher_directory` database exists

### Form data not saving
- Ensure all required fields are filled
- Check browser console for JavaScript errors
- Verify MySQL connection is active

### Teacher list not updating after save
- Refresh the page manually
- Clear browser cache
- Check application logs for errors

### Delete not working
- Ensure JavaScript is enabled in browser
- Check if confirmation dialog appears
- Verify teacher exists in database
