package com.jdbc;
/*Batch processing allows to execute the multiple database oprations insted of writting single opration
Suppose we want to insert the 5 records into the table
 for example without batch processing 

 pstmt.executeUpdate(); // Student 1
pstmt.executeUpdate(); // Student 2
pstmt.executeUpdate(); // Student 3
pstmt.executeUpdate(); // Student 4
pstmt.executeUpdate(); // Student 5

with batch processing 
pstmt.addBatch(); // Student 1
pstmt.addBatch(); // Student 2
pstmt.addBatch(); // Student 3
pstmt.addBatch(); // Student 4
pstmt.addBatch(); // Student 5
pstmt.executeBatch();

Instead of executing each operation separately, we submit multiple operations as a batch.
3. Real-world example
Imagine a college management system.

The administrator wants to register 100 students.

Instead of executing 100 separate database operations, we can use JDBC Batch Processing to submit multiple inserts together.

Benefits:
- Reduces database communication overhead.
- Improves performance for bulk operations.
- Makes bulk database operations easier.


*/

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jdbc.config.DBConnection;
public class BatchProcessingDemo {

    public static void main(String[] args) {

        // SQL query with placeholders
        String sql = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";

        // Try-with-resources automatically closes resources
        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql)
        ) {

            // Student 1
            pstmt.setString(1, "Rutuja");
            pstmt.setString(2, "rutujarite40111@gmail.com");
                        pstmt.setString(3, "Data Scitentist");

            pstmt.setInt(3, 22);

            // Add first student to batch
            pstmt.addBatch();

            // Student 2
            pstmt.setString(1, "Priya");
            pstmt.setString(2, "priyajamda11r@gmail.com");
                        pstmt.setString(3, "Python Developer");

            pstmt.setInt(3, 23);

            // Add second student to batch
            pstmt.addBatch();

            // Student 3
            pstmt.setString(1, "Akshay");
            pstmt.setString(2, "akshaygaikwad111@gmail.com");
            pstmt.setString(3, "Data Scitentist");

            pstmt.setInt(3, 24);

            // Add third student to batch
            pstmt.addBatch();

            // Execute all three insert operations
            int[] results = pstmt.executeBatch();

            System.out.println("Batch executed successfully!");

            System.out.println("Total operations: " + results.length);

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}