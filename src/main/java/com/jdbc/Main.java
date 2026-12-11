package com.jdbc;

import com.jdbc.model.Student;
import com.jdbc.repository.StudentRepository;

public class Main {

    public static void main(String[] args) {

        // Create Student object
        Student student = new Student(
                "gita",
                "gita@gmail.com",
                28,
                "Frontend Developer"
        );

        // Create repository object
        StudentRepository repository = new StudentRepository();

        // Insert student into database
       // repository.addStudent(student);
        // Retrieve all students



        // Create repository object

        // Retrieve all students from PostgreSQL
        //repository.getAllStudents();

                // Update student whose ID is 3
        //repository.updateStudent(15, 30, "Spring Boot-1");
        //repository.updateStudent(16, 30, "Spring Boot-1");
       // repository.updateStudent(17, 30, "Spring Boot-1");

        //repository.deleteStudent(9);

        
    }
}
