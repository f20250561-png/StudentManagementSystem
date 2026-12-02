
package com.sms.gui;

import com.sms.models.Student;
import com.sms.services.AttendanceService;
import com.sms.services.StudentService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class AttendancePanel extends JPanel {

    private final Color BACKGROUND = new Color(244, 247, 252);
    private final Color BLUE = new Color(55, 115, 230);
    private final Color TEXT = new Color(35, 48, 68);
    private final Color MUTED = new Color(120, 132, 150);

    private JTextField studentIdField;
    private JTextField dateField;
    private JComboBox<String> statusBox;
    private JLabel percentageLabel;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;

    private final AttendanceService attendanceService =
            new AttendanceService();

    public AttendancePanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(25, 30, 25, 30));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(BACKGROUND);

        JLabel title = new JLabel("Attendance Management");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Record and monitor student attendance."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);

        header.add(title);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        return header;
    }

    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(BACKGROUND);

        JPanel top = new JPanel(new BorderLayout(15, 15));
        top.setBackground(BACKGROUND);

        top.add(createFormCard(), BorderLayout.CENTER);
        top.add(createPercentageCard(), BorderLayout.EAST);

        main.add(top, BorderLayout.NORTH);
        main.add(createHistoryCard(), BorderLayout.CENTER);

        return main;
    }

    private JPanel createFormCard() {

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(18, 20, 18, 20));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 7, 6, 7);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("Mark Attendance");
        heading.setFont(new Font("Arial", Font.BOLD, 17));
        heading.setForeground(TEXT);

        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 4;
        card.add(heading, c);

        c.gridwidth = 1;

        studentIdField = new JTextField(9);
        dateField = new JTextField(LocalDate.now().toString(), 10);
        statusBox = new JComboBox<>(
                new String[]{"PRESENT", "ABSENT"}
        );

        addFormField(card, c, "Student ID", studentIdField, 0);
        addFormField(card, c, "Date (YYYY-MM-DD)", dateField, 1);
        addFormField(card, c, "Status", statusBox, 2);

        JButton markButton = createButton("MARK ATTENDANCE", BLUE);
        markButton.addActionListener(e -> markAttendance());

        JButton refreshButton = createButton(
                "REFRESH HISTORY", new Color(20, 150, 125)
        );
        refreshButton.addActionListener(e -> loadHistory());

        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        card.add(markButton, c);

        c.gridx = 2;
        c.gridwidth = 2;
        card.add(refreshButton, c);

        return card;
    }

    private void addFormField(
            JPanel card,
            GridBagConstraints c,
            String label,
            JComponent field,
            int column) {

        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBackground(Color.WHITE);

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Arial", Font.BOLD, 11));
        fieldLabel.setForeground(MUTED);

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(120, 34));

        wrapper.add(fieldLabel);
        wrapper.add(Box.createVerticalStrut(7));
        wrapper.add(field);

        c.gridx = column;
        c.gridy = 2;
        c.gridwidth = 1;

        card.add(wrapper, c);
    }

    private JPanel createPercentageCard() {

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(190, 150));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 18, 20, 18));

        JLabel heading = new JLabel("ATTENDANCE");
        heading.setFont(new Font("Arial", Font.BOLD, 11));
        heading.setForeground(MUTED);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        percentageLabel = new JLabel("--%");
        percentageLabel.setFont(new Font("Arial", Font.BOLD, 30));
        percentageLabel.setForeground(BLUE);
        percentageLabel.setBorder(new EmptyBorder(15, 0, 8, 0));
        percentageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel("Selected student");
        description.setFont(new Font("Arial", Font.PLAIN, 11));
        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(heading);
        card.add(percentageLabel);
        card.add(description);

        return card;
    }

    private JPanel createHistoryCard() {

        JPanel card = new JPanel(new BorderLayout(10, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Attendance History");
        heading.setFont(new Font("Arial", Font.BOLD, 17));
        heading.setForeground(TEXT);

        tableModel = new DefaultTableModel(
                new String[]{"Date", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        attendanceTable = new JTable(tableModel);
        attendanceTable.setRowHeight(32);
        attendanceTable.setFont(new Font("Arial", Font.PLAIN, 13));
        attendanceTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 234, 240)
                )
        );

        card.add(heading, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);

        return card;
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private void markAttendance() {

        try {

            int studentId = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            LocalDate date = LocalDate.parse(
                    dateField.getText().trim()
            );

            String status = (String) statusBox.getSelectedItem();

            // Verify that the student exists
            Student student =
                    new StudentService().getStudentById(studentId);

            if (student == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Student ID does not exist.",
                        "Invalid Student",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            attendanceService.markAttendance(
                    studentId, date, status
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Attendance saved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadHistory();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid numeric Student ID.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (java.time.format.DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter the date in YYYY-MM-DD format.",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not save attendance: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void loadHistory() {

        try {

            int studentId = Integer.parseInt(
                    studentIdField.getText().trim()
            );

            List<String[]> records =
                    attendanceService.getAttendanceByStudent(studentId);

            tableModel.setRowCount(0);

            for (String[] record : records) {
                tableModel.addRow(record);
            }

            double percentage =
                    attendanceService.getAttendancePercentage(studentId);

            percentageLabel.setText(
                    String.format("%.1f%%", percentage)
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Student ID to view history.",
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load attendance: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
