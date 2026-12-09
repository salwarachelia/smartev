/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.smartev;

import static com.smartev.Theme.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Dialog {

    private static boolean confirmed;

    // ==========================================
    // PUBLIC METHODS
    // ==========================================

    public static void success(Component parent, String message) {
        showMessage(parent, "Berhasil", message, "SUCCESS", "✓");
    }

    public static void error(Component parent, String message) {
        showMessage(parent, "Terjadi Kesalahan", message, "ERROR", "!");
    }

    public static void warning(Component parent, String message) {
        showMessage(parent, "Peringatan", message, "WARNING", "!");
    }

    public static void info(Component parent, String message) {
        showMessage(parent, "Informasi", message, "INFO", "i");
    }

    public static boolean confirm(Component parent, String message) {
        confirmed = false;

        showDialog(
                parent,
                "Konfirmasi",
                message,
                "WARNING",
                "!",
                true
        );

        return confirmed;
    }

    // ==========================================
    // MESSAGE DIALOG
    // ==========================================

    private static void showMessage(
            Component parent,
            String title,
            String message,
            String type,
            String icon
    ) {
        showDialog(parent, title, message, type, icon, false);
    }

    // ==========================================
    // MAIN DIALOG
    // ==========================================

    private static void showDialog(
            Component parent,
            String title,
            String message,
            String type,
            String icon,
            boolean isConfirm
    ) {

        Window owner = SwingUtilities.getWindowAncestor(parent);

        JDialog dialog = new JDialog(
                owner,
                Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setUndecorated(true);
        dialog.setSize(420, 270);
        dialog.setLocationRelativeTo(parent);
        dialog.setBackground(new Color(0, 0, 0, 0));

        // Main container
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(SURFACE);
        container.setBorder(
                BorderFactory.createLineBorder(BORDER, 1)
        );

        // ======================================
        // HEADER
        // ======================================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(SURFACE);
        header.setBorder(new EmptyBorder(15, 20, 5, 15));

        JLabel headerTitle = new JLabel("SmartEV");
        headerTitle.setFont(FONT_BOLD);
        headerTitle.setForeground(TEXT);

        JButton closeButton = new JButton("×");
        closeButton.setFont(new Font(FONT_NAME, Font.PLAIN, 23));
        closeButton.setForeground(TEXT_SECONDARY);
        closeButton.setBackground(SURFACE);
        closeButton.setBorderPainted(false);
        closeButton.setFocusPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        closeButton.addActionListener(e -> dialog.dispose());

        header.add(headerTitle, BorderLayout.WEST);
        header.add(closeButton, BorderLayout.EAST);

        // ======================================
        // CONTENT
        // ======================================

        JPanel content = new JPanel();
        content.setBackground(SURFACE);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(15, 30, 15, 30));

        Color statusColor = getStatusColor(type);

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font(FONT_NAME, Font.BOLD, 30));
        iconLabel.setForeground(statusColor);
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_SUBTITLE);
        titleLabel.setForeground(TEXT);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel messageLabel = new JLabel(
                "<html><div style='text-align:center;width:320px;'>"
                + message
                + "</div></html>"
        );

        messageLabel.setFont(FONT_REGULAR);
        messageLabel.setForeground(TEXT_SECONDARY);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(iconLabel);
        content.add(Box.createVerticalStrut(10));
        content.add(titleLabel);
        content.add(Box.createVerticalStrut(10));
        content.add(messageLabel);

        // ======================================
        // BUTTONS
        // ======================================

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        buttonPanel.setBackground(SURFACE);
        buttonPanel.setBorder(new EmptyBorder(0, 10, 15, 10));

        if (isConfirm) {

            JButton cancelButton = createButton(
                    "Batal",
                    SURFACE_LIGHT,
                    TEXT_SECONDARY
            );

            JButton confirmButton = createButton(
                    "Ya, Lanjutkan",
                    PRIMARY,
                    TEXT
            );

            cancelButton.addActionListener(e -> dialog.dispose());

            confirmButton.addActionListener(e -> {
                confirmed = true;
                dialog.dispose();
            });

            buttonPanel.add(cancelButton);
            buttonPanel.add(confirmButton);

        } else {

            JButton okButton = createButton(
                    "Mengerti",
                    PRIMARY,
                    TEXT
            );

            okButton.addActionListener(e -> dialog.dispose());

            buttonPanel.add(okButton);
        }

        // ======================================
        // ASSEMBLE
        // ======================================

        container.add(header, BorderLayout.NORTH);
        container.add(content, BorderLayout.CENTER);
        container.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setContentPane(container);

        // Escape to close
        dialog.getRootPane().registerKeyboardAction(
                e -> dialog.dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        dialog.setVisible(true);
    }

    // ==========================================
    // BUTTON DESIGN
    // ==========================================

    private static JButton createButton(
            String text,
            Color background,
            Color foreground
    ) {

        JButton button = new JButton(text) {

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                Color color = getModel().isPressed()
                        ? background.darker()
                        : getModel().isRollover()
                                ? background.brighter()
                                : background;

                g2.setColor(color);
                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(), 12, 12
                );

                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(FONT_BOLD);
        button.setForeground(foreground);
        button.setBackground(background);
        button.setPreferredSize(new Dimension(135, 40));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ==========================================
    // STATUS COLORS
    // ==========================================

    private static Color getStatusColor(String type) {

        return switch (type) {
            case "SUCCESS" -> SUCCESS;
            case "ERROR" -> DANGER;
            case "WARNING" -> WARNING;
            case "INFO" -> INFO;
            default -> PRIMARY_LIGHT;
        };
    }

    private static class ModalityType {

        private static java.awt.Dialog.ModalityType APPLICATION_MODAL;

        public ModalityType() {
        }
    }
}
