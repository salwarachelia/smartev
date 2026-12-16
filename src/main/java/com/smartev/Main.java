package com.smartev;

import com.smartev.service.Session;

/** Layout dikelola NetBeans GUI Builder; perilaku berada di luar blok generated. */
public class Main extends javax.swing.JFrame {
    private final java.util.Map<String, javax.swing.JButton> navigation = new java.util.LinkedHashMap<>();

    public Main() {
        initComponents();
        setSize(1440, 900);
        dateLabel.setText(Theme.today());
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BACKGROUND);
        navigation.put("Dashboard", dashboardButton);
        navigation.put("Data", dataButton);
        navigation.put("Transaksi", transaksiButton);
        navigation.put("Rekomendasi", rekomendasiButton);
        navigation.put("Laporan", laporanButton);
        if (Session.current() != null) {
            label15.setText(Session.current().getFullName());
            label16.setText(Session.current().getRole() + " • database");
            label24.setText(Session.current().getRole());
        }
        navigation.forEach((page, button) -> button.addActionListener(e -> navigate(page)));
        notificationsButton.addActionListener(e -> Dialog.info(this,
                "Notifikasi demo<br><br>CHG-06 offline di Surabaya.<br>CHG-04 dalam maintenance.<br>TRX-008 sedang berlangsung."));
        logoutButton.addActionListener(e -> {
            if (Dialog.confirm(this, "Keluar dari ruang kerja demo?")) {
                Session.clear();
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        dashboardPanel.setNavigation(this::navigate);
        navigate("Dashboard");
    }

    public void navigate(String page) {
        if (!navigation.containsKey(page)) throw new IllegalArgumentException("Menu tidak dikenal: " + page);
        ((java.awt.CardLayout) panel25.getLayout()).show(panel25, page);
        pageTitle.setText(page);
        if ("Dashboard".equals(page)) dashboardPanel.refresh();
        if ("Laporan".equals(page)) laporanPanel.refresh();
        navigation.forEach((name, button) -> {
            boolean active = name.equals(page);
            button.setBackground(active ? Theme.PRIMARY : Theme.SURFACE);
            button.setForeground(active ? Theme.PRIMARY_DARK : Theme.TEXT_SECONDARY);
            button.getAccessibleContext().setAccessibleDescription(active ? "Menu aktif" : "Buka " + name);
        });
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            Theme.install();
            new LoginFrame().setVisible(true);
        });
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        label2 = new javax.swing.JLabel();
        spacer3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 5), new java.awt.Dimension(0, 5), new java.awt.Dimension(32767, 5));
        label4 = new javax.swing.JLabel();
        spacer5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 42), new java.awt.Dimension(0, 42), new java.awt.Dimension(32767, 42));
        label6 = new javax.swing.JLabel();
        spacer7 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 15), new java.awt.Dimension(32767, 15));
        dashboardButton = com.smartev.Theme.button("Dashboard", true);
        spacer8 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 8), new java.awt.Dimension(0, 8), new java.awt.Dimension(32767, 8));
        dataButton = com.smartev.Theme.button("Data", false);
        spacer9 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 8), new java.awt.Dimension(0, 8), new java.awt.Dimension(32767, 8));
        transaksiButton = com.smartev.Theme.button("Transaksi", false);
        spacer10 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 8), new java.awt.Dimension(0, 8), new java.awt.Dimension(32767, 8));
        rekomendasiButton = com.smartev.Theme.button("Rekomendasi", false);
        spacer11 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 8), new java.awt.Dimension(0, 8), new java.awt.Dimension(32767, 8));
        laporanButton = com.smartev.Theme.button("Laporan", false);
        spacer12 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 8), new java.awt.Dimension(0, 8), new java.awt.Dimension(32767, 8));
        spacer13 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 32767));
        label14 = new javax.swing.JLabel();
        label15 = new javax.swing.JLabel();
        label16 = new javax.swing.JLabel();
        spacer17 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 16), new java.awt.Dimension(0, 16), new java.awt.Dimension(32767, 16));
        logoutButton = com.smartev.Theme.button("Logout", false);
        panel18 = new javax.swing.JPanel();
        panel19 = new javax.swing.JPanel();
        panel20 = new javax.swing.JPanel();
        pageTitle = new javax.swing.JLabel();
        label21 = new javax.swing.JLabel();
        panel22 = new javax.swing.JPanel();
        dateLabel = new javax.swing.JLabel();
        notificationsButton = com.smartev.Theme.button("Notifikasi (3)", false);
        label24 = new javax.swing.JLabel();
        panel25 = new javax.swing.JPanel();
        scrollPane26 = com.smartev.Theme.scroll(null);
        dashboardPanel = new com.smartev.DashboardPanel();
        dataPanel = new com.smartev.DataPanel();
        transaksiPanel = new com.smartev.TransaksiPanel();
        scrollPane30 = com.smartev.Theme.scroll(null);
        rekomendasiPanel = new com.smartev.RekomendasiPanel();
        scrollPane32 = com.smartev.Theme.scroll(null);
        laporanPanel = new com.smartev.LaporanPanel();

        setTitle("SmartEV — EV Charging Management");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1100, 720));

        panel1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel1.setForeground(new java.awt.Color(0, 0, 0));
        panel1.setBackground(new java.awt.Color(255, 255, 255));
        panel1.setPreferredSize(new java.awt.Dimension(218, 0));
        panel1.setAlignmentX(0.0F);
        panel1.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(227, 235, 242)), javax.swing.BorderFactory.createEmptyBorder(30, 18, 22, 18)));
        panel1.setLayout(new javax.swing.BoxLayout(panel1, javax.swing.BoxLayout.Y_AXIS));

        label2.setFont(new java.awt.Font("Segoe UI", 1, 29)); // NOI18N
        label2.setForeground(new java.awt.Color(35, 92, 126));
        label2.setBackground(new java.awt.Color(242, 242, 242));
        label2.setText("SmartEV");
        panel1.add(label2);

        spacer3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer3.setForeground(new java.awt.Color(0, 0, 0));
        spacer3.setBackground(new java.awt.Color(255, 255, 255));
        spacer3.setPreferredSize(new java.awt.Dimension(0, 5));
        spacer3.setMinimumSize(new java.awt.Dimension(0, 5));
        spacer3.setMaximumSize(new java.awt.Dimension(32767, 5));
        panel1.add(spacer3);

        label4.setFont(new java.awt.Font("Segoe UI", 1, 9)); // NOI18N
        label4.setForeground(new java.awt.Color(92, 112, 130));
        label4.setBackground(new java.awt.Color(242, 242, 242));
        label4.setText("CHARGE. CONNECT. GO.");
        panel1.add(label4);

        spacer5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer5.setForeground(new java.awt.Color(0, 0, 0));
        spacer5.setBackground(new java.awt.Color(255, 255, 255));
        spacer5.setPreferredSize(new java.awt.Dimension(0, 42));
        spacer5.setMinimumSize(new java.awt.Dimension(0, 42));
        spacer5.setMaximumSize(new java.awt.Dimension(32767, 42));
        panel1.add(spacer5);

        label6.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        label6.setForeground(new java.awt.Color(92, 112, 130));
        label6.setBackground(new java.awt.Color(242, 242, 242));
        label6.setText("WORKSPACE");
        panel1.add(label6);

        spacer7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer7.setForeground(new java.awt.Color(0, 0, 0));
        spacer7.setBackground(new java.awt.Color(255, 255, 255));
        spacer7.setPreferredSize(new java.awt.Dimension(0, 15));
        spacer7.setMinimumSize(new java.awt.Dimension(0, 15));
        spacer7.setMaximumSize(new java.awt.Dimension(32767, 15));
        panel1.add(spacer7);

        dashboardButton.setBackground(new java.awt.Color(138, 207, 248));
        dashboardButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        dashboardButton.setForeground(new java.awt.Color(35, 92, 126));
        dashboardButton.setText("Dashboard");
        dashboardButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        dashboardButton.setMargin(new java.awt.Insets(12, 18, 12, 10));
        dashboardButton.setMaximumSize(new java.awt.Dimension(2147483647, 46));
        dashboardButton.putClientProperty("FlatLaf.style", java.util.Map.of("borderWidth", 0f, "hoverBackground", com.smartev.Theme.PRIMARY_LIGHT, "pressedBackground", com.smartev.Theme.PRIMARY));
        panel1.add(dashboardButton);

        spacer8.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer8.setForeground(new java.awt.Color(0, 0, 0));
        spacer8.setBackground(new java.awt.Color(255, 255, 255));
        spacer8.setPreferredSize(new java.awt.Dimension(0, 8));
        spacer8.setMinimumSize(new java.awt.Dimension(0, 8));
        spacer8.setMaximumSize(new java.awt.Dimension(32767, 8));
        panel1.add(spacer8);

        dataButton.setBackground(new java.awt.Color(255, 255, 255));
        dataButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        dataButton.setForeground(new java.awt.Color(92, 112, 130));
        dataButton.setText("Data");
        dataButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        dataButton.setMargin(new java.awt.Insets(12, 18, 12, 10));
        dataButton.setMaximumSize(new java.awt.Dimension(2147483647, 46));
        dataButton.putClientProperty("FlatLaf.style", java.util.Map.of("borderWidth", 0f, "hoverBackground", com.smartev.Theme.PRIMARY_LIGHT, "pressedBackground", com.smartev.Theme.PRIMARY));
        panel1.add(dataButton);

        spacer9.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer9.setForeground(new java.awt.Color(0, 0, 0));
        spacer9.setBackground(new java.awt.Color(255, 255, 255));
        spacer9.setPreferredSize(new java.awt.Dimension(0, 8));
        spacer9.setMinimumSize(new java.awt.Dimension(0, 8));
        spacer9.setMaximumSize(new java.awt.Dimension(32767, 8));
        panel1.add(spacer9);

        transaksiButton.setBackground(new java.awt.Color(255, 255, 255));
        transaksiButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        transaksiButton.setForeground(new java.awt.Color(92, 112, 130));
        transaksiButton.setText("Transaksi");
        transaksiButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        transaksiButton.setMargin(new java.awt.Insets(12, 18, 12, 10));
        transaksiButton.setMaximumSize(new java.awt.Dimension(2147483647, 46));
        transaksiButton.putClientProperty("FlatLaf.style", java.util.Map.of("borderWidth", 0f, "hoverBackground", com.smartev.Theme.PRIMARY_LIGHT, "pressedBackground", com.smartev.Theme.PRIMARY));
        panel1.add(transaksiButton);

        spacer10.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer10.setForeground(new java.awt.Color(0, 0, 0));
        spacer10.setBackground(new java.awt.Color(255, 255, 255));
        spacer10.setPreferredSize(new java.awt.Dimension(0, 8));
        spacer10.setMinimumSize(new java.awt.Dimension(0, 8));
        spacer10.setMaximumSize(new java.awt.Dimension(32767, 8));
        panel1.add(spacer10);

        rekomendasiButton.setBackground(new java.awt.Color(255, 255, 255));
        rekomendasiButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        rekomendasiButton.setForeground(new java.awt.Color(92, 112, 130));
        rekomendasiButton.setText("Rekomendasi");
        rekomendasiButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        rekomendasiButton.setMargin(new java.awt.Insets(12, 18, 12, 10));
        rekomendasiButton.setMaximumSize(new java.awt.Dimension(2147483647, 46));
        rekomendasiButton.putClientProperty("FlatLaf.style", java.util.Map.of("borderWidth", 0f, "hoverBackground", com.smartev.Theme.PRIMARY_LIGHT, "pressedBackground", com.smartev.Theme.PRIMARY));
        panel1.add(rekomendasiButton);

        spacer11.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer11.setForeground(new java.awt.Color(0, 0, 0));
        spacer11.setBackground(new java.awt.Color(255, 255, 255));
        spacer11.setPreferredSize(new java.awt.Dimension(0, 8));
        spacer11.setMinimumSize(new java.awt.Dimension(0, 8));
        spacer11.setMaximumSize(new java.awt.Dimension(32767, 8));
        panel1.add(spacer11);

        laporanButton.setBackground(new java.awt.Color(255, 255, 255));
        laporanButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        laporanButton.setForeground(new java.awt.Color(92, 112, 130));
        laporanButton.setText("Laporan");
        laporanButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        laporanButton.setMargin(new java.awt.Insets(12, 18, 12, 10));
        laporanButton.setMaximumSize(new java.awt.Dimension(2147483647, 46));
        laporanButton.putClientProperty("FlatLaf.style", java.util.Map.of("borderWidth", 0f, "hoverBackground", com.smartev.Theme.PRIMARY_LIGHT, "pressedBackground", com.smartev.Theme.PRIMARY));
        panel1.add(laporanButton);

        spacer12.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer12.setForeground(new java.awt.Color(0, 0, 0));
        spacer12.setBackground(new java.awt.Color(255, 255, 255));
        spacer12.setPreferredSize(new java.awt.Dimension(0, 8));
        spacer12.setMinimumSize(new java.awt.Dimension(0, 8));
        spacer12.setMaximumSize(new java.awt.Dimension(32767, 8));
        panel1.add(spacer12);

        spacer13.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer13.setForeground(new java.awt.Color(0, 0, 0));
        spacer13.setBackground(new java.awt.Color(255, 255, 255));
        spacer13.setMaximumSize(new java.awt.Dimension(0, 32767));
        panel1.add(spacer13);

        label14.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label14.setForeground(new java.awt.Color(92, 112, 130));
        label14.setBackground(new java.awt.Color(242, 242, 242));
        label14.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 10, 25, 0));
        label14.setText("<html><b>Ruang kerja demo</b><br><br>Kelola pengisian kendaraan<br>listrik dalam satu tempat.</html>");
        panel1.add(label14);

        label15.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        label15.setForeground(new java.awt.Color(32, 52, 71));
        label15.setBackground(new java.awt.Color(242, 242, 242));
        label15.setText("Administrator");
        panel1.add(label15);

        label16.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        label16.setForeground(new java.awt.Color(92, 112, 130));
        label16.setBackground(new java.awt.Color(242, 242, 242));
        label16.setText("Akses demo • tanpa database");
        panel1.add(label16);

        spacer17.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer17.setForeground(new java.awt.Color(0, 0, 0));
        spacer17.setBackground(new java.awt.Color(255, 255, 255));
        spacer17.setPreferredSize(new java.awt.Dimension(0, 16));
        spacer17.setMinimumSize(new java.awt.Dimension(0, 16));
        spacer17.setMaximumSize(new java.awt.Dimension(32767, 16));
        panel1.add(spacer17);

        logoutButton.setBackground(new java.awt.Color(241, 246, 250));
        logoutButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        logoutButton.setForeground(new java.awt.Color(32, 52, 71));
        logoutButton.setText("Logout");
        logoutButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        logoutButton.setMaximumSize(new java.awt.Dimension(2147483647, 40));
        panel1.add(logoutButton);

        getContentPane().add(panel1, java.awt.BorderLayout.WEST);

        panel18.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel18.setForeground(new java.awt.Color(0, 0, 0));
        panel18.setBackground(new java.awt.Color(255, 255, 255));
        panel18.setOpaque(false);
        panel18.setLayout(new java.awt.BorderLayout());

        panel19.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel19.setForeground(new java.awt.Color(0, 0, 0));
        panel19.setBackground(new java.awt.Color(255, 255, 255));
        panel19.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(227, 235, 242)), javax.swing.BorderFactory.createEmptyBorder(22, 26, 20, 26)));
        panel19.setLayout(new java.awt.BorderLayout(20, 0));

        panel20.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel20.setForeground(new java.awt.Color(0, 0, 0));
        panel20.setBackground(new java.awt.Color(255, 255, 255));
        panel20.setOpaque(false);
        panel20.setLayout(new java.awt.GridLayout(2, 1, 0, 5));

        pageTitle.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        pageTitle.setForeground(new java.awt.Color(32, 52, 71));
        pageTitle.setBackground(new java.awt.Color(242, 242, 242));
        pageTitle.setText("Dashboard");
        panel20.add(pageTitle);

        label21.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label21.setForeground(new java.awt.Color(92, 112, 130));
        label21.setBackground(new java.awt.Color(242, 242, 242));
        label21.setText("Selamat datang kembali, Admin!");
        panel20.add(label21);

        panel19.add(panel20, java.awt.BorderLayout.WEST);

        panel22.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel22.setForeground(new java.awt.Color(0, 0, 0));
        panel22.setBackground(new java.awt.Color(255, 255, 255));
        panel22.setOpaque(false);
        panel22.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 18, 6));

        dateLabel.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        dateLabel.setForeground(new java.awt.Color(92, 112, 130));
        dateLabel.setBackground(new java.awt.Color(242, 242, 242));
        dateLabel.setText("16 Des 2026");
        panel22.add(dateLabel);

        notificationsButton.setBackground(new java.awt.Color(241, 246, 250));
        notificationsButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        notificationsButton.setForeground(new java.awt.Color(32, 52, 71));
        notificationsButton.setText("Notifikasi (3)");
        notificationsButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel22.add(notificationsButton);

        label24.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        label24.setForeground(new java.awt.Color(35, 92, 126));
        label24.setBackground(new java.awt.Color(242, 242, 242));
        label24.setText("Admin / Demo");
        panel22.add(label24);

        panel19.add(panel22, java.awt.BorderLayout.EAST);

        panel18.add(panel19, java.awt.BorderLayout.NORTH);

        panel25.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel25.setForeground(new java.awt.Color(0, 0, 0));
        panel25.setBackground(new java.awt.Color(255, 255, 255));
        panel25.setOpaque(false);
        panel25.setLayout(new java.awt.CardLayout());

        scrollPane26.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollPane26.setForeground(new java.awt.Color(0, 0, 0));
        scrollPane26.setBackground(new java.awt.Color(245, 245, 245));
        scrollPane26.setOpaque(true);
        scrollPane26.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        scrollPane26.setViewportView(dashboardPanel);

        panel25.add(scrollPane26, "Dashboard");
        panel25.add(dataPanel, "Data");
        panel25.add(transaksiPanel, "Transaksi");

        scrollPane30.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollPane30.setForeground(new java.awt.Color(0, 0, 0));
        scrollPane30.setBackground(new java.awt.Color(245, 245, 245));
        scrollPane30.setOpaque(true);
        scrollPane30.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        scrollPane30.setViewportView(rekomendasiPanel);

        panel25.add(scrollPane30, "Rekomendasi");

        scrollPane32.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollPane32.setForeground(new java.awt.Color(0, 0, 0));
        scrollPane32.setBackground(new java.awt.Color(245, 245, 245));
        scrollPane32.setOpaque(true);
        scrollPane32.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        scrollPane32.setViewportView(laporanPanel);

        panel25.add(scrollPane32, "Laporan");

        panel18.add(panel25, java.awt.BorderLayout.CENTER);

        getContentPane().add(panel18, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboardButton;
    private com.smartev.DashboardPanel dashboardPanel;
    private javax.swing.JButton dataButton;
    private com.smartev.DataPanel dataPanel;
    private javax.swing.JLabel dateLabel;
    private javax.swing.JLabel label14;
    private javax.swing.JLabel label15;
    private javax.swing.JLabel label16;
    private javax.swing.JLabel label2;
    private javax.swing.JLabel label21;
    private javax.swing.JLabel label24;
    private javax.swing.JLabel label4;
    private javax.swing.JLabel label6;
    private javax.swing.JButton laporanButton;
    private com.smartev.LaporanPanel laporanPanel;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton notificationsButton;
    private javax.swing.JLabel pageTitle;
    private javax.swing.JPanel panel1;
    private javax.swing.JPanel panel18;
    private javax.swing.JPanel panel19;
    private javax.swing.JPanel panel20;
    private javax.swing.JPanel panel22;
    private javax.swing.JPanel panel25;
    private javax.swing.JButton rekomendasiButton;
    private com.smartev.RekomendasiPanel rekomendasiPanel;
    private javax.swing.JScrollPane scrollPane26;
    private javax.swing.JScrollPane scrollPane30;
    private javax.swing.JScrollPane scrollPane32;
    private javax.swing.Box.Filler spacer10;
    private javax.swing.Box.Filler spacer11;
    private javax.swing.Box.Filler spacer12;
    private javax.swing.Box.Filler spacer13;
    private javax.swing.Box.Filler spacer17;
    private javax.swing.Box.Filler spacer3;
    private javax.swing.Box.Filler spacer5;
    private javax.swing.Box.Filler spacer7;
    private javax.swing.Box.Filler spacer8;
    private javax.swing.Box.Filler spacer9;
    private javax.swing.JButton transaksiButton;
    private com.smartev.TransaksiPanel transaksiPanel;
    // End of variables declaration//GEN-END:variables
}
