package com.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jdbc.config.DBConnection;

public class TransactionManagement {

    public static void main(String[] args) {

        // SQL query to deduct money from sender account
        String debitSQL =
                "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

        // SQL query to add money to receiver account
        String creditSQL =
                "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            // STEP 1: Disable auto-commit.
            // Changes will not be permanently saved until commit() is called.
            con.setAutoCommit(false);

            try (
                PreparedStatement debitStmt = con.prepareStatement(debitSQL);
                PreparedStatement creditStmt = con.prepareStatement(creditSQL)
            ) {

                // STEP 2: Deduct ₹1000 from Rutuja (account ID 1)
                debitStmt.setBigDecimal(1, new BigDecimal("1000"));
                debitStmt.setInt(2, 1);

                int debitResult = debitStmt.executeUpdate();

                // STEP 3: Add ₹1000 to Ishwari (account ID 2)
                creditStmt.setBigDecimal(1, new BigDecimal("1000"));
                creditStmt.setInt(2, 999);

                int creditResult = creditStmt.executeUpdate();

                System.out.println("Debit rows updated: " + debitResult);
                System.out.println("Credit rows updated: " + creditResult);

                // STEP 4: Check whether both accounts were updated
                if (debitResult == 1 && creditResult == 1) {

                    // Both operations succeeded.
                    // Permanently save both changes.
                    con.commit();

                    System.out.println("Transaction successful!");
                    System.out.println("₹1000 transferred successfully.");

                } else {

                    // ROLLBACK CONCEPT:
                    // If even one operation fails to update an account,
                    // undo ALL changes made in this transaction.
                    // This prevents money from being deducted
                    // without being credited to the receiver.
                    con.rollback();

                    System.out.println("Transaction failed!");
                    System.out.println("Rollback executed successfully.");
                    System.out.println("All transaction changes have been undone.");
                }

            } catch (SQLException e) {

                // If an SQL exception occurs during the transaction,
                // undo all uncommitted changes.
                con.rollback();

                System.out.println("SQL Error occurred!");
                System.out.println("Rollback executed successfully.");

                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}