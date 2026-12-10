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

 private static final String UPDATE_STUDENT =
        "UPDATE students SET age = ?, course = ? WHERE id = ?";
        // UPDATE operation: Update student details using student ID
public void updateStudent(int id, int age, String course) {

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement preparedStatement =
                 connection.prepareStatement(UPDATE_STUDENT)) {

        // Set the first ? value (new age)
        preparedStatement.setInt(1, age);

        // Set the second ? value (new course)
        preparedStatement.setString(2, course);

        // Set the third ? value (student ID)
        preparedStatement.setInt(3, id);

        // Execute UPDATE query
        int rowsUpdated = preparedStatement.executeUpdate();

        if (rowsUpdated > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException exception) {
        System.out.println("Error while updating student!");
        exception.printStackTrace();
    }
}

// SQL query for deleting a student using ID
private static final String DELETE_STUDENT =
        "DELETE FROM students WHERE id = ?";

        // DELETE operation: Delete student using student ID
public void deleteStudent(int id) {

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement preparedStatement =
                 connection.prepareStatement(DELETE_STUDENT)) {

        // Set student ID in the SQL query
        preparedStatement.setInt(1, id);

        // Execute DELETE query
        int rowsDeleted = preparedStatement.executeUpdate();

        // Check whether a record was deleted
        if (rowsDeleted > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student ID not found!");
        }

    } catch (SQLException exception) {
        System.out.println("Error while deleting student!");
        exception.printStackTrace();
    }
}
}