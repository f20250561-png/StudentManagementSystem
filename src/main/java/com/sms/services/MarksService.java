
package com.sms.services;

import com.sms.database.DatabaseManager;
import com.sms.models.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarksService {

    // ADD SUBJECT MARKS
    public boolean addMarks(int studentId, Subject subject) {

        if (subject == null) {
            throw new IllegalArgumentException("Subject cannot be null.");
        }

        new Subject(subject.getSubjectName(), subject.getMarks());

        String sql = """
            INSERT INTO marks (student_id, subject, marks)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, studentId);
                statement.setString(2, subject.getSubjectName());
                statement.setDouble(3, subject.getMarks());

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    updateStudentAverage(connection, studentId);
                }

                connection.commit();
                return rows > 0;

            } catch (SQLException e) {
                rollbackQuietly(connection);
                throw e;
            }

        } catch (SQLException e) {
            System.err.println("Error adding marks: " + e.getMessage());
            return false;
        }
    }

    // GET ALL MARKS FOR A STUDENT
    public List<Subject> getMarksByStudent(int studentId) {

        List<Subject> subjects = new ArrayList<>();

        String sql = """
            SELECT subject, marks
            FROM marks
            WHERE student_id = ?
            ORDER BY id
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    subjects.add(new Subject(
                            result.getString("subject"),
                            result.getDouble("marks")
                    ));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving marks: " + e.getMessage());
        }

        return subjects;
    }

    // UPDATE SUBJECT MARKS
    public boolean updateMarks(
            int studentId,
            String subject,
            double marks) {

        new Subject(subject, marks);

        String sql = """
            UPDATE marks
            SET marks = ?
            WHERE student_id = ? AND subject = ?
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setDouble(1, marks);
                statement.setInt(2, studentId);
                statement.setString(3, subject);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    updateStudentAverage(connection, studentId);
                }

                connection.commit();
                return rows > 0;

            } catch (SQLException e) {
                rollbackQuietly(connection);
                throw e;
            }

        } catch (SQLException e) {
            System.err.println("Error updating marks: " + e.getMessage());
            return false;
        }
    }

    // DELETE SUBJECT MARKS
    public boolean deleteMarks(int studentId, String subject) {

        String sql = """
            DELETE FROM marks
            WHERE student_id = ? AND subject = ?
            """;

        try (Connection connection = DatabaseManager.getConnection()) {

            connection.setAutoCommit(false);

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, studentId);
                statement.setString(2, subject);

                int rows = statement.executeUpdate();

                if (rows > 0) {
                    updateStudentAverage(connection, studentId);
                }

                connection.commit();
                return rows > 0;

            } catch (SQLException e) {
                rollbackQuietly(connection);
                throw e;
            }

        } catch (SQLException e) {
            System.err.println("Error deleting marks: " + e.getMessage());
            return false;
        }
    }

    // RECALCULATE OVERALL STUDENT MARKS
    private void updateStudentAverage(
            Connection connection,
            int studentId) throws SQLException {

        String sql = """
            UPDATE students
            SET marks = COALESCE(
                (
                    SELECT AVG(marks)
                    FROM marks
                    WHERE student_id = ?
                ),
                0
            )
            WHERE id = ?
            """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setInt(2, studentId);

            statement.executeUpdate();
        }
    }

    // ROLLBACK IF A DATABASE OPERATION FAILS
    private void rollbackQuietly(Connection connection) {
        try {
            connection.rollback();
        } catch (SQLException e) {
            System.err.println("Rollback failed: " + e.getMessage());
        }
    }
}
