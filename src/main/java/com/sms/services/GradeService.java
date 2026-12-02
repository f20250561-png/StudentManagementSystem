
package com.sms.services;

import com.sms.models.Subject;
import java.util.List;

public class GradeService {

    // Calculate average percentage
    public double calculatePercentage(List<Subject> subjects) {

        if (subjects == null || subjects.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Subject subject : subjects) {
            total += subject.getMarks();
        }

        return total / subjects.size();
    }

    // Calculate grade
    public String calculateGrade(double percentage) {

        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";

        return "F";
    }

    // Overloaded method
    public String calculateGrade(List<Subject> subjects) {

        return calculateGrade(calculatePercentage(subjects));
    }

    // Determine pass or fail
    public String getResult(double percentage) {

        return percentage >= 40 ? "PASS" : "FAIL";
    }
}
