
package com.sms.gui;

import com.sms.models.Subject;
import com.sms.services.MarksService;
import com.sms.services.StudentService;
import com.sms.services.GradeService;

import javax.swing.*;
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

    private final JLabel resultLabel = new JLabel("Enter a Student ID to view marks.");
    private final JLabel countLabel = new JLabel("0 subjects");

    private Integer currentStudentId = null;

    private final Color NAVY = new Color(25, 42, 86);
    private final Color BLUE = new Color(55, 110, 220);
    private final Color BACKGROUND = new Color(245, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);

    public MarksPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Heading
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel heading = new JLabel("Marks Management");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage student subject marks and academic performance"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JPanel headingText = new JPanel();
        headingText.setLayout(new BoxLayout(headingText, BoxLayout.Y_AXIS));
        headingText.setOpaque(false);
        headingText.add(heading);
        headingText.add(Box.createVerticalStrut(5));
        headingText.add(subtitle);

        header.add(headingText, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(
                new String[]{"Subject Name", "Marks Obtained", "Maximum Marks"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        marksTable = new JTable(tableModel);
        marksTable.setRowHeight(38);
        marksTable.setFont(new Font("Arial", Font.PLAIN, 14));
        marksTable.setSelectionBackground(new Color(220, 232, 255));
        marksTable.setSelectionForeground(TEXT);
        marksTable.setGridColor(new Color(235, 238, 243));
        marksTable.setShowVerticalLines(false);
        marksTable.setFillsViewportHeight(true);

        marksTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        marksTable.getTableHeader().setBackground(
                new Color(238, 242, 248)
        );
        marksTable.getTableHeader().setForeground(NAVY);
        marksTable.getTableHeader().setPreferredSize(new Dimension(0, 40));

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        marksTable.getColumnModel().getColumn(1)
                .setCellRenderer(centerRenderer);
        marksTable.getColumnModel().getColumn(2)
                .setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(marksTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));

        JLabel idLabel = new JLabel("Student ID");
        idLabel.setFont(new Font("Arial", Font.BOLD, 13));
        idLabel.setForeground(TEXT);

        studentIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        studentIdField.setPreferredSize(new Dimension(160, 36));

        JButton loadButton = createButton("Load Marks", BLUE);

        searchPanel.add(idLabel);
        searchPanel.add(studentIdField);
        searchPanel.add(loadButton);

        // Table card
        JPanel tableCard = new JPanel(new BorderLayout(0, 12));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 234, 240)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);

        JLabel tableTitle = new JLabel("Subject Marks");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tableTitle.setForeground(NAVY);

        countLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        countLabel.setForeground(Color.GRAY);

        tableHeader.add(tableTitle, BorderLayout.WEST);
        tableHeader.add(countLabel, BorderLayout.EAST);

        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        // Results panel
        JPanel resultCard = new JPanel(new BorderLayout());
        resultCard.setBackground(new Color(235, 242, 255));
        resultCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 225, 250)),
                BorderFactory.createEmptyBorder(15, 18, 15, 18)
        ));

        JLabel resultHeading = new JLabel("Academic Performance");
        resultHeading.setFont(new Font("Arial", Font.BOLD, 14));
        resultHeading.setForeground(NAVY);

        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setForeground(TEXT);

        JPanel resultContent = new JPanel();
        resultContent.setLayout(new BoxLayout(resultContent, BoxLayout.Y_AXIS));
        resultContent.setOpaque(false);
        resultContent.add(resultHeading);
        resultContent.add(Box.createVerticalStrut(8));
        resultContent.add(resultLabel);

        resultCard.add(resultContent, BorderLayout.CENTER);

        // Center layout
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setOpaque(false);

        JPanel topContent = new JPanel(new BorderLayout());
        topContent.setOpaque(false);
        topContent.add(searchPanel, BorderLayout.CENTER);

        centerPanel.add(topContent, BorderLayout.NORTH);

        JPanel mainContent = new JPanel(new BorderLayout(15, 15));
        mainContent.setOpaque(false);
        mainContent.add(tableCard, BorderLayout.CENTER);
        mainContent.add(resultCard, BorderLayout.SOUTH);

        centerPanel.add(mainContent, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Action buttons
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        buttons.setOpaque(false);

        JButton addButton = createButton("Add Marks", BLUE);
        JButton updateButton = createButton("Update Marks", NAVY);
        JButton deleteButton = createButton("Delete Marks", new Color(190, 55, 65));
        JButton refreshButton = createButton("Refresh", new Color(90, 100, 115));

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        // Events
        loadButton.addActionListener(e -> loadMarks());
        studentIdField.addActionListener(e -> loadMarks());

        addButton.addActionListener(e -> addMarks());
        updateButton.addActionListener(e -> updateMarks());
        deleteButton.addActionListener(e -> deleteMarks());

        refreshButton.addActionListener(e -> {
            if (currentStudentId != null) {
                studentIdField.setText(String.valueOf(currentStudentId));
            }
            loadMarks();
        });
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(125, 38));
        return button;
    }

    private boolean checkStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText().trim());

            if (id <= 0) {
                showError("Student ID must be positive.");
                return false;
            }

            if (studentService.getStudentById(id) == null) {
                showError("Student ID does not exist.");
                return false;
            }

            currentStudentId = id;
            return true;

        } catch (NumberFormatException ex) {
            showError("Please enter a valid Student ID.");
            return false;
        } catch (Exception ex) {
            showError("Could not verify student: " + ex.getMessage());
            return false;
        }
    }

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

            countLabel.setText(subjects.size() + " subjects");

            if (subjects.isEmpty()) {
                resultLabel.setText("No marks recorded for this student yet.");
                return;
            }

            double percentage =
                    gradeService.calculatePercentage(subjects);

            String grade = gradeService.calculateGrade(percentage);
            String result = gradeService.getResult(percentage);

            resultLabel.setText(String.format(
                    "Percentage: %.2f%%     Grade: %s     Result: %s",
                    percentage, grade, result
            ));

        } catch (Exception ex) {
            showError("Could not load marks: " + ex.getMessage());
        }
    }

    private void addMarks() {
        if (!checkStudent()) {
            return;
        }

        JTextField subjectField = new JTextField();
        JTextField marksField = new JTextField();

        Object[] fields = {
                "Subject Name:", subjectField,
                "Marks (0-100):", marksField
        };

        int choice = JOptionPane.showConfirmDialog(
                this, fields, "Add Marks",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String subjectName = subjectField.getText().trim();
            double marks = Double.parseDouble(marksField.getText().trim());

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
                    this, "Marks added successfully!"
            );

        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric marks.");
        } catch (Exception ex) {
            showError("Could not add marks: " + ex.getMessage());
        }
    }

    private void updateMarks() {
        int row = marksTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a subject from the table.");
            return;
        }

        if (!checkStudent()) {
            return;
        }

        String subjectName = tableModel.getValueAt(row, 0).toString();

        String input = JOptionPane.showInputDialog(
                this,
                "Enter new marks for " + subjectName + ":",
                tableModel.getValueAt(row, 1).toString()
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

            marksService.updateMarks(currentStudentId, subjectName, marks);
            loadMarks();

            JOptionPane.showMessageDialog(
                    this, "Marks updated successfully!"
            );

        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric marks.");
        } catch (Exception ex) {
            showError("Could not update marks: " + ex.getMessage());
        }
    }

    private void deleteMarks() {
        int row = marksTable.getSelectedRow();

        if (row == -1) {
            showError("Please select a subject from the table.");
            return;
        }

        if (!checkStudent()) {
            return;
        }

        String subjectName = tableModel.getValueAt(row, 0).toString();

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Delete marks for " + subjectName + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            marksService.deleteMarks(currentStudentId, subjectName);
            loadMarks();

            JOptionPane.showMessageDialog(
                    this, "Marks deleted successfully!"
            );

        } catch (Exception ex) {
            showError("Could not delete marks: " + ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this, message, "Error", JOptionPane.ERROR_MESSAGE
        );
    }
}
