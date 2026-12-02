package com.sms.gui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class BlueNovaTheme {

    private BlueNovaTheme() {}

    public static final Color NAVY = new Color(13, 27, 56);
    public static final Color NAVY_LIGHT = new Color(24, 43, 82);
    public static final Color NAVY_HOVER = new Color(35, 57, 105);

    public static final Color BLUE = new Color(37, 99, 235);
    public static final Color BLUE_LIGHT = new Color(59, 130, 246);
    public static final Color BLUE_DARK = new Color(29, 78, 216);

    public static final Color ICE = new Color(239, 246, 255);
    public static final Color BACKGROUND = new Color(244, 247, 253);
    public static final Color WHITE = Color.WHITE;

    public static final Color TEXT = new Color(25, 39, 66);
    public static final Color MUTED = new Color(112, 128, 153);
    public static final Color BORDER = new Color(226, 234, 246);

    public static final Color SUCCESS = new Color(16, 160, 120);
    public static final Color WARNING = new Color(234, 155, 45);
    public static final Color DANGER = new Color(220, 65, 85);

    public static final Font FONT_REGULAR =
            new Font("Segoe UI", Font.PLAIN, 13);

    public static final Font FONT_MEDIUM =
            new Font("Segoe UI", Font.BOLD, 13);

    public static final Font FONT_TITLE =
            new Font("Segoe UI", Font.BOLD, 28);

    public static final Font FONT_HEADING =
            new Font("Segoe UI", Font.BOLD, 18);

    public static final Font FONT_SMALL =
            new Font("Segoe UI", Font.PLAIN, 11);

    public static JPanel createPage() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(BACKGROUND);
        panel.setBorder(new EmptyBorder(28, 30, 28, 30));
        return panel;
    }

    public static JPanel createHeader(String title, String subtitle) {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(TEXT);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(FONT_REGULAR);
        subtitleLabel.setForeground(MUTED);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(titleLabel);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitleLabel);

        return header;
    }

    public static JPanel createCard() {
        return createCard(new BorderLayout());
    }

    public static JPanel createCard(LayoutManager layout) {

        JPanel card = new JPanel(layout) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int width = getWidth();
                int height = getHeight();

                g2.setColor(new Color(25, 55, 100, 13));
                g2.fillRoundRect(
                        2, 5, width - 4, height - 7, 22, 22
                );

                g2.setColor(WHITE);
                g2.fillRoundRect(
                        1, 1, width - 3, height - 9, 22, 22
                );

                g2.setColor(BORDER);
                g2.drawRoundRect(
                        1, 1, width - 3, height - 9, 22, 22
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        card.setOpaque(false);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        return card;
    }

    public static JPanel createGradientPanel(
            Color first,
            Color second,
            LayoutManager layout) {

        JPanel panel = new JPanel(layout) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setPaint(new GradientPaint(
                        0, 0, first,
                        getWidth(), getHeight(), second
                ));

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(), 22, 22
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        panel.setOpaque(false);
        return panel;
    }

    public static JButton createButton(String text) {
        return createButton(text, BLUE, BLUE_DARK);
    }

    public static JButton createButton(
            String text,
            Color first,
            Color second) {

        JButton button = new JButton(text) {

            private boolean hovered = false;

            {
                addMouseListener(new MouseAdapter() {

                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hovered = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        hovered = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                Color start = hovered ? BLUE_LIGHT : first;
                Color end = hovered ? BLUE : second;

                if (!isEnabled()) {
                    start = new Color(170, 185, 210);
                    end = new Color(145, 160, 185);
                }

                g2.setPaint(new GradientPaint(
                        0, 0, start,
                        getWidth(), getHeight(), end
                ));

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(), 13, 13
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(FONT_MEDIUM);
        button.setForeground(WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        button.setBorder(new EmptyBorder(11, 20, 11, 20));
        button.setPreferredSize(new Dimension(150, 42));

        return button;
    }

    public static void styleTextField(JTextField field) {

        field.setFont(FONT_REGULAR);
        field.setForeground(TEXT);
        field.setBackground(WHITE);
        field.setCaretColor(BLUE);
        field.setPreferredSize(new Dimension(180, 40));

        field.setBorder(new CompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(8, 12, 8, 12)
        ));
    }

    public static void styleComboBox(JComboBox<?> comboBox) {

        comboBox.setFont(FONT_REGULAR);
        comboBox.setForeground(TEXT);
        comboBox.setBackground(WHITE);
        comboBox.setFocusable(false);
        comboBox.setPreferredSize(new Dimension(180, 40));

        comboBox.setBorder(
                new LineBorder(BORDER, 1, true)
        );
    }

    public static JLabel createSectionTitle(String text) {

        JLabel label = new JLabel(text);
        label.setFont(FONT_HEADING);
        label.setForeground(TEXT);

        return label;
    }

    public static JLabel createMutedLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(FONT_SMALL);
        label.setForeground(MUTED);

        return label;
    }

    public static void styleTable(JTable table) {

        table.setFont(FONT_REGULAR);
        table.setForeground(TEXT);
        table.setBackground(WHITE);
        table.setRowHeight(42);

        table.setGridColor(new Color(238, 242, 249));
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);

        table.setSelectionBackground(ICE);
        table.setSelectionForeground(BLUE_DARK);

        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();

        header.setFont(FONT_MEDIUM);
        header.setForeground(NAVY);
        header.setBackground(ICE);
        header.setPreferredSize(new Dimension(0, 44));
        header.setReorderingAllowed(false);
    }

    public static JButton createNavButton(String text) {

        JButton button = new JButton(text);

        button.setFont(FONT_MEDIUM);
        button.setForeground(new Color(205, 218, 242));
        button.setBackground(NAVY);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setBorder(
                new EmptyBorder(13, 20, 13, 15)
        );

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(NAVY_HOVER);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(NAVY);
                }
            }
        });

        return button;
    }

    public static JSeparator createDivider() {

        JSeparator separator = new JSeparator();
        separator.setForeground(BORDER);
        separator.setBackground(BORDER);

        return separator;
    }
}
