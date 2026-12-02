
package com.sms.gui;

import com.sms.models.Teacher;
import com.sms.services.TeacherService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TeacherPanel extends JPanel {

    private final TeacherService teacherService = new TeacherService();

    private JTable teacherTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel countLabel;

    private final Color BACKGROUND = new Color(244, 247, 252);
    private final Color BLUE = new Color(55, 115, 230);
    private final Color DARK = new Color(35, 48, 68);
    private final Color MUTED = new Color(120, 132, 150);

    public TeacherPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(25, 25, 25, 25));

        createHeader();
        createTable();
        createActionButtons();

        loadTeachers();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout(15, 15));
        header.setBackground(BACKGROUND);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(BACKGROUND);

        JLabel title = new JLabel("Teacher Management");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(DARK);

        JLabel subtitle = new JLabel(
                "Manage teaching staff and subject specializations."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);
        subtitle.setBorder(new EmptyBorder(6, 0, 0, 0));

        titlePanel.add(title);
        titlePanel.add(subtitle);

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(8, 10, 8, 10));

        JLabel searchLabel = new JLabel("Teacher ID");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(DARK);

        searchField = new JTextField(12);
        searchField.putClientProperty("JComponent.roundRect", true);
        searchField.setPreferredSize(new Dimension(150, 36));

        JButton searchButton = new JButton("Search");
        styleButton(searchButton, BLUE);

        JButton refreshButton = new JButton("Refresh");
        styleButton(refreshButton, new Color(90, 105, 125));

        searchButton.addActionListener(e -> searchTeacher());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadTeachers();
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

        tableModel = new DefaultTableModel(
                new String[]{
                        "ID", "Name", "Email", "Phone", "Specialization"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        teacherTable = new JTable(tableModel);

        teacherTable.setRowHeight(42);
        teacherTable.setFont(new Font("Arial", Font.PLAIN, 13));
        teacherTable.setForeground(DARK);
        teacherTable.setBackground(Color.WHITE);
        teacherTable.setSelectionBackground(new Color(220, 234, 255));
        teacherTable.setSelectionForeground(DARK);
        teacherTable.setShowVerticalLines(false);
        teacherTable.setShowHorizontalLines(true);
        teacherTable.setGridColor(new Color(235, 239, 245));
        teacherTable.setIntercellSpacing(new Dimension(0, 1));
        teacherTable.setFillsViewportHeight(true);
        teacherTable.setAutoCreateRowSorter(true);

        teacherTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        teacherTable.getTableHeader().setBackground(
                new Color(235, 241, 250)
        );
        teacherTable.getTableHeader().setForeground(DARK);
        teacherTable.getTableHeader().setPreferredSize(
                new Dimension(0, 42)
        );
        teacherTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(teacherTable);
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

        JLabel tableTitle = new JLabel("Teacher Records");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tableTitle.setForeground(DARK);

        countLabel = new JLabel("0 teachers");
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

        JButton addButton = new JButton("+ Add Teacher");
        JButton updateButton = new JButton("Update Teacher");
        JButton deleteButton = new JButton("Delete Teacher");

        styleButton(addButton, BLUE);
        styleButton(updateButton, new Color(20, 150, 125));
        styleButton(deleteButton, new Color(215, 75, 85));

        addButton.addActionListener(e -> addTeacher());
        updateButton.addActionListener(e -> updateTeacher());
        deleteButton.addActionListener(e -> deleteTeacher());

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

    private void loadTeachers() {

        tableModel.setRowCount(0);

        try {

            List<Teacher> teachers = teacherService.getAllTeachers();

            for (Teacher teacher : teachers) {

                tableModel.addRow(new Object[]{
                        teacher.getId(),
                        teacher.getName(),
                        teacher.getEmail(),
                        teacher.getPhone(),
                        teacher.getSubjectSpecialization()
                });
            }

            countLabel.setText(teachers.size() + " teacher(s)");

        } catch (Exception ex) {
            showError("Could not load teachers: " + ex.getMessage());
        }
    }

    private void addTeacher() {

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField specializationField = new JTextField();

        JTextField[] fields = {
                idField, nameField, emailField,
                phoneField, specializationField
        };

        String[] labels = {
                "Teacher ID:",
                "Full Name:",
                "Email:",
                "Phone:",
                "Subject Specialization:"
        };

        JPanel form = createFormPanel(labels, fields);

        int option = JOptionPane.showConfirmDialog(
                this,
                form,
                "Add New Teacher",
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
            String specialization = specializationField.getText().trim();

            if (id <= 0 || name.isEmpty() || email.isEmpty()
                    || phone.isEmpty() || specialization.isEmpty()) {

                throw new IllegalArgumentException(
                        "Please fill in all fields correctly."
                );
            }

            Teacher teacher = new Teacher(
                    id, name, email, phone, specialization
            );

            teacherService.addTeacher(teacher);

            JOptionPane.showMessageDialog(
                    this,
                    "Teacher added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTeachers();

        } catch (NumberFormatException ex) {
            showError("Teacher ID must be a valid number.");

        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());

        } catch (Exception ex) {
            showError("Could not add teacher: " + ex.getMessage());
        }
    }

    private void searchTeacher() {

        try {

            int id = Integer.parseInt(searchField.getText().trim());

            Teacher teacher = teacherService.getTeacherById(id);

            tableModel.setRowCount(0);

            if (teacher == null) {
                countLabel.setText("0 teachers");
                showError("Teacher not found.");
                return;
            }

            tableModel.addRow(new Object[]{
                    teacher.getId(),
                    teacher.getName(),
                    teacher.getEmail(),
                    teacher.getPhone(),
                    teacher.getSubjectSpecialization()
            });

            countLabel.setText("1 teacher found");

        } catch (NumberFormatException ex) {
            showError("Enter a valid numeric Teacher ID.");

        } catch (Exception ex) {
            showError("Search failed: " + ex.getMessage());
        }
    }

    private void updateTeacher() {

        int row = teacherTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a teacher from the table first.");
            return;
        }

        int modelRow = teacherTable.convertRowIndexToModel(row);

        int id = ((Number) tableModel.getValueAt(
                modelRow, 0
        )).intValue();

        try {

            Teacher teacher = teacherService.getTeacherById(id);

            if (teacher == null) {
                showError("Teacher could not be found.");
                loadTeachers();
                return;
            }

            JTextField nameField = new JTextField(teacher.getName());
            JTextField emailField = new JTextField(teacher.getEmail());
            JTextField phoneField = new JTextField(teacher.getPhone());
            JTextField specializationField =
                    new JTextField(teacher.getSubjectSpecialization());

            JTextField[] fields = {
                    nameField, emailField,
                    phoneField, specializationField
            };

            String[] labels = {
                    "Full Name:",
                    "Email:",
                    "Phone:",
                    "Subject Specialization:"
            };

            JPanel form = createFormPanel(labels, fields);

            int option = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Update Teacher",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (option != JOptionPane.OK_OPTION) {
                return;
            }

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String specialization = specializationField.getText().trim();

            if (name.isEmpty() || email.isEmpty()
                    || phone.isEmpty() || specialization.isEmpty()) {

                throw new IllegalArgumentException(
                        "All fields are required."
                );
            }

            teacher.setName(name);
            teacher.setEmail(email);
            teacher.setPhone(phone);
            teacher.setSubjectSpecialization(specialization);

            teacherService.updateTeacher(teacher);

            JOptionPane.showMessageDialog(
                    this,
                    "Teacher updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTeachers();

        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());

        } catch (Exception ex) {
            showError("Could not update teacher: " + ex.getMessage());
        }
    }

    private void deleteTeacher() {

        int row = teacherTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a teacher from the table first.");
            return;
        }

        int modelRow = teacherTable.convertRowIndexToModel(row);

        int id = ((Number) tableModel.getValueAt(
                modelRow, 0
        )).intValue();

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this teacher?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            teacherService.deleteTeacher(id);

            JOptionPane.showMessageDialog(
                    this,
                    "Teacher deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTeachers();

        } catch (Exception ex) {
            showError("Could not delete teacher: " + ex.getMessage());
        }
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Teacher Management",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
