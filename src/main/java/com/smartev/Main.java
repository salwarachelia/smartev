/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.smartev;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import static com.smartev.Theme.*;

public class Main extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JLabel pageTitle;

    public Main() {
        setTitle("SmartEV - EV Management System");
        setSize(1280, 800);
        setMinimumSize(new Dimension(1050, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
    }

    // ==============================
    // SIDEBAR
    // ==============================
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("⚡ SmartEV");
        logo.setFont(new Font(FONT_NAME, Font.BOLD, 25));
        logo.setForeground(TEXT);
        logo.setBorder(new EmptyBorder(5, 10, 5, 10));

        JLabel subtitle = new JLabel("EV MANAGEMENT SYSTEM");
        subtitle.setFont(FONT_REGULAR.deriveFont(10f));
        subtitle.setForeground(TEXT_SECONDARY);
        subtitle.setBorder(new EmptyBorder(0, 12, 35, 10));

        sidebar.add(logo);
        sidebar.add(subtitle);

        JLabel menuLabel = new JLabel("MAIN MENU");
        menuLabel.setFont(FONT_BOLD.deriveFont(10f));
        menuLabel.setForeground(TEXT_SECONDARY);
        menuLabel.setBorder(new EmptyBorder(0, 12, 12, 0));

        sidebar.add(menuLabel);

        addMenuButton(sidebar, "Dashboard");
        addMenuButton(sidebar, "Data");
        addMenuButton(sidebar, "Transaksi");
        addMenuButton(sidebar, "Rekomendasi");
        addMenuButton(sidebar, "Laporan");

        sidebar.add(Box.createVerticalGlue());

        JLabel user = new JLabel("Administrator");
        user.setFont(FONT_BOLD);
        user.setForeground(TEXT);
        user.setBorder(new EmptyBorder(10, 10, 5, 10));

        JLabel role = new JLabel("System User");
        role.setFont(FONT_REGULAR.deriveFont(11f));
        role.setForeground(TEXT_SECONDARY);
        role.setBorder(new EmptyBorder(0, 10, 15, 10));

        sidebar.add(user);
        sidebar.add(role);

        JButton logout = createButton("Logout", false);

        logout.addActionListener(e -> {
            Dialog.info(
                    this,
                    "Fitur logout belum diimplementasikan."
            );
        });
        sidebar.add(logout);

        return sidebar;
    }

    // ==============================
    // MENU BUTTON
    // ==============================
    private void addMenuButton(JPanel sidebar, String name) {
        JButton button = createButton(
                name,
                name.equals("Dashboard")
        );

        button.addActionListener(e -> {
            cardLayout.show(contentPanel, name);
            pageTitle.setText(name);
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(7));
    }

    private JButton createButton(String text, boolean active) {
        JButton button = new JButton("   " + text);

        button.setFont(FONT_BOLD);
        button.setForeground(active ? TEXT : TEXT_SECONDARY);
        button.setBackground(active ? PRIMARY : SIDEBAR);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(13, 12, 13, 12));
        button.setMaximumSize(new Dimension(200, 46));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);

        return button;
    }

    // ==============================
    // MAIN CONTENT
    // ==============================
    private JPanel createMainContent() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BACKGROUND);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BACKGROUND);
        header.setBorder(new EmptyBorder(25, 30, 20, 30));

        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(FONT_TITLE);
        pageTitle.setForeground(TEXT);

        JLabel status = new JLabel("● System Ready");
        status.setFont(FONT_REGULAR);
        status.setForeground(SUCCESS);

        header.add(pageTitle, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND);

        contentPanel.add(createDashboard(), "Dashboard");
        contentPanel.add(createPlaceholder("Data"), "Data");
        contentPanel.add(createPlaceholder("Transaksi"), "Transaksi");
        contentPanel.add(createPlaceholder("Rekomendasi"), "Rekomendasi");
        contentPanel.add(createPlaceholder("Laporan"), "Laporan");

        main.add(header, BorderLayout.NORTH);
        main.add(contentPanel, BorderLayout.CENTER);

        return main;
    }

    // ==============================
    // DASHBOARD
    // ==============================
    private JPanel createDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(0, 20));
        dashboard.setBackground(BACKGROUND);
        dashboard.setBorder(new EmptyBorder(10, 30, 30, 30));

        JPanel metrics = new JPanel(new GridLayout(1, 4, 15, 0));
        metrics.setBackground(BACKGROUND);

        metrics.add(createCard("Total Charger", "24", "Unit charger"));
        metrics.add(createCard("Pengguna", "128", "Total pengguna"));
        metrics.add(createCard("Transaksi", "86", "Bulan ini"));
        metrics.add(createCard("Energi", "1.240", "kWh terpakai"));

        JPanel welcome = new JPanel();
        welcome.setBackground(SURFACE);
        welcome.setBorder(new EmptyBorder(25, 25, 25, 25));
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Welcome to SmartEV");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT);

        JLabel description = new JLabel(
                "Electric Vehicle Charging Management System"
        );
        description.setFont(FONT_MEDIUM);
        description.setForeground(TEXT_SECONDARY);

        welcome.add(title);
        welcome.add(Box.createVerticalStrut(12));
        welcome.add(description);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(SURFACE);
        bottom.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel activity = new JLabel("Recent Activity");
        activity.setFont(FONT_SUBTITLE);
        activity.setForeground(TEXT);

        JLabel info = new JLabel(
                "Belum ada aktivitas. Data transaksi akan ditampilkan di sini."
        );
        info.setFont(FONT_REGULAR);
        info.setForeground(TEXT_SECONDARY);

        bottom.add(activity, BorderLayout.NORTH);
        bottom.add(info, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setBackground(BACKGROUND);

        center.add(metrics, BorderLayout.NORTH);
        center.add(welcome, BorderLayout.CENTER);

        dashboard.add(center, BorderLayout.NORTH);
        dashboard.add(bottom, BorderLayout.CENTER);

        return dashboard;
    }

    // ==============================
    // DASHBOARD CARD
    // ==============================
    private JPanel createCard(
            String title,
            String value,
            String description
    ) {
        JPanel card = new JPanel();

        card.setBackground(SURFACE);
        card.setBorder(new EmptyBorder(20, 18, 20, 18));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_REGULAR.deriveFont(12f));
        titleLabel.setForeground(TEXT_SECONDARY);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font(FONT_NAME, Font.BOLD, 25));
        valueLabel.setForeground(TEXT);

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(FONT_REGULAR.deriveFont(11f));
        descLabel.setForeground(PRIMARY_LIGHT);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(descLabel);

        return card;
    }

    // ==============================
    // PLACEHOLDER PAGES
    // ==============================
    private JPanel createPlaceholder(String name) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);

        JLabel label = new JLabel(name + " - Coming Soon");
        label.setFont(FONT_TITLE);
        label.setForeground(TEXT_SECONDARY);

        panel.add(label);

        return panel;
    }

    // ==============================
    // MAIN METHOD
    // ==============================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getCrossPlatformLookAndFeelClassName()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

            new Main().setVisible(true);
        });
    }
}
