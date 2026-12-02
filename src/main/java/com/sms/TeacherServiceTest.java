
package com.sms;

import com.sms.database.DatabaseManager;
import com.sms.models.Teacher;
import com.sms.services.TeacherService;

public class TeacherServiceTest {

    public static void main(String[] args) {

        DatabaseManager.initializeDatabase();

        TeacherService service = new TeacherService();

        Teacher teacher = new Teacher(
            201,
            "Anita Sharma",
            "anita@example.com",
            "9876543211",
            "Mathematics"
        );

        // CREATE
        System.out.println("Adding teacher: "
                + service.addTeacher(teacher));

        // READ
        System.out.println("\nAll Teachers:");

        service.getAllTeachers().forEach(t ->
            System.out.println(
                t.getId() + " | " +
                t.getName() + " | " +
                t.getSubjectSpecialization()
            )
        );

        // SEARCH
        Teacher found = service.getTeacherById(201);

        System.out.println("\nSearch Result:");

        if (found != null) {
            System.out.println(found.getName());
        }

        // UPDATE
        if (found != null) {
            found.setSubjectSpecialization("Physics");

            System.out.println("\nUpdating teacher: "
                    + service.updateTeacher(found));
        }

        // DELETE
        System.out.println("\nDeleting teacher: "
                + service.deleteTeacher(201));
    }
}
