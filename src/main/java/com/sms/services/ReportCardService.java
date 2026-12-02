
package com.sms.services;

import com.sms.models.Student;
import com.sms.models.Subject;

import java.util.List;

public class ReportCardService {

    private final GradeService gradeService = new GradeService();

    public String generateReportCard(
            Student student, List<Subject> subjects) {

        if (student == null) {
            throw new IllegalArgumentException("Student not found.");
        }

        if (subjects == null || subjects.isEmpty()) {
            throw new IllegalArgumentException(
                "No subject marks available."
            );
        }

        double percentage =
                gradeService.calculatePercentage(subjects);

        String grade = gradeService.calculateGrade(percentage);

        String result = gradeService.getResult(percentage);

        StringBuilder report = new StringBuilder();

        report.append("====================================\n");
        report.append("       STUDENT REPORT CARD\n");
        report.append("====================================\n\n");

        report.append("Student ID : ").append(student.getId()).append("\n");
        report.append("Name       : ").append(student.getName()).append("\n");
        report.append("Email      : ").append(student.getEmail()).append("\n");
        report.append("Phone      : ").append(student.getPhone()).append("\n");
        report.append("Course     : ").append(student.getCourse()).append("\n");

        report.append("\n------------------------------------\n");
        report.append("SUBJECT                  MARKS\n");
        report.append("------------------------------------\n");

        for (Subject subject : subjects) {

            report.append(String.format(
                "%-25s %.2f%n",
                subject.getSubjectName(),
                subject.getMarks()
            ));
        }

        report.append("------------------------------------\n");

        report.append(String.format(
            "Percentage : %.2f%%%n", percentage
        ));

        report.append("Grade      : ").append(grade).append("\n");
        report.append("Result     : ").append(result).append("\n");

        report.append("\n====================================\n");
        report.append("       END OF REPORT CARD\n");
        report.append("====================================\n");

        return report.toString();
    }
}

