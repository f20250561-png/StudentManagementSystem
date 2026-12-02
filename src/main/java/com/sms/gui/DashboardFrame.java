
package com.sms.gui;

import com.sms.models.Student;
import com.sms.services.StudentService;
import com.sms.services.TeacherService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DashboardFrame extends JFrame {

    private JPanel contentPanel;
    private JButton activeButton;

    private final Color SIDEBAR = BlueNovaTheme.NAVY;
    private final Color BACKGROUND = BlueNovaTheme.BACKGROUND;
    private final Color TEXT = BlueNovaTheme.TEXT;
    private final Color MUTED = BlueNovaTheme.MUTED;
    private final Color BLUE = BlueNovaTheme.BLUE;

    public DashboardFrame() {

        setTitle("Blue Nova | Student Management System");
        setSize(1350, 820);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        createSidebar();

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(
                new EmptyBorder(28, 32, 28, 32)
        );

        add(contentPanel, BorderLayout.CENTER);

        showDashboard();
    }

    // ==========================================
    // SIDEBAR
    // ==========================================

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(
                sidebar, BoxLayout.Y_AXIS
        ));

        sidebar.setBorder(
                new EmptyBorder(30, 18, 25, 18)
        );

        // Branding
        JPanel brandPanel = new JPanel();
        brandPanel.setOpaque(false);
        brandPanel.setLayout(new BoxLayout(
                brandPanel, BoxLayout.Y_AXIS
        ));
        brandPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logo = new JLabel("✦  BLUE NOVA");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel brandSubtitle = new JLabel(
                "STUDENT MANAGEMENT SYSTEM"
        );
        brandSubtitle.setFont(
                new Font("Segoe UI", Font.BOLD, 9)
        );
        brandSubtitle.setForeground(
                new Color(145, 172, 215)
        );
        brandSubtitle.setBorder(
                new EmptyBorder(7, 3, 0, 0)
        );
        brandSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        brandPanel.add(logo);
        brandPanel.add(brandSubtitle);

        sidebar.add(brandPanel);
        sidebar.add(Box.createVerticalStrut(45));

        // Navigation heading
        JLabel menuLabel = new JLabel("MAIN MENU");
        menuLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );
        menuLabel.setForeground(
                new Color(125, 150, 190)
        );
        menuLabel.setBorder(
                new EmptyBorder(0, 12, 14, 0)
        );
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuLabel);

        // Navigation items
        addMenuButton(
                sidebar, "⌂   Dashboard", true,
                this::showDashboard
        );

        addMenuButton(
                sidebar, "♙   Students", false,
                () -> showSection(new StudentPanel())
        );

        addMenuButton(
                sidebar, "♟   Teachers", false,
                () -> showSection(new TeacherPanel())
        );

        addMenuButton(
                sidebar, "▤   Marks", false,
                () -> showSection(new MarksPanel())
        );

        addMenuButton(
                sidebar, "▣   Report Cards", false,
                () -> showSection(new ReportCardPanel())
        );

        addMenuButton(
                sidebar, "◷   Attendance", false,
                () -> showSection(new AttendancePanel())
        );

        sidebar.add(Box.createVerticalGlue());

        // User information
        JPanel userPanel = new JPanel(new BorderLayout(10, 0));
        userPanel.setOpaque(false);
        userPanel.setBorder(
                new EmptyBorder(15, 5, 18, 5)
        );
        userPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        userPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 65)
        );

        JLabel avatar = new JLabel("A", SwingConstants.CENTER);
        avatar.setFont(
                new Font("Segoe UI", Font.BOLD, 17)
        );
        avatar.setForeground(Color.WHITE);
        avatar.setOpaque(true);
        avatar.setBackground(BLUE);
        avatar.setPreferredSize(new Dimension(42, 42));

        JPanel userDetails = new JPanel();
        userDetails.setOpaque(false);
        userDetails.setLayout(new BoxLayout(
                userDetails, BoxLayout.Y_AXIS
        ));

        JLabel adminName = new JLabel("Administrator");
        adminName.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        adminName.setForeground(Color.WHITE);

        JLabel adminRole = new JLabel("System Admin");
        adminRole.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );
        adminRole.setForeground(
                new Color(155, 178, 215)
        );

        userDetails.add(adminName);
        userDetails.add(Box.createVerticalStrut(4));
        userDetails.add(adminRole);

        userPanel.add(avatar, BorderLayout.WEST);
        userPanel.add(userDetails, BorderLayout.CENTER);

        sidebar.add(userPanel);

        // Logout
        JButton logout = BlueNovaTheme.createNavButton(
                "↪   Logout"
        );

        logout.setForeground(
                new Color(255, 170, 180)
        );

        logout.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });

        logout.setAlignmentX(Component.LEFT_ALIGNMENT);
        logout.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 46)
        );

        sidebar.add(logout);

        add(sidebar, BorderLayout.WEST);
    }

    // ==========================================
    // NAVIGATION BUTTONS
    // ==========================================

    private void addMenuButton(
            JPanel sidebar,
            String name,
            boolean selected,
            Runnable action) {

        JButton button = BlueNovaTheme.createNavButton(name);

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );

        button.addActionListener(e -> {

            if (activeButton != null) {
                styleNavigation(activeButton, false);
            }

            activeButton = button;
            styleNavigation(button, true);

            action.run();
        });

        if (selected) {
            activeButton = button;
            styleNavigation(button, true);
        }

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(7));
    }

    private void styleNavigation(
            JButton button,
            boolean selected) {

        button.setBackground(
                selected
                        ? new Color(37, 99, 235)
                        : SIDEBAR
        );

        button.setForeground(
                selected
                        ? Color.WHITE
                        : new Color(195, 211, 237)
        );

        button.setBorder(
                new EmptyBorder(13, 15, 13, 10)
        );
    }

    // ==========================================
    // MAIN DASHBOARD
    // ==========================================

    private void showDashboard() {

        contentPanel.removeAll();

        JPanel page = new JPanel(new BorderLayout(22, 24));
        page.setBackground(BACKGROUND);

        // Retrieve database information
        List<Student> students = new ArrayList<>();
        int teacherCount = 0;

        try {

            students = new StudentService().getAllStudents();

            teacherCount =
                    new TeacherService().getAllTeachers().size();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not load dashboard information: "
                            + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        // Header
        page.add(createDashboardHeader(), BorderLayout.NORTH);

        // Main content
        JPanel mainContent = new JPanel(new BorderLayout(20, 22));
        mainContent.setBackground(BACKGROUND);

        // Statistics
        JPanel stats = new JPanel(
                new GridLayout(1, 3, 18, 18)
        );
        stats.setOpaque(false);

        stats.add(createStatCard(
                "TOTAL STUDENTS",
                String.valueOf(students.size()),
                "Registered student records",
                "♙",
                BLUE
        ));

        stats.add(createStatCard(
                "TOTAL TEACHERS",
                String.valueOf(teacherCount),
                "Registered teaching staff",
                "♟",
                BlueNovaTheme.SUCCESS
        ));

        stats.add(createStatCard(
                "ACADEMIC REPORTS",
                "REPORTS",
                "Generate student report cards",
                "▣",
                new Color(132, 88, 215)
        ));

        mainContent.add(stats, BorderLayout.NORTH);

        // Charts
        JPanel charts = new JPanel(
                new GridLayout(1, 2, 18, 18)
        );
        charts.setOpaque(false);

        charts.add(createChartCard(
                "Grade Distribution",
                "Student grade breakdown",
                new GradePieChart(students)
        ));

        charts.add(createChartCard(
                "Student Performance",
                "Top six students by marks",
                new PerformanceBarChart(students)
        ));

        mainContent.add(charts, BorderLayout.CENTER);

        // Welcome footer
        mainContent.add(
                createWelcomeCard(),
                BorderLayout.SOUTH
        );

        page.add(mainContent, BorderLayout.CENTER);

        contentPanel.add(page, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ==========================================
    // DASHBOARD HEADER
    // ==========================================

    private JPanel createDashboardHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titles = new JPanel();
        titles.setLayout(new BoxLayout(
                titles, BoxLayout.Y_AXIS
        ));
        titles.setOpaque(false);

        JLabel title = new JLabel("Dashboard");
        title.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Welcome back! Here's your institutional overview."
        );
        subtitle.setFont(BlueNovaTheme.FONT_REGULAR);
        subtitle.setForeground(MUTED);

        titles.add(title);
        titles.add(Box.createVerticalStrut(7));
        titles.add(subtitle);

        JLabel date = new JLabel(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern(
                                "EEEE, dd MMMM yyyy"
                        )
                )
        );

        date.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        date.setForeground(BlueNovaTheme.BLUE);
        date.setBorder(
                new EmptyBorder(12, 16, 12, 16)
        );
        date.setOpaque(true);
        date.setBackground(BlueNovaTheme.ICE);

        header.add(titles, BorderLayout.WEST);
        header.add(date, BorderLayout.EAST);

        return header;
    }

    // ==========================================
    // STATISTIC CARDS
    // ==========================================

    private JPanel createStatCard(
            String title,
            String value,
            String description,
            String symbol,
            Color accent) {

        JPanel card = BlueNovaTheme.createCard();

        card.setLayout(new BorderLayout(12, 12));
        card.setBorder(
                new EmptyBorder(19, 20, 19, 20)
        );

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel heading = new JLabel(title);
        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );
        heading.setForeground(MUTED);

        JLabel icon = new JLabel(
                symbol, SwingConstants.CENTER
        );
        icon.setFont(
                new Font("Segoe UI", Font.BOLD, 21)
        );
        icon.setForeground(accent);
        icon.setOpaque(true);
        icon.setBackground(new Color(
                accent.getRed(),
                accent.getGreen(),
                accent.getBlue(),
                24
        ));
        icon.setPreferredSize(new Dimension(45, 45));

        top.add(heading, BorderLayout.WEST);
        top.add(icon, BorderLayout.EAST);

        JPanel middle = new JPanel();
        middle.setOpaque(false);
        middle.setLayout(new BoxLayout(
                middle, BoxLayout.Y_AXIS
        ));

        JLabel number = new JLabel(value);
        number.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );
        number.setForeground(accent);

        JLabel detail = new JLabel(description);
        detail.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        detail.setForeground(MUTED);

        middle.add(number);
        middle.add(Box.createVerticalStrut(5));
        middle.add(detail);

        card.add(top, BorderLayout.NORTH);
        card.add(middle, BorderLayout.CENTER);

        return card;
    }

    // ==========================================
    // CHART CARDS
    // ==========================================

    private JPanel createChartCard(
            String title,
            String subtitle,
            JPanel chart) {

        JPanel card = BlueNovaTheme.createCard(
                new BorderLayout(12, 15)
        );

        card.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(
                heading, BoxLayout.Y_AXIS
        ));
        heading.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 17)
        );
        titleLabel.setForeground(TEXT);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        subtitleLabel.setForeground(MUTED);

        heading.add(titleLabel);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitleLabel);

        card.add(heading, BorderLayout.NORTH);
        card.add(chart, BorderLayout.CENTER);

        return card;
    }

    // ==========================================
    // WELCOME CARD
    // ==========================================

    private JPanel createWelcomeCard() {

        JPanel card = BlueNovaTheme.createGradientPanel(
                new Color(19, 48, 100),
                new Color(37, 99, 235),
                new BorderLayout()
        );

        card.setBorder(
                new EmptyBorder(17, 22, 17, 22)
        );

        JLabel message = new JLabel(
                "✦   Your academic workspace, all in one place."
        );

        message.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );
        message.setForeground(Color.WHITE);

        JLabel brand = new JLabel("BLUE NOVA  •  SMS");
        brand.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );
        brand.setForeground(
                new Color(205, 225, 255)
        );

        card.add(message, BorderLayout.WEST);
        card.add(brand, BorderLayout.EAST);

        return card;
    }

    // ==========================================
    // GRADE PIE CHART
    // ==========================================

    private class GradePieChart extends JPanel {

        private final int[] gradeCounts = new int[6];

        private final String[] grades = {
                "A+", "A", "B", "C", "D", "F"
        };

        private final Color[] colors = {
                new Color(22, 163, 115),
                new Color(37, 99, 235),
                new Color(126, 87, 194),
                new Color(234, 179, 55),
                new Color(235, 125, 65),
                new Color(215, 75, 95)
        };

        GradePieChart(List<Student> students) {

            setOpaque(false);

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

            int chartSize = Math.min(
                    175,
                    Math.max(95, getHeight() - 35)
            );

            int x = 12;
            int y = Math.max(
                    10,
                    (getHeight() - chartSize) / 2
            );

            if (total == 0) {

                g2.setColor(MUTED);
                g2.setFont(
                        new Font("Segoe UI", Font.PLAIN, 13)
                );

                g2.drawString(
                        "No student data available.",
                        20, 45
                );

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
                            x, y,
                            chartSize, chartSize,
                            startAngle, angle
                    );

                    startAngle += angle;
                }

                // White center creates a donut chart
                int innerSize = chartSize / 2;

                g2.setColor(Color.WHITE);

                g2.fillOval(
                        x + (chartSize - innerSize) / 2,
                        y + (chartSize - innerSize) / 2,
                        innerSize, innerSize
                );

                // Total number in center
                g2.setColor(TEXT);
                g2.setFont(
                        new Font("Segoe UI", Font.BOLD, 21)
                );

                String totalText = String.valueOf(total);

                FontMetrics fm = g2.getFontMetrics();

                g2.drawString(
                        totalText,
                        x + chartSize / 2
                                - fm.stringWidth(totalText) / 2,
                        y + chartSize / 2 + 6
                );
            }

            // Legend
            int legendX = chartSize + 32;
            int legendY = Math.max(
                    20,
                    (getHeight() - 130) / 2
            );

            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 12)
            );

            for (int i = 0; i < grades.length; i++) {

                g2.setColor(colors[i]);

                g2.fillRoundRect(
                        legendX,
                        legendY + i * 22,
                        12, 12, 5, 5
                );

                g2.setColor(TEXT);

                String legendText =
                        grades[i] + "   (" + gradeCounts[i] + ")";

                g2.drawString(
                        legendText,
                        legendX + 21,
                        legendY + 11 + i * 22
                );
            }

            g2.dispose();
        }
    }

    // ==========================================
    // STUDENT PERFORMANCE BAR CHART
    // ==========================================

    private class PerformanceBarChart extends JPanel {

        private final List<Student> students;

        PerformanceBarChart(List<Student> students) {

            this.students = new ArrayList<>(students);
            setOpaque(false);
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
            int top = 25;
            int bottom = getHeight() - 48;

            int chartHeight = Math.max(
                    50, bottom - top
            );

            int chartWidth = getWidth() - left - 15;

            // Grid lines
            g2.setFont(
                    new Font("Segoe UI", Font.PLAIN, 10)
            );

            for (int value = 0; value <= 100; value += 20) {

                int y = bottom -
                        (int) (
                                chartHeight * value / 100.0
                        );

                g2.setColor(
                        new Color(230, 236, 246)
                );

                g2.drawLine(
                        left, y,
                        left + chartWidth, y
                );

                g2.setColor(MUTED);

                g2.drawString(
                        String.valueOf(value),
                        8, y + 4
                );
            }

            if (students.isEmpty()) {

                g2.setColor(MUTED);
                g2.setFont(
                        new Font("Segoe UI", Font.PLAIN, 13)
                );

                g2.drawString(
                        "No student marks available.",
                        left + 15, top + 40
                );

                g2.dispose();
                return;
            }

            List<Student> sorted =
                    new ArrayList<>(students);

            sorted.sort(
                    (a, b) -> Double.compare(
                            b.getMarks(), a.getMarks()
                    )
            );

            int count = Math.min(6, sorted.size());

            int slotWidth = chartWidth / count;

            int barWidth = Math.min(
                    38,
                    Math.max(12, slotWidth - 14)
            );

            for (int i = 0; i < count; i++) {

                Student student = sorted.get(i);

                double marks = Math.max(
                        0,
                        Math.min(100, student.getMarks())
                );

                int barHeight = (int) (
                        chartHeight * marks / 100.0
                );

                int x = left + i * slotWidth
                        + (slotWidth - barWidth) / 2;

                int y = bottom - barHeight;

                // Gradient bar
                g2.setPaint(new GradientPaint(
                        x, y,
                        new Color(96, 165, 250),
                        x, bottom,
                        BlueNovaTheme.BLUE_DARK
                ));

                g2.fillRoundRect(
                        x, y,
                        barWidth, barHeight,
                        10, 10
                );

                // Marks value
                g2.setColor(TEXT);
                g2.setFont(
                        new Font("Segoe UI", Font.BOLD, 10)
                );

                String markText =
                        String.format("%.0f", marks);

                FontMetrics fm = g2.getFontMetrics();

                g2.drawString(
                        markText,
                        x + (barWidth - fm.stringWidth(markText)) / 2,
                        Math.max(top + 12, y - 7)
                );

                // Student name
                String name = student.getName();

                if (name.length() > 8) {
                    name = name.substring(0, 8);
                }

                g2.setFont(
                        new Font("Segoe UI", Font.PLAIN, 9)
                );

                g2.setColor(MUTED);

                g2.drawString(
                        name,
                        x - 5,
                        bottom + 17
                );
            }

            g2.dispose();
        }
    }

    // ==========================================
    // NAVIGATION CONTENT
    // ==========================================

    private void showSection(JPanel panel) {

        contentPanel.removeAll();

        contentPanel.add(
                panel,
                BorderLayout.CENTER
        );

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
