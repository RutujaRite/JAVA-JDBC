package com.jdbc.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
            System.out.println("Error while inserting student!");
            exception.printStackTrace();
        }
    }

    // SQL query to retrieve all students
private static final String SELECT_ALL_STUDENTS =
        "SELECT * FROM students";

// READ operation
public void getAllStudents() {

    // Establish database connection
    try (Connection connection = DBConnection.getConnection();

         // Prepare SELECT query
         PreparedStatement preparedStatement =
                 connection.prepareStatement(SELECT_ALL_STUDENTS);

         // Execute query and store returned records
         ResultSet resultSet = preparedStatement.executeQuery()) {

        System.out.println("\n========== STUDENT RECORDS ==========");

        // Iterate through database records
        while (resultSet.next()) {

            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            String email = resultSet.getString("email");
            int age = resultSet.getInt("age");
            String course = resultSet.getString("course");

            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Age: " + age);
            System.out.println("Course: " + course);

            System.out.println("-----------------------------");
        }

    } catch (SQLException exception) {
        System.out.println("Error retrieving students!");
        exception.printStackTrace();
    }
}
}