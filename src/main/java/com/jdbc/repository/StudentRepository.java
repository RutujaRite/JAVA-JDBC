package com.jdbc.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jdbc.config.DBConnection;
import com.jdbc.model.Student;

public class StudentRepository {

    // SQL query to insert student details into the database
    private static final String INSERT_STUDENT =
            "INSERT INTO students (name, email, age, course) VALUES (?, ?, ?, ?)";

    public void addStudent(Student student) {
        // Establish database connection
        try (Connection connection = DBConnection.getConnection();

             // Prepare SQL query
             PreparedStatement preparedStatement =
                     connection.prepareStatement(INSERT_STUDENT)) {

            // Set values for the four question marks
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setString(4, student.getCourse());

            // Execute INSERT query
            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Student added successfully!");
            }

        } catch (SQLException exception) {
            System.out.println("Error while inserting student !");
            exception.printStackTrace();
        }
    }
}