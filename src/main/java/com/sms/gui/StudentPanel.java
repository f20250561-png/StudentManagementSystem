
package com.sms.gui;

import com.sms.models.Student;
import com.sms.services.StudentService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentPanel extends JPanel {

    private final StudentService studentService = new StudentService();

    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel countLabel;
    private JLabel selectedLabel;

    public StudentPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BlueNovaTheme.BACKGROUND);
        setBorder(new EmptyBorder(25, 28, 25, 28));

        createHeader();
        createTable();
        createActionButtons();

        loadStudents();
    }

    // ==========================================
    // HEADER
    // ==========================================

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout(15, 15));
        header.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Student Management");
        title.setFont(BlueNovaTheme.FONT_TITLE);
        title.setForeground(BlueNovaTheme.TEXT);

        JLabel subtitle = new JLabel(
                "Manage student profiles, academic information and records."
        );
        subtitle.setFont(BlueNovaTheme.FONT_REGULAR);
        subtitle.setForeground(BlueNovaTheme.MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 9, 5));
        searchPanel.setOpaque(false);

        searchField = new JTextField(13);
        BlueNovaTheme.styleTextField(searchField);
        searchField.setToolTipText("Enter student ID");

        JButton searchButton = BlueNovaTheme.createButton("Search");
        JButton refreshButton = createSecondaryButton("Refresh");

        searchButton.addActionListener(e -> searchStudent());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadStudents();
        });

        searchField.addActionListener(e -> searchStudent());

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    // ==========================================
    // STUDENT TABLE
    // ==========================================

    private void createTable() {

        String[] columns = {
                "STUDENT ID",
                "FULL NAME",
                "EMAIL ADDRESS",
                "PHONE",
                "COURSE",
                "MARKS"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        BlueNovaTheme.styleTable(studentTable);

        studentTable.setAutoCreateRowSorter(true);
        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        studentTable.getColumnModel().getColumn(0).setPreferredWidth(95);
        studentTable.getColumnModel().getColumn(1).setPreferredWidth(160);
        studentTable.getColumnModel().getColumn(2).setPreferredWidth(210);
        studentTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        studentTable.getColumnModel().getColumn(4).setPreferredWidth(170);
        studentTable.getColumnModel().getColumn(5).setPreferredWidth(80);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(BlueNovaTheme.WHITE);

        JPanel card = BlueNovaTheme.createCard(new BorderLayout(0, 15));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);

        JPanel headingText = new JPanel();
        headingText.setOpaque(false);
        headingText.setLayout(new BoxLayout(headingText, BoxLayout.Y_AXIS));

        JLabel tableTitle = BlueNovaTheme.createSectionTitle(
                "Student Directory"
        );

        JLabel tableSubtitle = BlueNovaTheme.createMutedLabel(
                "View and manage all registered students"
        );

        headingText.add(tableTitle);
        headingText.add(Box.createVerticalStrut(5));
        headingText.add(tableSubtitle);

        countLabel = new JLabel("0 students");
        countLabel.setFont(BlueNovaTheme.FONT_MEDIUM);
        countLabel.setForeground(BlueNovaTheme.BLUE_DARK);

        heading.add(headingText, BorderLayout.WEST);
        heading.add(countLabel, BorderLayout.EAST);

        card.add(heading, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        add(card, BorderLayout.CENTER);

        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                boolean selected = studentTable.getSelectedRow() != -1;

                selectedLabel.setText(
                        selected ? "1 student selected" : "No student selected"
                );
            }
        });
    }

    // ==========================================
    // ACTION BAR
    // ==========================================

    private void createActionButtons() {

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        selectedLabel = BlueNovaTheme.createMutedLabel(
                "No student selected"
        );

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        buttons.setOpaque(false);

        JButton addButton = BlueNovaTheme.createButton("+ Add Student");

        JButton updateButton = BlueNovaTheme.createButton(
                "Edit Student",
                new Color(20, 150, 125),
                new Color(12, 120, 105)
        );

        JButton deleteButton = BlueNovaTheme.createButton(
                "Delete",
                new Color(220, 65, 85),
                new Color(180, 45, 65)
        );

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);

        bottom.add(selectedLabel, BorderLayout.WEST);
        bottom.add(buttons, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);
    }

    // ==========================================
    // SECONDARY BUTTON
    // ==========================================

    private JButton createSecondaryButton(String text) {

        JButton button = new JButton(text);

        button.setFont(BlueNovaTheme.FONT_MEDIUM);
        button.setForeground(BlueNovaTheme.NAVY);
        button.setBackground(BlueNovaTheme.WHITE);
        button.setFocusPainted(false);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        BlueNovaTheme.BORDER, 1, true
                ),
                new EmptyBorder(10, 16, 10, 16)
        ));

        return button;
    }

    // ==========================================
    // FORM DESIGN
    // ==========================================

    private JPanel createFormPanel(
            String[] labels,
            JTextField[] fields) {

        JPanel panel = new JPanel(new GridLayout(
                labels.length, 2, 15, 15
        ));

        panel.setBackground(BlueNovaTheme.WHITE);
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));

        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i]);
            label.setFont(BlueNovaTheme.FONT_MEDIUM);
            label.setForeground(BlueNovaTheme.TEXT);

            BlueNovaTheme.styleTextField(fields[i]);

            panel.add(label);
            panel.add(fields[i]);
        }

        return panel;
    }

    // ==========================================
    // LOAD STUDENTS
    // ==========================================

    private void loadStudents() {

        tableModel.setRowCount(0);

        try {

            List<Student> students = studentService.getAllStudents();

            for (Student student : students) {

                addStudentRow(student);
            }

            updateCount(students.size());

        } catch (Exception e) {

            showError("Could not load students: " + e.getMessage());
        }
    }

    private void addStudentRow(Student student) {

        tableModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getMarks()
        });
    }

    private void updateCount(int count) {

        countLabel.setText(
                count + (count == 1 ? " student" : " students")
        );
    }

    // ==========================================
    // ADD STUDENT
    // ==========================================

    private void addStudent() {

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField courseField = new JTextField();
        JTextField marksField = new JTextField("0");

        JTextField[] fields = {
                idField, nameField, emailField,
                phoneField, courseField, marksField
        };

        String[] labels = {
                "Student ID:",
                "Full Name:",
                "Email Address:",
                "Phone Number:",
                "Course:",
                "Marks (0-100):"
        };

        JPanel form = createFormPanel(labels, fields);

        int option = JOptionPane.showConfirmDialog(
                this,
                form,
                "Add New Student",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String course = courseField.getText().trim();

            double marks = Double.parseDouble(
                    marksField.getText().trim()
            );

            if (id <= 0 || name.isEmpty() || email.isEmpty()
                    || phone.isEmpty() || course.isEmpty()) {

                throw new IllegalArgumentException(
                        "Please complete all fields correctly."
                );
            }

            Student student = new Student(
                    id, name, email, phone, course, marks
            );

            if (studentService.addStudent(student)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadStudents();

            } else {

                showError(
                        "Could not add student. The ID may already exist."
                );
            }

        } catch (NumberFormatException e) {

            showError("Student ID and marks must be valid numbers.");

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());

        } catch (Exception e) {

            showError("Could not add student: " + e.getMessage());
        }
    }

    // ==========================================
    // SEARCH STUDENT
    // ==========================================

    private void searchStudent() {

        try {

            int id = Integer.parseInt(
                    searchField.getText().trim()
            );

            Student student = studentService.getStudentById(id);

            tableModel.setRowCount(0);

            if (student != null) {

                addStudentRow(student);
                updateCount(1);

            } else {

                updateCount(0);
                showError("Student not found.");
            }

        } catch (NumberFormatException e) {

            showError("Enter a valid student ID.");

        } catch (Exception e) {

            showError("Search failed: " + e.getMessage());
        }
    }

    // ==========================================
    // UPDATE STUDENT
    // ==========================================

    private void updateStudent() {

        int row = studentTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a student first.");
            return;
        }

        int modelRow = studentTable.convertRowIndexToModel(row);

        int id = ((Number) tableModel.getValueAt(
                modelRow, 0
        )).intValue();

        try {

            Student student = studentService.getStudentById(id);

            if (student == null) {
                showError("Student could not be found.");
                loadStudents();
                return;
            }

            JTextField nameField = new JTextField(student.getName());
            JTextField emailField = new JTextField(student.getEmail());
            JTextField phoneField = new JTextField(student.getPhone());
            JTextField courseField = new JTextField(student.getCourse());
            JTextField marksField = new JTextField(
                    String.valueOf(student.getMarks())
            );

            JTextField[] fields = {
                    nameField, emailField, phoneField,
                    courseField, marksField
            };

            String[] labels = {
                    "Full Name:",
                    "Email Address:",
                    "Phone Number:",
                    "Course:",
                    "Marks (0-100):"
            };

            JPanel form = createFormPanel(labels, fields);

            int option = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Edit Student — ID " + id,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String course = courseField.getText().trim();

            double marks = Double.parseDouble(
                    marksField.getText().trim()
            );

            if (name.isEmpty() || email.isEmpty()
                    || phone.isEmpty() || course.isEmpty()) {

                throw new IllegalArgumentException(
                        "All fields are required."
                );
            }

            student.setName(name);
            student.setEmail(email);
            student.setPhone(phone);
            student.setCourse(course);
            student.setMarks(marks);

            if (studentService.updateStudent(student)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadStudents();

            } else {

                showError("Could not update student.");
            }

        } catch (NumberFormatException e) {

            showError("Marks must be a valid number.");

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());

        } catch (Exception e) {

            showError("Could not update student: " + e.getMessage());
        }
    }

    // ==========================================
    // DELETE STUDENT
    // ==========================================

    private void deleteStudent() {

        int row = studentTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a student first.");
            return;
        }

        int modelRow = studentTable.convertRowIndexToModel(row);

        int id = ((Number) tableModel.getValueAt(
                modelRow, 0
        )).intValue();

        String name = String.valueOf(
                tableModel.getValueAt(modelRow, 1)
        );

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Delete " + name + " (ID: " + id + ")?\n\n"
                        + "This action cannot be undone.",
                "Confirm Student Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            try {

                if (studentService.deleteStudent(id)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student deleted successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    loadStudents();

                } else {

                    showError("Could not delete student.");
                }

            } catch (Exception e) {

                showError("Delete failed: " + e.getMessage());
            }
        }
    }

    // ==========================================
    // ERROR MESSAGE
    // ==========================================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Blue Nova | Student Management",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
