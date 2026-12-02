
package com.sms.gui;

import com.sms.models.Student;
import com.sms.services.StudentService;
import com.sms.services.TeacherService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardFrame extends JFrame {

    private final Color SIDEBAR = new Color(23, 38, 60);
    private final Color BACKGROUND = new Color(244, 247, 252);
    private final Color BLUE = new Color(55, 115, 230);
    private final Color TEXT = new Color(35, 48, 68);
    private final Color MUTED = new Color(120, 132, 150);

    private JPanel contentPanel;
    private JButton activeButton;

    public DashboardFrame() {

        setTitle("Student Management System");
        setSize(1200, 760);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        createSidebar();

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(new EmptyBorder(30, 35, 30, 35));

        add(contentPanel, BorderLayout.CENTER);

        showDashboard();
    }

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 18, 25, 18));

        JLabel logo = new JLabel("SMS");
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(Color.WHITE);
        logo.setBorder(new EmptyBorder(0, 12, 0, 0));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("STUDENT MANAGEMENT");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 9));
        subtitle.setForeground(new Color(160, 175, 195));
        subtitle.setBorder(new EmptyBorder(5, 13, 35, 0));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(subtitle);

        addMenuButton(sidebar, "Dashboard", true,
                this::showDashboard);

        addMenuButton(sidebar, "Students", false,
                () -> showSection(new StudentPanel()));

        addMenuButton(sidebar, "Teachers", false,
                () -> showSection(new TeacherPanel()));

        addMenuButton(sidebar, "Marks", false,
                () -> showSection(new MarksPanel()));

        addMenuButton(sidebar, "Report Cards", false,
                () -> showSection(new ReportCardPanel()));
        addMenuButton(sidebar, "Attendance", false,
        () -> showSection(new AttendancePanel()));
        sidebar.add(Box.createVerticalGlue());

        JButton logout = new JButton("Logout");
        styleButton(logout, false);
        logout.setForeground(new Color(255, 170, 170));
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        logout.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logout);

        add(sidebar, BorderLayout.WEST);
    }

    private void addMenuButton(
            JPanel sidebar,
            String name,
            boolean selected,
            Runnable action) {

        JButton button = new JButton(name);

        styleButton(button, selected);

        button.addActionListener(e -> {
            if (activeButton != null) {
                styleButton(activeButton, false);
            }

            activeButton = button;
            styleButton(button, true);

            action.run();
        });

        if (selected) {
            activeButton = button;
        }

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    private void styleButton(JButton button, boolean selected) {

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);

        button.setBackground(
                selected ? BLUE : SIDEBAR
        );

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(200, 46));
        button.setPreferredSize(new Dimension(200, 46));
        button.setBorder(new EmptyBorder(10, 16, 10, 10));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    private void showDashboard() {

        contentPanel.removeAll();

        JPanel page = new JPanel(new BorderLayout(20, 22));
        page.setBackground(BACKGROUND);

        // Load database information
        List<Student> students = new ArrayList<>();
        int teacherCount = 0;

        try {
            students = new StudentService().getAllStudents();
            teacherCount = new TeacherService().getAllTeachers().size();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not load dashboard information: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        // Heading
        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(BACKGROUND);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(TEXT);

        JLabel description = new JLabel(
                "Welcome back! Here's an overview of your institution."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(MUTED);
        description.setBorder(new EmptyBorder(8, 0, 0, 0));

        heading.add(title);
        heading.add(description);

        // Statistics cards
        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 18));
        cards.setBackground(BACKGROUND);

        cards.add(createCard(
                "TOTAL STUDENTS",
                String.valueOf(students.size()),
                "Registered student records",
                BLUE
        ));

        cards.add(createCard(
                "TOTAL TEACHERS",
                String.valueOf(teacherCount),
                "Registered teaching staff",
                new Color(20, 160, 130)
        ));

        cards.add(createCard(
                "ACADEMIC REPORTS",
                "Reports",
                "Generate student report cards",
                new Color(145, 95, 215)
        ));

        // Charts
        JPanel chartsPanel = new JPanel(new GridLayout(1, 2, 18, 18));
        chartsPanel.setBackground(BACKGROUND);

        chartsPanel.add(createChartCard(
                "Grade Distribution",
                new GradePieChart(students)
        ));

        chartsPanel.add(createChartCard(
                "Student Performance",
                new PerformanceBarChart(students)
        ));

        JPanel center = new JPanel(new BorderLayout(18, 22));
        center.setBackground(BACKGROUND);

        center.add(cards, BorderLayout.NORTH);
        center.add(chartsPanel, BorderLayout.CENTER);

        JPanel welcomeCard = new JPanel(new BorderLayout());
        welcomeCard.setBackground(Color.WHITE);
        welcomeCard.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel welcomeText = new JLabel(
                "Manage students, teachers, marks and academic reports "
                        + "from one place."
        );
        welcomeText.setFont(new Font("Arial", Font.PLAIN, 13));
        welcomeText.setForeground(MUTED);

        welcomeCard.add(welcomeText, BorderLayout.CENTER);

        center.add(welcomeCard, BorderLayout.SOUTH);

        page.add(heading, BorderLayout.NORTH);
        page.add(center, BorderLayout.CENTER);

        contentPanel.add(page, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JPanel createCard(
            String title,
            String value,
            String description,
            Color accent) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 18, 20, 18));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 28));
        valueLabel.setForeground(accent);
        valueLabel.setBorder(new EmptyBorder(12, 0, 8, 0));

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        descriptionLabel.setForeground(MUTED);

        card.add(titleLabel);
        card.add(valueLabel);
        card.add(descriptionLabel);

        return card;
    }

    private JPanel createChartCard(String title, JPanel chart) {

        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        heading.setForeground(TEXT);

        card.add(heading, BorderLayout.NORTH);
        card.add(chart, BorderLayout.CENTER);

        return card;
    }

    // PIE CHART
    private class GradePieChart extends JPanel {

        private final int[] gradeCounts = new int[6];

        private final String[] grades = {
                "A+", "A", "B", "C", "D", "F"
        };

        private final Color[] colors = {
                new Color(35, 160, 110),
                new Color(55, 115, 230),
                new Color(120, 100, 210),
                new Color(235, 170, 55),
                new Color(230, 115, 65),
                new Color(210, 75, 85)
        };

        GradePieChart(List<Student> students) {

            setBackground(Color.WHITE);

            for (Student student : students) {

                double marks = student.getMarks();

                if (marks >= 90) {
                    gradeCounts[0]++;
                } else if (marks >= 80) {
                    gradeCounts[1]++;
                } else if (marks >= 70) {
                    gradeCounts[2]++;
                } else if (marks >= 60) {
                    gradeCounts[3]++;
                } else if (marks >= 50) {
                    gradeCounts[4]++;
                } else {
                    gradeCounts[5]++;
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int total = 0;

            for (int count : gradeCounts) {
                total += count;
            }

            int chartSize = Math.min(155, getHeight() - 30);
            chartSize = Math.max(90, chartSize);

            int x = 15;
            int y = Math.max(10, (getHeight() - chartSize) / 2);

            if (total == 0) {

                g2.setColor(MUTED);
                g2.setFont(new Font("Arial", Font.PLAIN, 13));
                g2.drawString("No student data available.", 20, 45);

            } else {

                int startAngle = 90;

                for (int i = 0; i < gradeCounts.length; i++) {

                    if (gradeCounts[i] == 0) {
                        continue;
                    }

                    int angle = (int) Math.round(
                            360.0 * gradeCounts[i] / total
                    );

                    g2.setColor(colors[i]);

                    g2.fillArc(
                            x, y, chartSize, chartSize,
                            startAngle, angle
                    );

                    startAngle += angle;
                }
            }

            // Legend
            int legendX = chartSize + 35;
            int legendY = Math.max(22, (getHeight() - 125) / 2);

            g2.setFont(new Font("Arial", Font.PLAIN, 12));

            for (int i = 0; i < grades.length; i++) {

                g2.setColor(colors[i]);
                g2.fillRoundRect(
                        legendX, legendY + i * 21,
                        12, 12, 4, 4
                );

                g2.setColor(TEXT);

                String legendText = grades[i] + "  (" +
                        gradeCounts[i] + ")";

                g2.drawString(
                        legendText,
                        legendX + 20,
                        legendY + 11 + i * 21
                );
            }

            g2.dispose();
        }
    }

    // BAR CHART
    private class PerformanceBarChart extends JPanel {

        private final List<Student> students;

        PerformanceBarChart(List<Student> students) {

            this.students = new ArrayList<>(students);
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int left = 38;
            int top = 20;
            int bottom = getHeight() - 45;
            int chartHeight = Math.max(50, bottom - top);
            int chartWidth = getWidth() - left - 15;

            // Horizontal grid lines and labels
            g2.setFont(new Font("Arial", Font.PLAIN, 10));

            for (int value = 0; value <= 100; value += 20) {

                int y = bottom -
                        (int) (chartHeight * value / 100.0);

                g2.setColor(new Color(230, 234, 240));
                g2.drawLine(left, y, left + chartWidth, y);

                g2.setColor(MUTED);
                g2.drawString(String.valueOf(value), 8, y + 4);
            }

            if (students.isEmpty()) {

                g2.setColor(MUTED);
                g2.setFont(new Font("Arial", Font.PLAIN, 13));
                g2.drawString(
                        "No student marks available.",
                        left + 15,
                        top + 40
                );

                g2.dispose();
                return;
            }

            List<Student> sorted = new ArrayList<>(students);

            sorted.sort(
                    (a, b) -> Double.compare(
                            b.getMarks(), a.getMarks()
                    )
            );

            int count = Math.min(6, sorted.size());
            int slotWidth = chartWidth / count;
            int barWidth = Math.min(35, Math.max(12, slotWidth - 15));

            for (int i = 0; i < count; i++) {

                Student student = sorted.get(i);

                double marks = Math.max(
                        0, Math.min(100, student.getMarks())
                );

                int barHeight = (int) (
                        chartHeight * marks / 100.0
                );

                int x = left + i * slotWidth +
                        (slotWidth - barWidth) / 2;

                int y = bottom - barHeight;

                g2.setColor(BLUE);

                g2.fillRoundRect(
                        x, y, barWidth, barHeight,
                        8, 8
                );

                g2.setColor(TEXT);
                g2.setFont(new Font("Arial", Font.BOLD, 10));

                String markText = String.format("%.0f", marks);

                g2.drawString(
                        markText,
                        x + barWidth / 2 - 7,
                        Math.max(top + 10, y - 6)
                );

                String name = student.getName();

                if (name.length() > 8) {
                    name = name.substring(0, 8);
                }

                g2.setFont(new Font("Arial", Font.PLAIN, 9));
                g2.setColor(MUTED);

                g2.drawString(
                        name,
                        x - 4,
                        bottom + 16
                );
            }

            g2.dispose();
        }
    }

    private void showSection(JPanel panel) {

        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
