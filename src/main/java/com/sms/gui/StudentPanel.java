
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

    private final Color BACKGROUND = new Color(244, 247, 252);
    private final Color BLUE = new Color(55, 115, 230);
    private final Color DARK = new Color(35, 48, 68);
    private final Color MUTED = new Color(120, 132, 150);

    public StudentPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(25, 25, 25, 25));

        createHeader();
        createTable();
        createActionButtons();

        loadStudents();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout(15, 15));
        header.setBackground(BACKGROUND);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(BACKGROUND);

        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(DARK);

        JLabel subtitle = new JLabel(
                "Manage student information and academic records."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);
        subtitle.setBorder(new EmptyBorder(6, 0, 0, 0));

        titlePanel.add(title);
        titlePanel.add(subtitle);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel searchLabel = new JLabel("Student ID");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(DARK);

        searchField = new JTextField(12);
        searchField.putClientProperty("JComponent.roundRect", true);
        searchField.setPreferredSize(new Dimension(150, 36));

        JButton searchButton = new JButton("Search");
        styleButton(searchButton, BLUE);

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton, new Color(90, 105, 125));

        searchButton.addActionListener(e -> searchStudent());
        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadStudents();
        });

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        header.add(titlePanel, BorderLayout.NORTH);
        header.add(searchPanel, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
    }

    private void createTable() {

        String[] columns = {
                "ID", "Name", "Email", "Phone", "Course", "Marks"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        studentTable.setRowHeight(42);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 13));
        studentTable.setForeground(DARK);
        studentTable.setBackground(Color.WHITE);
        studentTable.setSelectionBackground(new Color(220, 234, 255));
        studentTable.setSelectionForeground(DARK);
        studentTable.setShowVerticalLines(false);
        studentTable.setShowHorizontalLines(true);
        studentTable.setGridColor(new Color(235, 239, 245));
        studentTable.setIntercellSpacing(new Dimension(0, 1));
        studentTable.setFillsViewportHeight(true);
        studentTable.setAutoCreateRowSorter(true);

        studentTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        studentTable.getTableHeader().setBackground(
                new Color(235, 241, 250)
        );
        studentTable.getTableHeader().setForeground(DARK);
        studentTable.getTableHeader().setPreferredSize(
                new Dimension(0, 42)
        );
        studentTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 235, 243)
                ),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JPanel tableHeading = new JPanel(new BorderLayout());
        tableHeading.setBackground(Color.WHITE);
        tableHeading.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel tableTitle = new JLabel("Student Records");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tableTitle.setForeground(DARK);

        countLabel = new JLabel("0 students");
        countLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        countLabel.setForeground(MUTED);

        tableHeading.add(tableTitle, BorderLayout.WEST);
        tableHeading.add(countLabel, BorderLayout.EAST);

        tableCard.add(tableHeading, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        add(tableCard, BorderLayout.CENTER);
    }

    private void createActionButtons() {

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 12, 5)
        );
        buttonPanel.setBackground(BACKGROUND);

        JButton addButton = new JButton("+ Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");

        styleButton(addButton, BLUE);
        styleButton(updateButton, new Color(20, 150, 125));
        styleButton(deleteButton, new Color(215, 75, 85));

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        button.setBorder(new EmptyBorder(11, 18, 11, 18));
        button.putClientProperty("JButton.buttonType", "roundRect");
    }

    private JPanel createFormPanel(
            String[] labels, JTextField[] fields) {

        JPanel panel = new JPanel(new GridLayout(
                labels.length, 2, 12, 15
        ));

        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        for (int i = 0; i < labels.length; i++) {

            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Arial", Font.BOLD, 13));
            label.setForeground(DARK);

            fields[i].putClientProperty(
                    "JComponent.roundRect", true
            );

            fields[i].setPreferredSize(new Dimension(220, 36));

            panel.add(label);
            panel.add(fields[i]);
        }

        return panel;
    }

    private void loadStudents() {

        tableModel.setRowCount(0);

        try {

            List<Student> students = studentService.getAllStudents();

            for (Student student : students) {

                tableModel.addRow(new Object[]{
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        student.getPhone(),
                        student.getCourse(),
                        student.getMarks()
                });
            }

            countLabel.setText(
                    students.size() + " student(s)"
            );

        } catch (Exception e) {
            showError("Could not load students: " + e.getMessage());
        }
    }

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
                "Email:",
                "Phone:",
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
                        "Please fill in all fields correctly."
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

    private void searchStudent() {

        try {

            int id = Integer.parseInt(
                    searchField.getText().trim()
            );

            Student student = studentService.getStudentById(id);

            tableModel.setRowCount(0);

            if (student != null) {

                tableModel.addRow(new Object[]{
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        student.getPhone(),
                        student.getCourse(),
                        student.getMarks()
                });

                countLabel.setText("1 student found");

            } else {

                countLabel.setText("0 students");

                showError("Student not found.");
            }

        } catch (NumberFormatException e) {
            showError("Enter a valid student ID.");

        } catch (Exception e) {
            showError("Search failed: " + e.getMessage());
        }
    }

    private void updateStudent() {

        int row = studentTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a student from the table first.");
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
                    "Email:",
                    "Phone:",
                    "Course:",
                    "Marks (0-100):"
            };

            JPanel form = createFormPanel(labels, fields);

            int option = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Update Student",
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
            }

        } catch (NumberFormatException e) {
            showError("Marks must be a valid number.");

        } catch (IllegalArgumentException e) {
            showError(e.getMessage());

        } catch (Exception e) {
            showError("Could not update student: " + e.getMessage());
        }
    }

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

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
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

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Student Management",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
