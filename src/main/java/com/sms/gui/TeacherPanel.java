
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
    private JLabel selectedLabel;

    public TeacherPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BlueNovaTheme.BACKGROUND);
        setBorder(new EmptyBorder(25, 28, 25, 28));

        createHeader();
        createTable();
        createActionButtons();

        loadTeachers();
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

        JLabel title = new JLabel("Teacher Management");
        title.setFont(BlueNovaTheme.FONT_TITLE);
        title.setForeground(BlueNovaTheme.TEXT);

        JLabel subtitle = new JLabel(
                "Manage teaching staff, contact information and specializations."
        );
        subtitle.setFont(BlueNovaTheme.FONT_REGULAR);
        subtitle.setForeground(BlueNovaTheme.MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 9, 5)
        );
        searchPanel.setOpaque(false);

        searchField = new JTextField(13);
        BlueNovaTheme.styleTextField(searchField);
        searchField.setToolTipText("Enter teacher ID");

        JButton searchButton = BlueNovaTheme.createButton("Search");
        JButton refreshButton = createSecondaryButton("Refresh");

        searchButton.addActionListener(e -> searchTeacher());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadTeachers();
        });

        searchField.addActionListener(e -> searchTeacher());

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    // ==========================================
    // TEACHER TABLE
    // ==========================================

    private void createTable() {

        String[] columns = {
                "TEACHER ID",
                "FULL NAME",
                "EMAIL ADDRESS",
                "PHONE",
                "SPECIALIZATION"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        teacherTable = new JTable(tableModel);

        BlueNovaTheme.styleTable(teacherTable);

        teacherTable.setAutoCreateRowSorter(true);
        teacherTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        teacherTable.getColumnModel().getColumn(0).setPreferredWidth(105);
        teacherTable.getColumnModel().getColumn(1).setPreferredWidth(180);
        teacherTable.getColumnModel().getColumn(2).setPreferredWidth(230);
        teacherTable.getColumnModel().getColumn(3).setPreferredWidth(130);
        teacherTable.getColumnModel().getColumn(4).setPreferredWidth(190);

        JScrollPane scrollPane = new JScrollPane(teacherTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(BlueNovaTheme.WHITE);

        JPanel card = BlueNovaTheme.createCard(new BorderLayout(0, 15));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);

        JPanel headingText = new JPanel();
        headingText.setOpaque(false);
        headingText.setLayout(new BoxLayout(headingText, BoxLayout.Y_AXIS));

        JLabel tableTitle = BlueNovaTheme.createSectionTitle(
                "Teaching Staff Directory"
        );

        JLabel tableSubtitle = BlueNovaTheme.createMutedLabel(
                "View and manage registered teaching staff"
        );

        headingText.add(tableTitle);
        headingText.add(Box.createVerticalStrut(5));
        headingText.add(tableSubtitle);

        countLabel = new JLabel("0 teachers");
        countLabel.setFont(BlueNovaTheme.FONT_MEDIUM);
        countLabel.setForeground(BlueNovaTheme.BLUE_DARK);

        heading.add(headingText, BorderLayout.WEST);
        heading.add(countLabel, BorderLayout.EAST);

        card.add(heading, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        add(card, BorderLayout.CENTER);

        teacherTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                boolean selected = teacherTable.getSelectedRow() != -1;

                selectedLabel.setText(
                        selected ? "1 teacher selected" : "No teacher selected"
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
                "No teacher selected"
        );

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        buttons.setOpaque(false);

        JButton addButton = BlueNovaTheme.createButton("+ Add Teacher");

        JButton updateButton = BlueNovaTheme.createButton(
                "Edit Teacher",
                new Color(20, 150, 125),
                new Color(12, 120, 105)
        );

        JButton deleteButton = BlueNovaTheme.createButton(
                "Delete",
                new Color(220, 65, 85),
                new Color(180, 45, 65)
        );

        addButton.addActionListener(e -> addTeacher());
        updateButton.addActionListener(e -> updateTeacher());
        deleteButton.addActionListener(e -> deleteTeacher());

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
    // LOAD TEACHERS
    // ==========================================

    private void loadTeachers() {

        tableModel.setRowCount(0);

        try {

            List<Teacher> teachers = teacherService.getAllTeachers();

            for (Teacher teacher : teachers) {
                addTeacherRow(teacher);
            }

            updateCount(teachers.size());

        } catch (Exception e) {

            showError("Could not load teachers: " + e.getMessage());
        }
    }

    private void addTeacherRow(Teacher teacher) {

        tableModel.addRow(new Object[]{
                teacher.getId(),
                teacher.getName(),
                teacher.getEmail(),
                teacher.getPhone(),
                teacher.getSubjectSpecialization()
        });
    }

    private void updateCount(int count) {

        countLabel.setText(
                count + (count == 1 ? " teacher" : " teachers")
        );
    }

    // ==========================================
    // ADD TEACHER
    // ==========================================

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
                "Email Address:",
                "Phone Number:",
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
                        "Please complete all fields correctly."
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

        } catch (NumberFormatException e) {

            showError("Teacher ID must be a valid number.");

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());

        } catch (Exception e) {

            showError("Could not add teacher: " + e.getMessage());
        }
    }

    // ==========================================
    // SEARCH TEACHER
    // ==========================================

    private void searchTeacher() {

        try {

            int id = Integer.parseInt(searchField.getText().trim());

            Teacher teacher = teacherService.getTeacherById(id);

            tableModel.setRowCount(0);

            if (teacher == null) {

                updateCount(0);
                showError("Teacher not found.");
                return;
            }

            addTeacherRow(teacher);
            updateCount(1);

        } catch (NumberFormatException e) {

            showError("Enter a valid numeric Teacher ID.");

        } catch (Exception e) {

            showError("Search failed: " + e.getMessage());
        }
    }

    // ==========================================
    // UPDATE TEACHER
    // ==========================================

    private void updateTeacher() {

        int row = teacherTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a teacher first.");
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
                    "Email Address:",
                    "Phone Number:",
                    "Subject Specialization:"
            };

            JPanel form = createFormPanel(labels, fields);

            int option = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Edit Teacher — ID " + id,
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

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());

        } catch (Exception e) {

            showError("Could not update teacher: " + e.getMessage());
        }
    }

    // ==========================================
    // DELETE TEACHER
    // ==========================================

    private void deleteTeacher() {

        int row = teacherTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a teacher first.");
            return;
        }

        int modelRow = teacherTable.convertRowIndexToModel(row);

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
                "Confirm Teacher Deletion",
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

        } catch (Exception e) {

            showError("Could not delete teacher: " + e.getMessage());
        }
    }

    // ==========================================
    // ERROR MESSAGE
    // ==========================================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Blue Nova | Teacher Management",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
