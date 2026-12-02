package com.sms.models;

import com.sms.interfaces.GradeCalculable;
import com.sms.interfaces.ReportGeneratable;

public class Student extends Person implements GradeCalculable, ReportGeneratable {

    private String course;
    private double marks;

    public Student(int id, String name, String email,
                   String phone, String course, double marks) {

        super(id, name, email, phone);
        this.course = course;
        setMarks(marks);
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100."
            );
        }

        this.marks = marks;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public double calculatePercentage() {
        return marks;
    }

    @Override
    public String calculateGrade() {

        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";

        return "F";
    }

    @Override
    public String generateReport() {

        return "STUDENT REPORT CARD\n"
                + "-------------------------\n"
                + "ID: " + getId() + "\n"
                + "Name: " + getName() + "\n"
                + "Course: " + course + "\n"
                + "Marks: " + marks + "\n"
                + "Percentage: " + calculatePercentage() + "%\n"
                + "Grade: " + calculateGrade();
    }
}
