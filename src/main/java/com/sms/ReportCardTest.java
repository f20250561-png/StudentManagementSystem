
package com.sms;

import com.sms.database.DatabaseManager;
import com.sms.models.Student;
import com.sms.models.Subject;
import com.sms.services.StudentService;
import com.sms.services.MarksService;
import com.sms.services.ReportCardService;
import com.sms.utils.FileManager;

import java.util.List;

public class ReportCardTest {

    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        StudentService studentService = new StudentService();
        MarksService marksService = new MarksService();
        ReportCardService reportService = new ReportCardService();

        // Create test student
        Student student = new Student(
            401,
            "Rahul Sharma",
            "rahul@example.com",
            "9876543210",
            "Computer Science",
            0
        );

        if (!studentService.addStudent(student)) {
            System.out.println("Could not create test student.");
            return;
        }

        // Add marks
        marksService.addMarks(401, new Subject("Mathematics", 92));
        marksService.addMarks(401, new Subject("Java Programming", 85));
        marksService.addMarks(401, new Subject("Digital Design", 78));
        marksService.addMarks(401, new Subject("Database Systems", 88));

        // Retrieve saved records
        Student savedStudent = studentService.getStudentById(401);

        List<Subject> subjects =
                marksService.getMarksByStudent(401);

        // Generate report
        String report =
                reportService.generateReportCard(savedStudent, subjects);

        System.out.println(report);

        // Save report to file
        try {
            FileManager.saveReport(
                report,
                "Rahul_Sharma_Report.txt"
            );

        } catch (Exception e) {
            System.err.println(
                "Could not save report: " + e.getMessage()
            );
        }

        // Clean up test records
        marksService.deleteMarks(401, "Mathematics");
        marksService.deleteMarks(401, "Java Programming");
        marksService.deleteMarks(401, "Digital Design");
        marksService.deleteMarks(401, "Database Systems");

        studentService.deleteStudent(401);
    }
}
