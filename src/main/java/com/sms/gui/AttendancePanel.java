
package com.sms.gui;

import com.sms.models.Student;
import com.sms.services.AttendanceService;
import com.sms.services.StudentService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AttendancePanel extends JPanel {

    private JTextField studentIdField;
    private JTextField dateField;
    private JComboBox<String> statusBox;

    private JLabel percentageLabel;
    private JLabel attendanceDescription;
    private JLabel historyCountLabel;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;

    private final AttendanceService attendanceService =
            new AttendanceService();

    private final StudentService studentService =
            new StudentService();

    public AttendancePanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BlueNovaTheme.BACKGROUND);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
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
        textPanel.setLayout(new BoxLayout(
                textPanel, BoxLayout.Y_AXIS
        ));

        JLabel title = new JLabel("Attendance Command Center");
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Track attendance, manage daily records and monitor student participation"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(220, 232, 255));

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(subtitle);

        JLabel badge = new JLabel("LIVE RECORDS");
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(Color.WHITE);
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(255, 255, 255, 100)
                ),
                new EmptyBorder(9, 13, 9, 13)
        ));

        header.add(textPanel, BorderLayout.CENTER);
        header.add(badge, BorderLayout.EAST);

        return header;
    }

    // --------------------------------------------------
    // MAIN CONTENT
    // --------------------------------------------------

    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(18, 18));
        main.setOpaque(false);

        JPanel top = new JPanel(new BorderLayout(18, 0));
        top.setOpaque(false);

        top.add(createFormCard(), BorderLayout.CENTER);
        top.add(createPercentageCard(), BorderLayout.EAST);

        main.add(top, BorderLayout.NORTH);
        main.add(createHistoryCard(), BorderLayout.CENTER);

        return main;
    }

    // --------------------------------------------------
    // ATTENDANCE FORM
    // --------------------------------------------------

    private JPanel createFormCard() {

        JPanel card = createWhiteCard();
        card.setLayout(new BorderLayout(0, 18));
        card.setBorder(new EmptyBorder(20, 22, 20, 22));

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(new BoxLayout(
                headingPanel, BoxLayout.Y_AXIS
        ));

        JLabel heading = new JLabel("Mark Student Attendance");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 17));
        heading.setForeground(BlueNovaTheme.NAVY);

        JLabel subtitle = new JLabel(
                "Record a student's attendance for a selected date"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(BlueNovaTheme.MUTED);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(5));
        headingPanel.add(subtitle);

        JPanel fields = new JPanel(new GridLayout(1, 3, 14, 0));
        fields.setOpaque(false);

        studentIdField = new JTextField();
        dateField = new JTextField(LocalDate.now().toString());

        statusBox = new JComboBox<>(
                new String[]{"PRESENT", "ABSENT"}
        );

        BlueNovaTheme.styleTextField(studentIdField);
        BlueNovaTheme.styleTextField(dateField);
        BlueNovaTheme.styleComboBox(statusBox);

        fields.add(createFieldWrapper(
                "STUDENT ID",
                studentIdField
        ));

        fields.add(createFieldWrapper(
                "ATTENDANCE DATE",
                dateField
        ));

        fields.add(createFieldWrapper(
                "ATTENDANCE STATUS",
                statusBox
        ));

        JPanel actions = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 10, 0
        ));
        actions.setOpaque(false);

        JButton markButton = BlueNovaTheme.createButton(
                "Mark Attendance",
                BlueNovaTheme.BLUE,
                BlueNovaTheme.BLUE_DARK
        );

        JButton refreshButton = BlueNovaTheme.createButton(
                "Refresh History",
                BlueNovaTheme.NAVY_LIGHT,
                BlueNovaTheme.NAVY
        );

        markButton.setPreferredSize(new Dimension(175, 40));
        refreshButton.setPreferredSize(new Dimension(170, 40));

        markButton.addActionListener(e -> markAttendance());
        refreshButton.addActionListener(e -> loadHistory());

        actions.add(markButton);
        actions.add(refreshButton);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setOpaque(false);
        content.add(fields, BorderLayout.CENTER);
        content.add(actions, BorderLayout.SOUTH);

        card.add(headingPanel, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);

        return card;
    }

    // --------------------------------------------------
    // FORM FIELD WRAPPER
    // --------------------------------------------------

    private JPanel createFieldWrapper(
            String label,
            JComponent field
    ) {

        JPanel wrapper = new JPanel();
        wrapper.setOpaque(false);
        wrapper.setLayout(new BoxLayout(
                wrapper, BoxLayout.Y_AXIS
        ));

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        fieldLabel.setForeground(BlueNovaTheme.MUTED);

        field.setPreferredSize(new Dimension(130, 39));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 39));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        wrapper.add(fieldLabel);
        wrapper.add(Box.createVerticalStrut(8));
        wrapper.add(field);

        return wrapper;
    }

    // --------------------------------------------------
    // ATTENDANCE PERCENTAGE CARD
    // --------------------------------------------------

    private JPanel createPercentageCard() {

        JPanel card = BlueNovaTheme.createGradientPanel(
                BlueNovaTheme.NAVY,
                BlueNovaTheme.BLUE_DARK,
                new BorderLayout()
        );

        card.setPreferredSize(new Dimension(205, 190));
        card.setMinimumSize(new Dimension(190, 170));
        card.setBorder(new EmptyBorder(22, 20, 22, 20));

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(
                content, BoxLayout.Y_AXIS
        ));

        JLabel heading = new JLabel("ATTENDANCE RATE");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 11));
        heading.setForeground(new Color(215, 230, 255));

        percentageLabel = new JLabel("--%");
        percentageLabel.setFont(new Font("Segoe UI", Font.BOLD, 34));
        percentageLabel.setForeground(Color.WHITE);
        percentageLabel.setBorder(new EmptyBorder(17, 0, 9, 0));

        attendanceDescription = new JLabel(
                "Selected student"
        );
        attendanceDescription.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        attendanceDescription.setForeground(
                new Color(215, 230, 255)
        );

        JLabel divider = new JLabel(
                "━━━━━━━━━━━━━━━━━━━━"
        );
        divider.setForeground(
                new Color(255, 255, 255, 100)
        );

        content.add(heading);
        content.add(percentageLabel);
        content.add(divider);
        content.add(Box.createVerticalStrut(10));
        content.add(attendanceDescription);

        card.add(content, BorderLayout.CENTER);

        return card;
    }

    // --------------------------------------------------
    // HISTORY TABLE
    // --------------------------------------------------

    private JPanel createHistoryCard() {

        JPanel card = createWhiteCard();
        card.setLayout(new BorderLayout(0, 15));
        card.setBorder(new EmptyBorder(20, 22, 20, 22));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(
                titlePanel, BoxLayout.Y_AXIS
        ));

        JLabel title = new JLabel("Attendance History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 17));
        title.setForeground(BlueNovaTheme.NAVY);

        JLabel subtitle = new JLabel(
                "Daily attendance records for the selected student"
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(BlueNovaTheme.MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        historyCountLabel = new JLabel("0 RECORDS");
        historyCountLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );
        historyCountLabel.setForeground(BlueNovaTheme.BLUE);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(historyCountLabel, BorderLayout.EAST);

        tableModel = new DefaultTableModel(
                new String[]{"ATTENDANCE DATE", "STATUS"}, 0
        ) {
            @Override
            public boolean isCellEditable(
                    int row, int column
            ) {
                return false;
            }
        };

        attendanceTable = new JTable(tableModel);

        BlueNovaTheme.styleTable(attendanceTable);

        attendanceTable.setRowHeight(38);
        attendanceTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        attendanceTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                BlueNovaTheme.BORDER
        ));

        card.add(header, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        return card;
    }

    // --------------------------------------------------
    // WHITE CARD HELPER
    // --------------------------------------------------

    private JPanel createWhiteCard() {

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(
                BlueNovaTheme.BORDER
        ));

        return card;
    }

    // --------------------------------------------------
    // MARK ATTENDANCE
    // --------------------------------------------------

    private void markAttendance() {

        try {

            int studentId = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            if (studentId <= 0) {
                showMessage(
                        "Student ID must be positive.",
                        "Invalid Student",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            LocalDate date = LocalDate.parse(
                    dateField.getText().trim()
            );

            String status = (String) statusBox.getSelectedItem();

            Student student =
                    studentService.getStudentById(studentId);

            if (student == null) {

                showMessage(
                        "Student ID does not exist.",
                        "Invalid Student",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            attendanceService.markAttendance(
                    studentId, date, status
            );

            showMessage(
                    "Attendance saved successfully!",
                    "Attendance Updated",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadHistory();

        } catch (NumberFormatException ex) {

            showMessage(
                    "Enter a valid numeric Student ID.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (DateTimeParseException ex) {

            showMessage(
                    "Enter the date in YYYY-MM-DD format.",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            showMessage(
                    "Could not save attendance: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // --------------------------------------------------
    // LOAD ATTENDANCE HISTORY
    // --------------------------------------------------

    private void loadHistory() {

        try {

            int studentId = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            if (studentId <= 0) {
                showMessage(
                        "Student ID must be positive.",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Student student =
                    studentService.getStudentById(studentId);

            if (student == null) {
                showMessage(
                        "Student ID does not exist.",
                        "Invalid Student",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            List<String[]> records =
                    attendanceService.getAttendanceByStudent(
                            studentId
                    );

            tableModel.setRowCount(0);

            for (String[] record : records) {
                tableModel.addRow(record);
            }

            double percentage =
                    attendanceService.getAttendancePercentage(
                            studentId
                    );

            percentageLabel.setText(
                    String.format("%.1f%%", percentage)
            );

            attendanceDescription.setText(
                    "Student ID: " + studentId
            );

            historyCountLabel.setText(
                    records.size() + " RECORDS"
            );

        } catch (NumberFormatException ex) {

            showMessage(
                    "Enter a valid Student ID to view history.",
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception ex) {

            showMessage(
                    "Could not load attendance: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // --------------------------------------------------
    // MESSAGE HELPER
    // --------------------------------------------------

    private void showMessage(
            String message,
            String title,
            int messageType
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                title,
                messageType
        );
    }
}
