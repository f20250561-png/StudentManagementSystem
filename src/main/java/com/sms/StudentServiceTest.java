
package com.sms;

import com.sms.database.DatabaseManager;
import com.sms.models.Student;
import com.sms.services.StudentService;

public class StudentServiceTest {

    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        StudentService service = new StudentService();

        Student student = new Student(
            101,
            "Rahul Sharma",
            "rahul@example.com",
            "9876543210",
            "Computer Science",
            92
        );

        // CREATE
        System.out.println("Adding student: "
                + service.addStudent(student));

        // READ
        System.out.println("\nAll Students:");

        service.getAllStudents().forEach(s ->
            System.out.println(
                s.getId() + " | " +
                s.getName() + " | " +
                s.getCourse() + " | " +
                s.getMarks()
            )
        );

        // SEARCH
        Student found = service.getStudentById(101);

        System.out.println("\nSearch Result:");

        if (found != null) {
            System.out.println(found.getName());
        }

        // UPDATE
        if (found != null) {
            found.setMarks(95);

            System.out.println("\nUpdating student: "
                    + service.updateStudent(found));
        }

        // DELETE
        System.out.println("\nDeleting student: "
                + service.deleteStudent(101));
    }
}

