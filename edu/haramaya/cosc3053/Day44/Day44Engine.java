
package edu.haramaya.cosc3053.Day44;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.sql.SQLException;

public class Day44Engine {

    private static final String URL =
            "jdbc:mysql://localhost:3306/day40_jdbc_db";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static void main(String[] args) {

        System.out.println(
            "=== DAY 44: ACID TRANSACTIONS — COMMIT, ROLLBACK & SAVEPOINTS ==="
        );

        try (Connection connection =
                     DriverManager.getConnection(URL, USER, PASSWORD)) {

            // Get starting balances
            BigDecimal ahmedBefore = getBalance(connection, 1);
            BigDecimal bashaBefore = getBalance(connection, 2);

            // TODO 44.1: Disable automatic commits
            connection.setAutoCommit(false);

            try {
                // Deduct 200 birr from Ahmed
                String debitSQL =
                    "UPDATE Accounts SET balance = balance - ? "
                    + "WHERE account_id = ? AND balance >= ?";

                try (PreparedStatement ps =
                         connection.prepareStatement(debitSQL)) {

                    ps.setBigDecimal(1, new BigDecimal("200.00"));
                    ps.setInt(2, 1);
                    ps.setBigDecimal(3, new BigDecimal("200.00"));

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException(
                            "Ahmed's account not found or insufficient balance."
                        );
                    }
                }

                // Create a savepoint after the debit
                Savepoint transferPoint =
                    connection.setSavepoint("after_debit");

                // Add 200 birr to Basha
                String creditSQL =
                    "UPDATE Accounts SET balance = balance + ? "
                    + "WHERE account_id = ?";

                try (PreparedStatement ps =
                         connection.prepareStatement(creditSQL)) {

                    ps.setBigDecimal(1, new BigDecimal("200.00"));
                    ps.setInt(2, 2);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException(
                            "Basha's account was not found."
                        );
                    }
                }

                // TODO 44.2: Commit successful transfer
                connection.commit();

            } catch (SQLException e) {

                // Undo incomplete transfer
                connection.rollback();
                throw e;
            }

            // Validate the committed transfer
            BigDecimal ahmedAfter = getBalance(connection, 1);
            BigDecimal bashaAfter = getBalance(connection, 2);

            if (ahmedAfter.compareTo(
                    ahmedBefore.subtract(new BigDecimal("200.00"))) != 0
                || bashaAfter.compareTo(
                    bashaBefore.add(new BigDecimal("200.00"))) != 0) {

                throw new SQLException("Transfer validation failed.");
            }

            // Demonstrate SAVEPOINT and ROLLBACK
            connection.setAutoCommit(false);

            try {
                // First temporary operation: add 50 birr
                addMoney(connection, 2, "50.00");

                // Create checkpoint
                Savepoint checkpoint =
                    connection.setSavepoint("my_checkpoint");

                // Second temporary operation: add 100 birr
                addMoney(connection, 2, "100.00");

                // Undo only the second operation
                connection.rollback(checkpoint);

                // Undo the first operation too
                connection.rollback();

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }

            // Confirm temporary operations changed nothing
            if (getBalance(connection, 2).compareTo(bashaAfter) != 0) {
                throw new SQLException("Savepoint validation failed.");
            }

            // TODO 44.3: Output confirmation
            System.out.println("Execution Completed Successfully.");

        } catch (SQLException e) {

            System.out.println("Transaction error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Read an account balance
    private static BigDecimal getBalance(
            Connection connection, int accountId) throws SQLException {

        String sql =
            "SELECT balance FROM Accounts WHERE account_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, accountId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getBigDecimal("balance");
                }

                throw new SQLException("Account not found: " + accountId);
            }
        }
    }

    // Add money to an account
    private static void addMoney(
            Connection connection,
            int accountId,
            String amount) throws SQLException {

        String sql =
            "UPDATE Accounts SET balance = balance + ? "
            + "WHERE account_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setBigDecimal(1, new BigDecimal(amount));
            ps.setInt(2, accountId);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Account not found.");
            }
        }
    }
}
