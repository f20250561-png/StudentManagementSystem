
package com.sms.services;

import com.sms.database.DatabaseManager;
import com.sms.models.Teacher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherService {

    // CREATE: Add teacher
    public boolean addTeacher(Teacher teacher) {

        String sql = """
            INSERT INTO teachers
            (id, name, email, phone, specialization)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, teacher.getId());
            statement.setString(2, teacher.getName());
            statement.setString(3, teacher.getEmail());
            statement.setString(4, teacher.getPhone());
            statement.setString(5, teacher.getSubjectSpecialization());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding teacher: " + e.getMessage());
            return false;
        }
    }

    // READ: Get all teachers
    public List<Teacher> getAllTeachers() {

        List<Teacher> teachers = new ArrayList<>();

        String sql = "SELECT * FROM teachers ORDER BY id";

        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {

                teachers.add(new Teacher(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("email"),
                    result.getString("phone"),
                    result.getString("specialization")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving teachers: " + e.getMessage());
        }

        return teachers;
    }

    // SEARCH: Find teacher by ID
    public Teacher getTeacherById(int id) {

        String sql = "SELECT * FROM teachers WHERE id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new Teacher(
                        result.getInt("id"),
                        result.getString("name"),
                        result.getString("email"),
                        result.getString("phone"),
                        result.getString("specialization")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error searching teacher: " + e.getMessage());
        }

        return null;
    }

    // UPDATE: Modify teacher
    public boolean updateTeacher(Teacher teacher) {

        String sql = """
            UPDATE teachers
            SET name = ?, email = ?, phone = ?, specialization = ?
            WHERE id = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, teacher.getName());
            statement.setString(2, teacher.getEmail());
            statement.setString(3, teacher.getPhone());
            statement.setString(4, teacher.getSubjectSpecialization());
            statement.setInt(5, teacher.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating teacher: " + e.getMessage());
            return false;
        }
    }

    // DELETE: Remove teacher
    public boolean deleteTeacher(int id) {

        String sql = "DELETE FROM teachers WHERE id = ?";

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting teacher: " + e.getMessage());
            return false;
        }
    }
}
