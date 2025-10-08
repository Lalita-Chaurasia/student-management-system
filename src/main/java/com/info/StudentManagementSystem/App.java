package com.info.StudentManagementSystem;

import com.info.service.StudentService;

public class App {
    public static void main(String[] args) {
        com.info.service.StudentService service = new StudentService();

        // Add new students
        service.registerStudent("Lalita", "lalita@gmail.com", "Java", 85.5);
        service.registerStudent("Riya", "riya@gmail.com", "React", 90.0);

        // Display all students
        service.showAllStudents();

        // Update student marks
        service.updateMarks(1, 95.0);

        // Delete a student
        service.deleteStudent(2);

        // Final list
        service.showAllStudents();
    }
}
