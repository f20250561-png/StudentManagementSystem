
package com.sms;

import com.sms.database.DatabaseManager;
import com.sms.models.Student;
import com.sms.models.Subject;
import com.sms.services.StudentService;
import com.sms.services.MarksService;
import com.sms.services.GradeService;

import java.util.List;

public class MarksServiceTest {

    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        StudentService studentService = new StudentService();
        MarksService marksService = new MarksService();
        GradeService gradeService = new GradeService();

        // Create a test student
        Student student = new Student(
            301,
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

        // Add subject marks
        marksService.addMarks(301, new Subject("Mathematics", 92));
        marksService.addMarks(301, new Subject("Java Programming", 85));
        marksService.addMarks(301, new Subject("Digital Design", 78));
        marksService.addMarks(301, new Subject("Database Systems", 88));

        // Retrieve marks
        List<Subject> subjects = marksService.getMarksByStudent(301);

        System.out.println("\nSTUDENT MARKS");

        for (Subject subject : subjects) {
            System.out.println(
                subject.getSubjectName() + ": " + subject.getMarks()
            );
        }

        // Calculate results
        double percentage = gradeService.calculatePercentage(subjects);

        System.out.println("\nPercentage: " + percentage + "%");
        System.out.println("Grade: " +
            gradeService.calculateGrade(subjects));
        System.out.println("Result: " +
            gradeService.getResult(percentage));

        // Update marks
        System.out.println("\nUpdating Mathematics marks: " +
            marksService.updateMarks(301, "Mathematics", 95));

        // Clean up test data
        System.out.println("Deleting test marks: " +
            marksService.deleteMarks(301, "Mathematics"));

        System.out.println("Deleting test student: " +
            studentService.deleteStudent(301));
    }
}
