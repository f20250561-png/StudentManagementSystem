
package com.sms.services;

import com.sms.database.DatabaseManager;
import com.sms.models.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    // CREATE: Add a student
    public boolean addStudent(Student student) {

        String sql = """
            INSERT INTO students
            (id, name, email, phone, course, marks)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, student.getId());
            statement.setString(2, student.getName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getPhone());
            statement.setString(5, student.getCourse());
            statement.setDouble(6, student.getMarks());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    // READ: Get all students
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {

                Student student = new Student(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("email"),
                    result.getString("phone"),
                    result.getString("course"),
                    result.getDouble("marks")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving students: " + e.getMessage());
        }

        return students;
    }

    // SEARCH: Find student by ID
    public Student getStudentById(int id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new Student(
                        result.getInt("id"),
                        result.getString("name"),
                        result.getString("email"),
                        result.getString("phone"),
                        result.getString("course"),
                        result.getDouble("marks")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error searching student: " + e.getMessage());
        }

        return null;
    }

    // UPDATE: Modify student details
    public boolean updateStudent(Student student) {

        String sql = """
            UPDATE students
            SET name = ?, email = ?, phone = ?, course = ?, marks = ?
            WHERE id = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, student.getName());
            statement.setString(2, student.getEmail());
            statement.setString(3, student.getPhone());
            statement.setString(4, student.getCourse());
            statement.setDouble(5, student.getMarks());
            statement.setInt(6, student.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            return false;
        }
    }

    // DELETE: Remove a student
    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }
}

