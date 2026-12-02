package com.sms.gui;

import com.sms.models.Student;
import com.sms.models.Subject;
import com.sms.services.StudentService;
import com.sms.services.MarksService;
import com.sms.services.ReportCardService;
import com.sms.utils.FileManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class ReportCardPanel extends JPanel {

    private final StudentService studentService = new StudentService();
    private final MarksService marksService = new MarksService();
    private final ReportCardService reportCardService = new ReportCardService();

    private final JTextField studentIdField = new JTextField(14);
    private final JTextArea reportArea = new JTextArea();

    private final JLabel statusLabel = new JLabel("No report generated yet");
    private final JLabel studentInfoLabel = new JLabel("Enter a student ID to begin");

    private String generatedReport = "";

    public ReportCardPanel() {

        setLayout(new BorderLayout(22, 22));
        setBackground(BlueNovaTheme.BACKGROUND);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createBottomActions(), BorderLayout.SOUTH);

        studentIdField.addActionListener(e -> generateReport());
    }

    // --------------------------------------------------
    // HEADER
    // --------------------------------------------------

    private JPanel createHeader() {

        JPanel header = BlueNovaTheme.createGradientPanel(
                BlueNovaTheme.NAVY,
                BlueNovaTheme.BLUE_DARK,
                new BorderLayout(10, 8)
        );

        header.setBorder(new EmptyBorder(22, 25, 22, 25));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Report Card Studio");
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Generate, preview and export professional student academic reports"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(220, 232, 255));

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(subtitle);

        JLabel icon = new JLabel("ACADEMIC");
        icon.setFont(new Font("Segoe UI", Font.BOLD, 12));
        icon.setForeground(Color.WHITE);
        icon.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(255, 255, 255, 100)
                ),
                new EmptyBorder(9, 13, 9, 13)
        ));

        header.add(textPanel, BorderLayout.CENTER);
        header.add(icon, BorderLayout.EAST);

        return header;
    }

    // --------------------------------------------------
    // MAIN CONTENT
    // --------------------------------------------------

    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(18, 18));
        main.setOpaque(false);

        main.add(createStudentLookupCard(), BorderLayout.NORTH);
        main.add(createPreviewCard(), BorderLayout.CENTER);

        return main;
    }

    // --------------------------------------------------
    // STUDENT LOOKUP CARD
    // --------------------------------------------------

    private JPanel createStudentLookupCard() {

        JPanel card = createWhiteCard();
        card.setLayout(new BorderLayout(15, 12));
        card.setBorder(new EmptyBorder(18, 22, 18, 22));

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(new BoxLayout(
                headingPanel, BoxLayout.Y_AXIS
        ));

        JLabel title = new JLabel("Student Information");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        title.setForeground(BlueNovaTheme.NAVY);

        JLabel subtitle = new JLabel(
                "Enter the student ID to retrieve academic performance"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(BlueNovaTheme.MUTED);

        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(4));
        headingPanel.add(subtitle);

        JPanel inputPanel = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 12, 4
        ));
        inputPanel.setOpaque(false);

        JLabel idLabel = new JLabel("STUDENT ID");
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        idLabel.setForeground(BlueNovaTheme.TEXT);

        studentIdField.setPreferredSize(new Dimension(190, 40));
        studentIdField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        BlueNovaTheme.styleTextField(studentIdField);

       JButton generateButton = BlueNovaTheme.createButton(
        "Generate Report",
        BlueNovaTheme.BLUE,
        BlueNovaTheme.BLUE_DARK
);

        generateButton.setPreferredSize(new Dimension(165, 40));
        generateButton.addActionListener(e -> generateReport());

        inputPanel.add(idLabel);
        inputPanel.add(studentIdField);
        inputPanel.add(generateButton);

        JPanel leftContent = new JPanel(new BorderLayout(0, 12));
        leftContent.setOpaque(false);
        leftContent.add(headingPanel, BorderLayout.NORTH);
        leftContent.add(inputPanel, BorderLayout.CENTER);

        card.add(leftContent, BorderLayout.CENTER);

        return card;
    }

    // --------------------------------------------------
    // REPORT PREVIEW CARD
    // --------------------------------------------------

    private JPanel createPreviewCard() {

        JPanel card = createWhiteCard();
        card.setLayout(new BorderLayout(0, 15));
        card.setBorder(new EmptyBorder(20, 22, 20, 22));

        JPanel previewHeader = new JPanel(new BorderLayout());
        previewHeader.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(
                titlePanel, BoxLayout.Y_AXIS
        ));

        JLabel title = new JLabel("Academic Report Preview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 17));
        title.setForeground(BlueNovaTheme.NAVY);

        JLabel subtitle = new JLabel(
                "Your generated student report will appear below"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(BlueNovaTheme.MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(subtitle);

        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        statusLabel.setForeground(BlueNovaTheme.MUTED);

        previewHeader.add(titlePanel, BorderLayout.WEST);
        previewHeader.add(statusLabel, BorderLayout.EAST);

        reportArea.setEditable(false);
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        reportArea.setForeground(BlueNovaTheme.TEXT);
        reportArea.setBackground(new Color(248, 250, 255));
        reportArea.setMargin(new Insets(24, 25, 24, 25));
        reportArea.setLineWrap(false);
        reportArea.setTabSize(4);

        reportArea.setText(
                "\n\n"
                + "                 STUDENT MANAGEMENT SYSTEM\n"
                + "                       ACADEMIC REPORT\n\n"
                + "       Welcome to the Report Card Studio.\n\n"
                + "       Enter a Student ID above and click Generate Report.\n\n"
                + "       The student's academic performance will be displayed here.\n"
        );

        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                BlueNovaTheme.BORDER
        ));
        scrollPane.getViewport().setBackground(
                new Color(248, 250, 255)
        );

        previewHeader.setBorder(new EmptyBorder(0, 0, 12, 0));

        card.add(previewHeader, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        return card;
    }

    // --------------------------------------------------
    // BOTTOM ACTIONS
    // --------------------------------------------------

    private JPanel createBottomActions() {

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        studentInfoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        studentInfoLabel.setForeground(BlueNovaTheme.MUTED);

        JPanel buttons = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 10, 0
        ));
        buttons.setOpaque(false);

        JButton clearButton = BlueNovaTheme.createButton(
        "Clear Preview",
        BlueNovaTheme.NAVY_LIGHT,
        BlueNovaTheme.NAVY
);

JButton saveButton = BlueNovaTheme.createButton(
        "Save Report",
        BlueNovaTheme.BLUE,
        BlueNovaTheme.BLUE_DARK
);

        clearButton.setPreferredSize(new Dimension(145, 40));
        saveButton.setPreferredSize(new Dimension(145, 40));

        clearButton.addActionListener(e -> clearPreview());
        saveButton.addActionListener(e -> saveReport());

        buttons.add(clearButton);
        buttons.add(saveButton);

        bottom.add(studentInfoLabel, BorderLayout.WEST);
        bottom.add(buttons, BorderLayout.EAST);

        return bottom;
    }

    // --------------------------------------------------
    // CARD HELPER
    // --------------------------------------------------

    private JPanel createWhiteCard() {

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        BlueNovaTheme.BORDER
                ),
                new EmptyBorder(2, 2, 2, 2)
        ));

        return card;
    }

    // --------------------------------------------------
    // GENERATE REPORT
    // --------------------------------------------------

    private void generateReport() {

        generatedReport = "";

        try {

            int studentId = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            if (studentId <= 0) {
                showError("Student ID must be positive.");
                return;
            }

            Student student =
                    studentService.getStudentById(studentId);

            if (student == null) {
                showError(
                        "Student not found. Please check the Student ID."
                );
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
                    reportCardService.generateReportCard(
                            student, subjects
                    );

            reportArea.setText(generatedReport);
            reportArea.setCaretPosition(0);

            statusLabel.setText("REPORT GENERATED");
            statusLabel.setForeground(BlueNovaTheme.SUCCESS);

            studentInfoLabel.setText(
                    "Report ready for Student ID: " + studentId
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Academic report generated successfully!",
                    "Report Generated",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {

            showError("Please enter a valid numeric Student ID.");

        } catch (Exception ex) {

            showError(
                    "Could not generate report: " + ex.getMessage()
            );
        }
    }

    // --------------------------------------------------
    // SAVE REPORT
    // --------------------------------------------------

    private void saveReport() {

        if (generatedReport.isEmpty()) {
            showError("Generate a report card before saving.");
            return;
        }

        String studentId = studentIdField.getText().trim();

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Student Report Card");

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
                    "Export Complete",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {

            showError(
                    "Could not save report: " + ex.getMessage()
            );
        }
    }

    // --------------------------------------------------
    // CLEAR PREVIEW
    // --------------------------------------------------

    private void clearPreview() {

        generatedReport = "";
        studentIdField.setText("");

        reportArea.setText(
                "\n\n"
                + "                 STUDENT MANAGEMENT SYSTEM\n"
                + "                       ACADEMIC REPORT\n\n"
                + "       Preview cleared successfully.\n\n"
                + "       Enter a Student ID and click Generate Report."
        );

        statusLabel.setText("No report generated yet");
        statusLabel.setForeground(BlueNovaTheme.MUTED);

        studentInfoLabel.setText("Enter a student ID to begin");
    }

    // --------------------------------------------------
    // ERROR MESSAGE
    // --------------------------------------------------

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Report Card Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}