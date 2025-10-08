package com.info.service;

import java.util.List;
import com.info.dao.StudentDAO;
import com.info.entities.Student;

public class StudentService {

    private StudentDAO dao = new StudentDAO();

    public void registerStudent(String name, String email, String course, double marks) {
        Student student = new Student(name, email, course, marks);
        dao.saveStudent(student);
    }

    public void showAllStudents() {
        List<Student> students = dao.getAllStudents();
        students.forEach(s -> System.out.println(
                s.getId() + " | " + s.getName() + " | " + s.getEmail() + " | " + s.getCourse() + " | " + s.getMarks()));
    }

    public void updateMarks(int id, double marks) {
        Student s = dao.getStudent(id);
        if (s != null) {
            s.setMarks(marks);
            dao.updateStudent(s);
        } else {
            System.out.println("Student not found!");
        }
    }

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }
}
