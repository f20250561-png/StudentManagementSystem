
package com.sms.gui;

import com.sms.models.Student;
import com.sms.models.Subject;
import com.sms.services.StudentService;
import com.sms.services.MarksService;
import com.sms.services.ReportCardService;
import com.sms.utils.FileManager;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class ReportCardPanel extends JPanel {

    private final StudentService studentService = new StudentService();
    private final MarksService marksService = new MarksService();
    private final ReportCardService reportCardService = new ReportCardService();

    private final JTextField studentIdField = new JTextField(12);
    private final JTextArea reportArea = new JTextArea();

    private String generatedReport = "";

    private final Color NAVY = new Color(25, 42, 86);
    private final Color BLUE = new Color(55, 110, 220);
    private final Color BACKGROUND = new Color(245, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);

    public ReportCardPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Page heading
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel heading = new JLabel("Report Card Generation");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Generate, preview and save student academic reports"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        header.add(heading);
        header.add(Box.createVerticalStrut(5));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // Student search card
        JPanel searchCard = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        searchCard.setBackground(Color.WHITE);
        searchCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 234, 240)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JLabel idLabel = new JLabel("Student ID");
        idLabel.setFont(new Font("Arial", Font.BOLD, 13));
        idLabel.setForeground(TEXT);

        studentIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        studentIdField.setPreferredSize(new Dimension(170, 36));

        JButton generateButton = createButton("Generate Report", BLUE);
        searchCard.add(idLabel);
        searchCard.add(studentIdField);
        searchCard.add(generateButton);

        // Report preview
        JPanel previewCard = new JPanel(new BorderLayout(0, 12));
        previewCard.setBackground(Color.WHITE);
        previewCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 234, 240)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JPanel previewHeader = new JPanel(new BorderLayout());
        previewHeader.setOpaque(false);

        JLabel previewTitle = new JLabel("Report Preview");
        previewTitle.setFont(new Font("Arial", Font.BOLD, 17));
        previewTitle.setForeground(NAVY);

        JLabel previewStatus = new JLabel("Academic Report");
        previewStatus.setFont(new Font("Arial", Font.PLAIN, 12));
        previewStatus.setForeground(Color.GRAY);

        previewHeader.add(previewTitle, BorderLayout.WEST);
        previewHeader.add(previewStatus, BorderLayout.EAST);

        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        reportArea.setForeground(TEXT);
        reportArea.setBackground(new Color(250, 251, 253));
        reportArea.setMargin(new Insets(20, 20, 20, 20));
        reportArea.setLineWrap(false);
        reportArea.setText(
                "                 STUDENT REPORT CARD\n\n"
                + "       Enter a Student ID and click Generate Report.\n\n"
                + "       Your student's academic report will appear here."
        );

        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(235, 238, 243)
        ));

        previewCard.add(previewHeader, BorderLayout.NORTH);
        previewCard.add(scrollPane, BorderLayout.CENTER);

        // Center layout
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setOpaque(false);
        centerPanel.add(searchCard, BorderLayout.NORTH);
        centerPanel.add(previewCard, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom action buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        bottomPanel.setOpaque(false);

        JButton clearButton = createButton(
                "Clear Preview", new Color(90, 100, 115)
        );

        JButton saveButton = createButton(
                "Save Report", NAVY
        );

        bottomPanel.add(clearButton);
        bottomPanel.add(saveButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Events
        generateButton.addActionListener(e -> generateReport());

        studentIdField.addActionListener(e -> generateReport());

        saveButton.addActionListener(e -> saveReport());

        clearButton.addActionListener(e -> {
            generatedReport = "";
            reportArea.setText(
                    "                 STUDENT REPORT CARD\n\n"
                    + "       Enter a Student ID and click Generate Report."
            );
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
        button.setPreferredSize(new Dimension(145, 38));
        return button;
    }

    private void generateReport() {
        try {
            int studentId = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            if (studentId <= 0) {
                showError("Student ID must be positive.");
                return;
            }

            Student student = studentService.getStudentById(studentId);

            if (student == null) {
                showError("Student not found. Please check the Student ID.");
                return;
            }

            List<Subject> subjects =
                    marksService.getMarksByStudent(studentId);

            if (subjects.isEmpty()) {
                showError(
                        "No marks found for this student. Add marks first."
                );
                return;
            }

            generatedReport =
                    reportCardService.generateReportCard(student, subjects);

            reportArea.setText(generatedReport);
            reportArea.setCaretPosition(0);

            JOptionPane.showMessageDialog(
                    this,
                    "Report card generated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Student ID.");
        } catch (Exception ex) {
            showError("Could not generate report: " + ex.getMessage());
        }
    }

    private void saveReport() {
        if (generatedReport.isEmpty()) {
            showError("Generate a report card before saving.");
            return;
        }

        String studentId = studentIdField.getText().trim();

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Report Card");
        fileChooser.setSelectedFile(
                new File("Student_" + studentId + "_Report.txt")
        );

        int choice = fileChooser.showSaveDialog(this);

        if (choice != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            File selectedFile = fileChooser.getSelectedFile();

            String fileName = selectedFile.getAbsolutePath();

            if (!fileName.toLowerCase().endsWith(".txt")) {
                fileName += ".txt";
            }

            FileManager.saveReport(generatedReport, fileName);

            JOptionPane.showMessageDialog(
                    this,
                    "Report saved successfully!\n" + fileName,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {
            showError("Could not save report: " + ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this, message, "Error", JOptionPane.ERROR_MESSAGE
        );
    }
}
