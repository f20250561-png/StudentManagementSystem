
package com.sms.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPasswordCheckBox;

    public LoginFrame() {

        setTitle("Blue Nova | Student Management System");
        setSize(960, 610);
        setMinimumSize(new Dimension(850, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(BlueNovaTheme.WHITE);

        mainPanel.add(createBrandPanel());
        mainPanel.add(createLoginPanel());

        setContentPane(mainPanel);
    }

    // ==========================================
    // LEFT BRANDING PANEL
    // ==========================================

    private JPanel createBrandPanel() {

        JPanel panel = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setPaint(new GradientPaint(
                        0, 0,
                        new Color(10, 24, 54),
                        getWidth(), getHeight(),
                        new Color(36, 91, 190)
                ));

                g2.fillRect(0, 0, getWidth(), getHeight());

                // Decorative blue circles
                g2.setColor(new Color(255, 255, 255, 15));
                g2.fillOval(
                        getWidth() - 190, -90,
                        300, 300
                );

                g2.fillOval(
                        -110, getHeight() - 180,
                        280, 280
                );

                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillOval(
                        getWidth() - 110, getHeight() - 130,
                        170, 170
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(48, 45, 40, 40));

        // Brand
        JPanel brand = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 0, 0
        ));
        brand.setOpaque(false);

        JLabel logo = new JLabel("✦");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        logo.setForeground(new Color(135, 190, 255));

        JLabel brandName = new JLabel("  BLUE NOVA");
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 19));
        brandName.setForeground(Color.WHITE);

        brand.add(logo);
        brand.add(brandName);

        panel.add(brand, BorderLayout.NORTH);

        // Welcome content
        JPanel welcome = new JPanel();
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));
        welcome.setOpaque(false);

        JLabel eyebrow = new JLabel("SMARTER ACADEMIC MANAGEMENT");
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        eyebrow.setForeground(new Color(160, 202, 255));
        eyebrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel heading = new JLabel(
                "<html>Manage<br>Education.<br>"
                + "<span style='color:#8FC5FF'>Elevate</span><br>"
                + "Potential.</html>"
        );

        heading.setFont(new Font("Segoe UI", Font.BOLD, 39));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Your all-in-one workspace for<br>"
                + "students, teachers, marks and<br>"
                + "academic performance.</html>"
        );

        description.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        description.setForeground(new Color(205, 220, 245));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        welcome.add(eyebrow);
        welcome.add(Box.createVerticalStrut(24));
        welcome.add(heading);
        welcome.add(Box.createVerticalStrut(22));
        welcome.add(description);

        panel.add(welcome, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
                "STUDENT MANAGEMENT SYSTEM  •  VERSION 1.0"
        );

        footer.setFont(new Font("Segoe UI", Font.BOLD, 9));
        footer.setForeground(new Color(175, 198, 230));

        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    // ==========================================
    // RIGHT LOGIN PANEL
    // ==========================================

    private JPanel createLoginPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BlueNovaTheme.WHITE);
        panel.setBorder(new EmptyBorder(35, 48, 35, 48));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        JLabel welcomeLabel = new JLabel("Welcome back");
        welcomeLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );
        welcomeLabel.setForeground(BlueNovaTheme.TEXT);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Sign in to access your academic workspace."
        );
        subtitle.setFont(BlueNovaTheme.FONT_REGULAR);
        subtitle.setForeground(BlueNovaTheme.MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(welcomeLabel);
        content.add(Box.createVerticalStrut(9));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(38));

        // Username
        JLabel usernameLabel = createFieldLabel("USERNAME");

        usernameField = new JTextField();
        BlueNovaTheme.styleTextField(usernameField);
        usernameField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        content.add(usernameLabel);
        content.add(Box.createVerticalStrut(9));
        content.add(usernameField);
        content.add(Box.createVerticalStrut(22));

        // Password
        JLabel passwordLabel = createFieldLabel("PASSWORD");

        passwordField = new JPasswordField();
        BlueNovaTheme.styleTextField(passwordField);
        passwordField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        content.add(passwordLabel);
        content.add(Box.createVerticalStrut(9));
        content.add(passwordField);
        content.add(Box.createVerticalStrut(10));

        // Show password
        showPasswordCheckBox = new JCheckBox("Show password");
        showPasswordCheckBox.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        showPasswordCheckBox.setForeground(BlueNovaTheme.MUTED);
        showPasswordCheckBox.setBackground(BlueNovaTheme.WHITE);
        showPasswordCheckBox.setFocusPainted(false);
        showPasswordCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        showPasswordCheckBox.addActionListener(e -> {
            passwordField.setEchoChar(
                    showPasswordCheckBox.isSelected()
                            ? (char) 0
                            : '\u2022'
            );
        });

        content.add(showPasswordCheckBox);
        content.add(Box.createVerticalStrut(28));

        // Login button
        JButton loginButton = BlueNovaTheme.createButton(
                "SIGN IN  →"
        );

        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );
        loginButton.setPreferredSize(
                new Dimension(300, 48)
        );

        loginButton.addActionListener(e -> authenticate());

        content.add(loginButton);
        content.add(Box.createVerticalStrut(24));

        // Demo credentials
        JPanel demoPanel = new JPanel();
        demoPanel.setLayout(new BoxLayout(
                demoPanel, BoxLayout.Y_AXIS
        ));
        demoPanel.setBackground(BlueNovaTheme.ICE);
        demoPanel.setBorder(new EmptyBorder(14, 16, 14, 16));
        demoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        demoPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 75)
        );

        JLabel demoTitle = new JLabel("DEMO ACCESS");
        demoTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );
        demoTitle.setForeground(BlueNovaTheme.BLUE);

        JLabel demoCredentials = new JLabel(
                "Username: admin     Password: admin123"
        );
        demoCredentials.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );
        demoCredentials.setForeground(BlueNovaTheme.TEXT);

        demoPanel.add(demoTitle);
        demoPanel.add(Box.createVerticalStrut(7));
        demoPanel.add(demoCredentials);

        content.add(demoPanel);

        // Footer
        content.add(Box.createVerticalStrut(28));

        JLabel footer = new JLabel(
                "SECURE ACCESS  •  BLUE NOVA"
        );
        footer.setFont(
                new Font("Segoe UI", Font.BOLD, 9)
        );
        footer.setForeground(BlueNovaTheme.MUTED);
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(footer);

        panel.add(content);

        // Enter key submits login
        getRootPane().setDefaultButton(loginButton);

        return panel;
    }

    // ==========================================
    // FIELD LABEL
    // ==========================================

    private JLabel createFieldLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );
        label.setForeground(BlueNovaTheme.NAVY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // ==========================================
    // AUTHENTICATION
    // ==========================================

    private void authenticate() {

        String username = usernameField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );

        if (username.equals("admin")
                && password.equals("admin123")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome to Blue Nova!",
                    "Login Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

            new DashboardFrame().setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Authentication Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            passwordField.requestFocus();
        }
    }
}
