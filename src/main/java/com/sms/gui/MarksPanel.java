
package com.sms.gui;

import com.sms.models.Subject;
import com.sms.services.MarksService;
import com.sms.services.StudentService;
import com.sms.services.GradeService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class MarksPanel extends JPanel {

    private final MarksService marksService = new MarksService();
    private final StudentService studentService = new StudentService();
    private final GradeService gradeService = new GradeService();

    private final JTextField studentIdField = new JTextField(12);

    private final DefaultTableModel tableModel;
    private final JTable marksTable;

    private final JLabel resultLabel =
            new JLabel("Enter a Student ID to view academic performance.");

    private final JLabel countLabel = new JLabel("0 subjects");
    private final JLabel studentStatusLabel =
            new JLabel("No student selected");

    private Integer currentStudentId = null;

    public MarksPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BlueNovaTheme.BACKGROUND);
        setBorder(new EmptyBorder(25, 28, 25, 28));

        // ======================================
        // HEADER
        // ======================================

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel headingText = new JPanel();
        headingText.setOpaque(false);
        headingText.setLayout(
                new BoxLayout(headingText, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel("Marks Management");
        heading.setFont(BlueNovaTheme.FONT_TITLE);
        heading.setForeground(BlueNovaTheme.TEXT);

        JLabel subtitle = new JLabel(
                "Manage subject marks and monitor academic performance."
        );
        subtitle.setFont(BlueNovaTheme.FONT_REGULAR);
        subtitle.setForeground(BlueNovaTheme.MUTED);

        headingText.add(heading);
        headingText.add(Box.createVerticalStrut(7));
        headingText.add(subtitle);

        header.add(headingText, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // ======================================
        // TABLE MODEL
        // ======================================

        tableModel = new DefaultTableModel(
                new String[]{
                        "SUBJECT NAME",
                        "MARKS OBTAINED",
                        "MAXIMUM MARKS"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        marksTable = new JTable(tableModel);

        BlueNovaTheme.styleTable(marksTable);

        marksTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        marksTable.setAutoCreateRowSorter(true);

        marksTable.getColumnModel().getColumn(0)
                .setPreferredWidth(300);

        marksTable.getColumnModel().getColumn(1)
                .setPreferredWidth(150);

        marksTable.getColumnModel().getColumn(2)
                .setPreferredWidth(150);

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        marksTable.getColumnModel().getColumn(1)
                .setCellRenderer(centerRenderer);

        marksTable.getColumnModel().getColumn(2)
                .setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(marksTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(BlueNovaTheme.WHITE);

        // ======================================
        // STUDENT LOOKUP CARD
        // ======================================

        JPanel lookupCard = BlueNovaTheme.createCard(
                new BorderLayout(15, 10)
        );

        JPanel lookupText = new JPanel();
        lookupText.setOpaque(false);
        lookupText.setLayout(
                new BoxLayout(lookupText, BoxLayout.Y_AXIS)
        );

        JLabel lookupTitle = BlueNovaTheme.createSectionTitle(
                "Find Student"
        );

        JLabel lookupSubtitle = BlueNovaTheme.createMutedLabel(
                "Enter a student ID to load their subject marks."
        );

        lookupText.add(lookupTitle);
        lookupText.add(Box.createVerticalStrut(5));
        lookupText.add(lookupSubtitle);

        JPanel lookupControls = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );
        lookupControls.setOpaque(false);

        JLabel idLabel = new JLabel("Student ID");
        idLabel.setFont(BlueNovaTheme.FONT_MEDIUM);
        idLabel.setForeground(BlueNovaTheme.TEXT);

        BlueNovaTheme.styleTextField(studentIdField);
        studentIdField.setToolTipText("Enter a valid student ID");

        JButton loadButton = BlueNovaTheme.createButton("Load Marks");

        loadButton.addActionListener(e -> loadMarks());
        studentIdField.addActionListener(e -> loadMarks());

        lookupControls.add(idLabel);
        lookupControls.add(studentIdField);
        lookupControls.add(loadButton);

        lookupCard.add(lookupText, BorderLayout.NORTH);
        lookupCard.add(lookupControls, BorderLayout.CENTER);

        // ======================================
        // MARKS TABLE CARD
        // ======================================

        JPanel tableCard = BlueNovaTheme.createCard(
                new BorderLayout(0, 16)
        );

        JPanel tableHeading = new JPanel(new BorderLayout());
        tableHeading.setOpaque(false);

        JPanel tableTitlePanel = new JPanel();
        tableTitlePanel.setOpaque(false);
        tableTitlePanel.setLayout(
                new BoxLayout(tableTitlePanel, BoxLayout.Y_AXIS)
        );

        JLabel tableTitle = BlueNovaTheme.createSectionTitle(
                "Subject Marks"
        );

        JLabel tableSubtitle = BlueNovaTheme.createMutedLabel(
                "Recorded academic results for the selected student"
        );

        tableTitlePanel.add(tableTitle);
        tableTitlePanel.add(Box.createVerticalStrut(5));
        tableTitlePanel.add(tableSubtitle);

        countLabel.setFont(BlueNovaTheme.FONT_MEDIUM);
        countLabel.setForeground(BlueNovaTheme.BLUE_DARK);

        tableHeading.add(tableTitlePanel, BorderLayout.WEST);
        tableHeading.add(countLabel, BorderLayout.EAST);

        tableCard.add(tableHeading, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        // ======================================
        // ACADEMIC PERFORMANCE CARD
        // ======================================

        JPanel resultCard = BlueNovaTheme.createGradientPanel(
        BlueNovaTheme.NAVY,
        BlueNovaTheme.BLUE_DARK,
        new BorderLayout(10, 8)
);

        resultCard.setLayout(new BorderLayout(10, 8));
        resultCard.setBorder(new EmptyBorder(20, 23, 20, 23));

        JLabel resultHeading = new JLabel(
                "ACADEMIC PERFORMANCE"
        );

        resultHeading.setFont(BlueNovaTheme.FONT_SMALL);
        resultHeading.setForeground(
                new Color(205, 222, 255)
        );

        resultLabel.setFont(BlueNovaTheme.FONT_HEADING);
        resultLabel.setForeground(Color.WHITE);

        JPanel resultContent = new JPanel();
        resultContent.setOpaque(false);
        resultContent.setLayout(
                new BoxLayout(resultContent, BoxLayout.Y_AXIS)
        );

        resultContent.add(resultHeading);
        resultContent.add(Box.createVerticalStrut(10));
        resultContent.add(resultLabel);

        resultCard.add(resultContent, BorderLayout.CENTER);

        // ======================================
        // CENTER LAYOUT
        // ======================================

        JPanel centerPanel = new JPanel(new BorderLayout(0, 16));
        centerPanel.setOpaque(false);

        centerPanel.add(lookupCard, BorderLayout.NORTH);

        JPanel mainContent = new JPanel(new BorderLayout(0, 16));
        mainContent.setOpaque(false);

        mainContent.add(tableCard, BorderLayout.CENTER);
        mainContent.add(resultCard, BorderLayout.SOUTH);

        centerPanel.add(mainContent, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ======================================
        // ACTION BAR
        // ======================================

        JPanel actionBar = new JPanel(new BorderLayout());
        actionBar.setOpaque(false);

        studentStatusLabel.setFont(BlueNovaTheme.FONT_REGULAR);
        studentStatusLabel.setForeground(BlueNovaTheme.MUTED);

        JPanel actionButtons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        actionButtons.setOpaque(false);

        JButton addButton = BlueNovaTheme.createButton(
                "+ Add Marks"
        );

        JButton updateButton = BlueNovaTheme.createButton(
                "Edit Marks",
                new Color(20, 150, 125),
                new Color(12, 120, 105)
        );

        JButton deleteButton = BlueNovaTheme.createButton(
                "Delete",
                new Color(220, 65, 85),
                new Color(180, 45, 65)
        );

        JButton refreshButton = createSecondaryButton("Refresh");

        addButton.addActionListener(e -> addMarks());
        updateButton.addActionListener(e -> updateMarks());
        deleteButton.addActionListener(e -> deleteMarks());

        refreshButton.addActionListener(e -> {
            if (currentStudentId != null) {
                studentIdField.setText(
                        String.valueOf(currentStudentId)
                );
                loadMarks();
            } else {
                showError("Load a student before refreshing marks.");
            }
        });

        actionButtons.add(addButton);
        actionButtons.add(updateButton);
        actionButtons.add(deleteButton);
        actionButtons.add(refreshButton);

        actionBar.add(studentStatusLabel, BorderLayout.WEST);
        actionBar.add(actionButtons, BorderLayout.EAST);

        add(actionBar, BorderLayout.SOUTH);

        // ======================================
        // TABLE SELECTION
        // ======================================

        marksTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                // Selection is handled by the edit/delete actions.
            }
        });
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
    // STUDENT VALIDATION
    // ==========================================

    private boolean checkStudent() {

        try {

            int id = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            if (id <= 0) {
                showError("Student ID must be positive.");
                return false;
            }

            if (studentService.getStudentById(id) == null) {
                showError("Student ID does not exist.");
                return false;
            }

            currentStudentId = id;

            studentStatusLabel.setText(
                    "Viewing marks for Student ID: " + id
            );

            return true;

        } catch (NumberFormatException e) {

            showError("Please enter a valid Student ID.");
            return false;

        } catch (Exception e) {

            showError("Could not verify student: " + e.getMessage());
            return false;
        }
    }

    // ==========================================
    // LOAD MARKS
    // ==========================================

    private void loadMarks() {

        if (!checkStudent()) {
            return;
        }

        tableModel.setRowCount(0);

        try {

            List<Subject> subjects =
                    marksService.getMarksByStudent(currentStudentId);

            for (Subject subject : subjects) {

                tableModel.addRow(new Object[]{
                        subject.getSubjectName(),
                        subject.getMarks(),
                        100
                });
            }

            countLabel.setText(
                    subjects.size() +
                            (subjects.size() == 1 ? " subject" : " subjects")
            );

            if (subjects.isEmpty()) {

                resultLabel.setText(
                        "No marks recorded for this student yet."
                );

                return;
            }

            // Existing grading logic is preserved.
            double percentage =
                    gradeService.calculatePercentage(subjects);

            String grade =
                    gradeService.calculateGrade(percentage);

            String result =
                    gradeService.getResult(percentage);

            resultLabel.setText(String.format(
                    "Percentage: %.2f%%     |     Grade: %s     |     Result: %s",
                    percentage, grade, result
            ));

        } catch (Exception e) {

            showError("Could not load marks: " + e.getMessage());
        }
    }

    // ==========================================
    // ADD MARKS
    // ==========================================

    private void addMarks() {

        if (!checkStudent()) {
            return;
        }

        JTextField subjectField = new JTextField();
        JTextField marksField = new JTextField();

        BlueNovaTheme.styleTextField(subjectField);
        BlueNovaTheme.styleTextField(marksField);

        JPanel form = new JPanel(new GridLayout(2, 2, 12, 15));
        form.setBackground(BlueNovaTheme.WHITE);
        form.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel subjectLabel = new JLabel("Subject Name:");
        JLabel marksLabel = new JLabel("Marks (0–100):");

        subjectLabel.setFont(BlueNovaTheme.FONT_MEDIUM);
        marksLabel.setFont(BlueNovaTheme.FONT_MEDIUM);

        form.add(subjectLabel);
        form.add(subjectField);
        form.add(marksLabel);
        form.add(marksField);

        int choice = JOptionPane.showConfirmDialog(
                this,
                form,
                "Add Subject Marks",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String subjectName = subjectField.getText().trim();

            double marks = Double.parseDouble(
                    marksField.getText().trim()
            );

            if (subjectName.isEmpty()) {
                showError("Subject name cannot be empty.");
                return;
            }

            if (marks < 0 || marks > 100) {
                showError("Marks must be between 0 and 100.");
                return;
            }

            Subject subject = new Subject(subjectName, marks);

            marksService.addMarks(currentStudentId, subject);

            loadMarks();

            JOptionPane.showMessageDialog(
                    this,
                    "Marks added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException e) {

            showError("Please enter valid numeric marks.");

        } catch (Exception e) {

            showError("Could not add marks: " + e.getMessage());
        }
    }

    // ==========================================
    // UPDATE MARKS
    // ==========================================

    private void updateMarks() {

        int selectedRow = marksTable.getSelectedRow();

        if (selectedRow == -1) {
            showError("Please select a subject from the table.");
            return;
        }

        if (!checkStudent()) {
            return;
        }

        int modelRow = marksTable.convertRowIndexToModel(
                selectedRow
        );

        String subjectName = tableModel.getValueAt(
                modelRow, 0
        ).toString();

        String input = JOptionPane.showInputDialog(
                this,
                "Enter new marks for " + subjectName + ":",
                tableModel.getValueAt(modelRow, 1).toString()
        );

        if (input == null) {
            return;
        }

        try {

            double marks = Double.parseDouble(input.trim());

            if (marks < 0 || marks > 100) {
                showError("Marks must be between 0 and 100.");
                return;
            }

            marksService.updateMarks(
                    currentStudentId,
                    subjectName,
                    marks
            );

            loadMarks();

            JOptionPane.showMessageDialog(
                    this,
                    "Marks updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException e) {

            showError("Please enter valid numeric marks.");

        } catch (Exception e) {

            showError("Could not update marks: " + e.getMessage());
        }
    }

    // ==========================================
    // DELETE MARKS
    // ==========================================

    private void deleteMarks() {

        int selectedRow = marksTable.getSelectedRow();

        if (selectedRow == -1) {
            showError("Please select a subject from the table.");
            return;
        }

        if (!checkStudent()) {
            return;
        }

        int modelRow = marksTable.convertRowIndexToModel(
                selectedRow
        );

        String subjectName = tableModel.getValueAt(
                modelRow, 0
        ).toString();

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Delete marks for " + subjectName + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            marksService.deleteMarks(
                    currentStudentId,
                    subjectName
            );

            loadMarks();

            JOptionPane.showMessageDialog(
                    this,
                    "Marks deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            showError("Could not delete marks: " + e.getMessage());
        }
    }

    // ==========================================
    // ERROR MESSAGE
    // ==========================================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Blue Nova | Marks Management",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
