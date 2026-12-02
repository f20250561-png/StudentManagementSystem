
package com.sms.services;

import com.sms.database.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AttendanceService {

    // Mark attendance or update an existing record
    public void markAttendance(
            int studentId,
            LocalDate date,
            String status) throws SQLException {

        if (studentId <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive."
            );
        }

        if (date == null) {
            throw new IllegalArgumentException(
                    "Attendance date cannot be empty."
            );
        }

        if (!"PRESENT".equals(status) && !"ABSENT".equals(status)) {
            throw new IllegalArgumentException(
                    "Status must be PRESENT or ABSENT."
            );
        }

        String sql = """
            INSERT INTO attendance
                (student_id, attendance_date, status)
            VALUES (?, ?, ?)
            ON CONFLICT(student_id, attendance_date)
            DO UPDATE SET status = excluded.status
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setString(2, date.toString());
            statement.setString(3, status);

            statement.executeUpdate();
        }
    }

    // Get attendance records for a particular date
    public List<String[]> getAttendanceByDate(
            LocalDate date) throws SQLException {

        List<String[]> records = new ArrayList<>();

        String sql = """
            SELECT attendance.id,
                   attendance.student_id,
                   students.name,
                   attendance.attendance_date,
                   attendance.status
            FROM attendance
            JOIN students
                ON attendance.student_id = students.id
            WHERE attendance.attendance_date = ?
            ORDER BY students.name
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, date.toString());

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    records.add(new String[]{
                            String.valueOf(result.getInt("id")),
                            String.valueOf(result.getInt("student_id")),
                            result.getString("name"),
                            result.getString("attendance_date"),
                            result.getString("status")
                    });
                }
            }
        }

        return records;
    }

    // Get attendance history for one student
    public List<String[]> getAttendanceByStudent(
            int studentId) throws SQLException {

        List<String[]> records = new ArrayList<>();

        String sql = """
            SELECT attendance_date, status
            FROM attendance
            WHERE student_id = ?
            ORDER BY attendance_date DESC
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    records.add(new String[]{
                            result.getString("attendance_date"),
                            result.getString("status")
                    });
                }
            }
        }

        return records;
    }

    // Calculate attendance percentage
    public double getAttendancePercentage(
            int studentId) throws SQLException {

        String sql = """
            SELECT
                COUNT(*) AS total,
                SUM(CASE WHEN status = 'PRESENT'
                    THEN 1 ELSE 0 END) AS present
            FROM attendance
            WHERE student_id = ?
            """;

        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    int total = result.getInt("total");
                    int present = result.getInt("present");

                    if (total == 0) {
                        return 0.0;
                    }

                    return (present * 100.0) / total;
                }
            }
        }

        return 0.0;
    }
}

