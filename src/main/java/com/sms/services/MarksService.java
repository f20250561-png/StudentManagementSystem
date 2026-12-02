
package com.sms.services;

import com.sms.database.DatabaseManager;
import com.sms.models.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarksService {

    // Add subject marks
    public boolean addMarks(int studentId, Subject subject) {

        String sql = """
            INSERT INTO marks (student_id, subject, marks)
            VALUES (?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setString(2, subject.getSubjectName());
            statement.setDouble(3, subject.getMarks());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding marks: " + e.getMessage());
            return false;
        }
    }

    // Get all marks for a student
    public List<Subject> getMarksByStudent(int studentId) {

        List<Subject> subjects = new ArrayList<>();

        String sql = """
            SELECT subject, marks
            FROM marks
            WHERE student_id = ?
            ORDER BY id
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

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

    // Update marks for a subject
    public boolean updateMarks(int studentId, String subject, double marks) {

        // Validate before accessing the database
        new Subject(subject, marks);

        String sql = """
            UPDATE marks
            SET marks = ?
            WHERE student_id = ? AND subject = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDouble(1, marks);
            statement.setInt(2, studentId);
            statement.setString(3, subject);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating marks: " + e.getMessage());
            return false;
        }
    }

    // Delete subject marks
    public boolean deleteMarks(int studentId, String subject) {

        String sql = """
            DELETE FROM marks
            WHERE student_id = ? AND subject = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setString(2, subject);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting marks: " + e.getMessage());
            return false;
        }
    }
}

