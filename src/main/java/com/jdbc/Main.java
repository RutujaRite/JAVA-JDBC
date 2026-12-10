package com.jdbc;

import com.jdbc.model.Student;
import com.jdbc.repository.StudentRepository;

public class Main {

    public static void main(String[] args) {

        // Create Student object
        Student student = new Student(
                "Rutuja",
                "rutujarite@gmail.com",
                24,
                "Java Backend"
        );

        // Create repository object
        StudentRepository repository = new StudentRepository();

        // Insert student into database
        repository.addStudent(student);
        // Retrieve all students



        // Create repository object

        // Retrieve all students from PostgreSQL
        repository.getAllStudents();
    }
}
