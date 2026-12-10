package com.jdbc;

import com.jdbc.model.Student;
import com.jdbc.repository.StudentRepository;

public class Main {

    public static void main(String[] args) {

        // Create Student object
        Student student = new Student(
                "Rutuja",
                "rutuja@gmail.com",
                22,
                "Java Backend"
        );

        // Create repository object
        StudentRepository repository = new StudentRepository();
           
        // Insert student into database
        repository.addStudent(student);
        // Retrieve all students
    }
}