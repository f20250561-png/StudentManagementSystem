
package com.sms.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color navy = new Color(25, 43, 75);
    private final Color blue = new Color(45, 105, 190);
    private final Color textColor = new Color(45, 55, 75);

    public LoginFrame() {

        setTitle("Student Management System - Login");
        setSize(850, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(Color.WHITE);

        // LEFT WELCOME PANEL
        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(welcomePanel, BoxLayout.Y_AXIS));
        welcomePanel.setBackground(navy);
        welcomePanel.setBorder(new EmptyBorder(65, 45, 45, 45));

        JLabel logo = new JLabel("SMS");
        logo.setFont(new Font("Arial", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeTitle = new JLabel(
            "<html>Welcome to<br>Student Management<br>System</html>"
        );
        welcomeTitle.setFont(new Font("Arial", Font.BOLD, 29));
        welcomeTitle.setForeground(Color.WHITE);
        welcomeTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeDescription = new JLabel(
            "<html>Manage students, teachers, marks<br>" +
            "and academic performance in one place.</html>"
        );
        welcomeDescription.setFont(new Font("Arial", Font.PLAIN, 14));
        welcomeDescription.setForeground(new Color(205, 216, 235));
        welcomeDescription.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeFooter = new JLabel("LEARN  •  MANAGE  •  GROW");
        welcomeFooter.setFont(new Font("Arial", Font.BOLD, 11));
        welcomeFooter.setForeground(new Color(150, 185, 235));
        welcomeFooter.setAlignmentX(Component.LEFT_ALIGNMENT);

        welcomePanel.add(logo);
        welcomePanel.add(Box.createVerticalStrut(85));
        welcomePanel.add(welcomeTitle);
        welcomePanel.add(Box.createVerticalStrut(22));
        welcomePanel.add(welcomeDescription);
        welcomePanel.add(Box.createVerticalGlue());
        welcomePanel.add(welcomeFooter);

        // RIGHT LOGIN PANEL
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(new EmptyBorder(65, 50, 45, 50));

        JLabel loginTitle = new JLabel("Sign In");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 30));
        loginTitle.setForeground(textColor);
        loginTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Enter your account details to continue");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel usernameLabel = new JLabel("USERNAME");
        styleLabel(usernameLabel);

        usernameField = new JTextField();
        styleTextField(usernameField);
        usernameField.setToolTipText("Enter username");

        JLabel passwordLabel = new JLabel("PASSWORD");
        styleLabel(passwordLabel);

        passwordField = new JPasswordField();
        styleTextField(passwordField);
        passwordField.setToolTipText("Enter password");

        JCheckBox showPassword = new JCheckBox("Show password");
        showPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        showPassword.setForeground(Color.GRAY);
        showPassword.setBackground(Color.WHITE);
        showPassword.setFocusPainted(false);
        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        char defaultEchoChar = passwordField.getEchoChar();

        showPassword.addActionListener(e -> {
            passwordField.setEchoChar(
                showPassword.isSelected() ? (char) 0 : defaultEchoChar
            );
        });

        JButton loginButton = new JButton("SIGN IN");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(blue);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginButton.setPreferredSize(new Dimension(300, 45));

        loginButton.addActionListener(e -> authenticate());

        JLabel demoTitle = new JLabel("DEMO ACCOUNT");
        demoTitle.setFont(new Font("Arial", Font.BOLD, 11));
        demoTitle.setForeground(blue);
        demoTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel demoDetails = new JLabel(
            "<html>Username: admin<br>Password: admin123</html>"
        );
        demoDetails.setFont(new Font("Arial", Font.PLAIN, 12));
        demoDetails.setForeground(Color.GRAY);
        demoDetails.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginPanel.add(loginTitle);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(subtitle);
        loginPanel.add(Box.createVerticalStrut(38));

        loginPanel.add(usernameLabel);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(usernameField);
        loginPanel.add(Box.createVerticalStrut(22));

        loginPanel.add(passwordLabel);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(passwordField);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(showPassword);
        loginPanel.add(Box.createVerticalStrut(25));

        loginPanel.add(loginButton);
        loginPanel.add(Box.createVerticalStrut(30));
        loginPanel.add(demoTitle);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(demoDetails);

        mainPanel.add(welcomePanel);
        mainPanel.add(loginPanel);

        add(mainPanel);

        getRootPane().setDefaultButton(loginButton);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(textColor);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(textColor);
        field.setBackground(new Color(248, 250, 253));
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 226, 235)),
                new EmptyBorder(8, 10, 8, 10)
            )
        );
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setPreferredSize(new Dimension(300, 42));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void authenticate() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.equals("admin") &&
            password.equals("admin123")) {

            JOptionPane.showMessageDialog(
                this,
                "Login successful!",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
            new DashboardFrame().setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
