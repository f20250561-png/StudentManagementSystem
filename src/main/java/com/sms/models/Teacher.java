package com.sms.models;

public class Teacher extends Person {

    private String subjectSpecialization;

    public Teacher(int id, String name, String email,
                   String phone, String subjectSpecialization) {

        super(id, name, email, phone);
        this.subjectSpecialization = subjectSpecialization;
    }

    public String getSubjectSpecialization() {
        return subjectSpecialization;
    }

    public void setSubjectSpecialization(String subjectSpecialization) {
        this.subjectSpecialization = subjectSpecialization;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }
}