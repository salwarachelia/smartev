package com.smartev;

/** Layout dikelola NetBeans GUI Builder; perilaku berada di luar blok generated. */
public class DashboardPanel extends javax.swing.JPanel {
    private final com.smartev.service.ReportingService reports = new com.smartev.service.ReportingService();
    public DashboardPanel() { this(page -> { }); }

    public DashboardPanel(java.util.function.Consumer<String> navigate) {
        initComponents();
        setNavigation(navigate);
        refresh();
    }

    public void setNavigation(java.util.function.Consumer<String> navigate) {
        for (java.awt.event.ActionListener listener : allButton.getActionListeners()) allButton.removeActionListener(listener);
        for (java.awt.event.ActionListener listener : inspectButton.getActionListeners()) inspectButton.removeActionListener(listener);
        allButton.addActionListener(e -> navigate.accept("Transaksi"));
        inspectButton.addActionListener(e -> navigate.accept("Data"));
    }

    public void refresh() {
        new javax.swing.SwingWorker<com.smartev.model.DashboardSnapshot, Void>() {
            @Override protected com.smartev.model.DashboardSnapshot doInBackground() throws Exception { return reports.dashboard(); }
            @Override protected void done() {
                try { render(get()); }
                catch (Exception exception) { label4.setText("DATABASE TIDAK TERHUBUNG"); label3.setText("Dashboard belum dapat memuat data database."); }
            }
        }.execute();
    }

    private void render(com.smartev.model.DashboardSnapshot data) {
        long offline = data.chargerStatuses().getOrDefault("OFFLINE", 0L);
        long maintenance = data.chargerStatuses().getOrDefault("MAINTENANCE", 0L);
        label4.setText("DATABASE");
        label9.setText(String.valueOf(data.chargers())); label10.setText(data.locations() + " lokasi pengisian");
        label13.setText(String.valueOf(data.onlineChargers())); label14.setText(percent(data.onlineChargers(), data.chargers()) + "% dari jaringan");
        label17.setText(String.valueOf(data.completed().sessions())); label18.setText("Sesi berstatus COMPLETED");
        label21.setText(data.completed().energyKwh().stripTrailingZeros().toPlainString() + " kWh");
        label29.setText("Tujuh hari transaksi terakhir"); label34.setText("Energi (kWh), tujuh hari terakhir");
        chart30.setValues(values(data.sessionSeries())); chart35.setValues(values(data.energySeries()));
        label48.setText("Online  -  " + data.onlineChargers() + " unit"); label51.setText("Offline  -  " + offline + " unit"); label54.setText("Maintenance  -  " + maintenance + " unit");
        label56.setText(data.chargers() + " unit di " + data.locations() + " lokasi");
        progress49.setMaximum((int) Math.max(1, data.chargers())); progress49.setValue((int) data.onlineChargers());
        progress52.setMaximum((int) Math.max(1, data.chargers())); progress52.setValue((int) offline);
        progress55.setMaximum((int) Math.max(1, data.chargers())); progress55.setValue((int) maintenance);
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) table.getModel();
        model.setRowCount(0); for (Object[] row : data.recentTransactions()) model.addRow(row);
    }

    private static int[] values(java.util.List<Integer> source) {
        if (source.isEmpty()) return new int[] {0};
        int[] values = new int[source.size()]; for (int i = 0; i < values.length; i++) values[i] = source.get(i); return values;
    }

    private static long percent(long value, long total) { return total == 0 ? 0 : Math.round(value * 100.0 / total); }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        panel2 = new javax.swing.JPanel();
        label3 = new javax.swing.JLabel();
        label4 = new javax.swing.JLabel();
        panel5 = new javax.swing.JPanel();
        panel6 = new javax.swing.JPanel();
        panel7 = new com.smartev.Theme.RoundedPanel();
        label8 = new javax.swing.JLabel();
        label9 = new javax.swing.JLabel();
        label10 = new javax.swing.JLabel();
        panel11 = new com.smartev.Theme.RoundedPanel();
        label12 = new javax.swing.JLabel();
        label13 = new javax.swing.JLabel();
        label14 = new javax.swing.JLabel();
        panel15 = new com.smartev.Theme.RoundedPanel();
        label16 = new javax.swing.JLabel();
        label17 = new javax.swing.JLabel();
        label18 = new javax.swing.JLabel();
        panel19 = new com.smartev.Theme.RoundedPanel();
        label20 = new javax.swing.JLabel();
        label21 = new javax.swing.JLabel();
        label22 = new javax.swing.JLabel();
        panel23 = new javax.swing.JPanel();
        panel24 = new javax.swing.JPanel();
        panel25 = new javax.swing.JPanel();
        panel26 = new com.smartev.Theme.RoundedPanel();
        panel27 = new javax.swing.JPanel();
        label28 = new javax.swing.JLabel();
        label29 = new javax.swing.JLabel();
        chart30 = new com.smartev.Theme.Chart(false, 80, 142, 176, 68, 135, 188, 128);
        panel31 = new com.smartev.Theme.RoundedPanel();
        panel32 = new javax.swing.JPanel();
        label33 = new javax.swing.JLabel();
        label34 = new javax.swing.JLabel();
        chart35 = new com.smartev.Theme.Chart(true, 780, 1050, 820, 1400, 960, 1200, 950);
        panel36 = new com.smartev.Theme.RoundedPanel();
        panel37 = new javax.swing.JPanel();
        label38 = new javax.swing.JLabel();
        allButton = com.smartev.Theme.button("Lihat semua", false);
        scrollPane39 = com.smartev.Theme.scroll(null);
        table = com.smartev.Theme.table(new String[] {"ID", "Pengguna", "Lokasi", "Status"}, new Object[0][]);
        panel40 = new javax.swing.JPanel();
        panel41 = new com.smartev.Theme.RoundedPanel();
        label42 = new javax.swing.JLabel();
        label43 = new javax.swing.JLabel();
        inspectButton = com.smartev.Theme.button("Periksa charger", false);
        panel44 = new com.smartev.Theme.RoundedPanel();
        label45 = new javax.swing.JLabel();
        panel46 = new javax.swing.JPanel();
        panel47 = new javax.swing.JPanel();
        label48 = new javax.swing.JLabel();
        progress49 = new javax.swing.JProgressBar();
        panel50 = new javax.swing.JPanel();
        label51 = new javax.swing.JLabel();
        progress52 = new javax.swing.JProgressBar();
        panel53 = new javax.swing.JPanel();
        label54 = new javax.swing.JLabel();
        progress55 = new javax.swing.JProgressBar();
        label56 = new javax.swing.JLabel();

        setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        setForeground(new java.awt.Color(0, 0, 0));
        setBackground(new java.awt.Color(255, 255, 255));
        setOpaque(false);
        setLayout(new java.awt.BorderLayout());

        panel1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel1.setForeground(new java.awt.Color(0, 0, 0));
        panel1.setBackground(new java.awt.Color(255, 255, 255));
        panel1.setOpaque(false);
        panel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 26, 26, 26));
        panel1.setLayout(new java.awt.BorderLayout(0, 20));

        panel2.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel2.setForeground(new java.awt.Color(0, 0, 0));
        panel2.setBackground(new java.awt.Color(255, 255, 255));
        panel2.setOpaque(false);
        panel2.setLayout(new java.awt.BorderLayout(12, 0));

        label3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label3.setForeground(new java.awt.Color(92, 112, 130));
        label3.setBackground(new java.awt.Color(242, 242, 242));
        label3.setText("Pantau jaringan pengisian dan aktivitas operasional Anda.");
        panel2.add(label3, java.awt.BorderLayout.CENTER);

        label4.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        label4.setForeground(new java.awt.Color(35, 92, 126));
        label4.setBackground(new java.awt.Color(242, 242, 242));
        label4.setText("DATA DEMO");
        panel2.add(label4, java.awt.BorderLayout.EAST);

        panel1.add(panel2, java.awt.BorderLayout.NORTH);

        panel5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel5.setForeground(new java.awt.Color(0, 0, 0));
        panel5.setBackground(new java.awt.Color(255, 255, 255));
        panel5.setOpaque(false);
        panel5.setLayout(new java.awt.BorderLayout(0, 18));

        panel6.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel6.setForeground(new java.awt.Color(0, 0, 0));
        panel6.setBackground(new java.awt.Color(255, 255, 255));
        panel6.setOpaque(false);
        panel6.setLayout(new java.awt.GridLayout(1, 4, 14, 0));

        panel7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel7.setForeground(new java.awt.Color(0, 0, 0));
        panel7.setBackground(new java.awt.Color(255, 255, 255));
        panel7.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel7.setLayout(new java.awt.BorderLayout(0, 9));

        label8.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label8.setForeground(new java.awt.Color(92, 112, 130));
        label8.setBackground(new java.awt.Color(242, 242, 242));
        label8.setText("Total charger");
        panel7.add(label8, java.awt.BorderLayout.NORTH);

        label9.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label9.setForeground(new java.awt.Color(32, 52, 71));
        label9.setBackground(new java.awt.Color(242, 242, 242));
        label9.setText("6");
        panel7.add(label9, java.awt.BorderLayout.CENTER);

        label10.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label10.setForeground(new java.awt.Color(35, 92, 126));
        label10.setBackground(new java.awt.Color(242, 242, 242));
        label10.setText("3 lokasi pengisian");
        panel7.add(label10, java.awt.BorderLayout.SOUTH);

        panel6.add(panel7);

        panel11.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel11.setForeground(new java.awt.Color(0, 0, 0));
        panel11.setBackground(new java.awt.Color(255, 255, 255));
        panel11.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel11.setLayout(new java.awt.BorderLayout(0, 9));

        label12.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label12.setForeground(new java.awt.Color(92, 112, 130));
        label12.setBackground(new java.awt.Color(242, 242, 242));
        label12.setText("Charger online");
        panel11.add(label12, java.awt.BorderLayout.NORTH);

        label13.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label13.setForeground(new java.awt.Color(32, 52, 71));
        label13.setBackground(new java.awt.Color(242, 242, 242));
        label13.setText("4");
        panel11.add(label13, java.awt.BorderLayout.CENTER);

        label14.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label14.setForeground(new java.awt.Color(35, 92, 126));
        label14.setBackground(new java.awt.Color(242, 242, 242));
        label14.setText("67% dari jaringan");
        panel11.add(label14, java.awt.BorderLayout.SOUTH);

        panel6.add(panel11);

        panel15.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel15.setForeground(new java.awt.Color(0, 0, 0));
        panel15.setBackground(new java.awt.Color(255, 255, 255));
        panel15.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel15.setLayout(new java.awt.BorderLayout(0, 9));

        label16.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label16.setForeground(new java.awt.Color(92, 112, 130));
        label16.setBackground(new java.awt.Color(242, 242, 242));
        label16.setText("Sesi selesai");
        panel15.add(label16, java.awt.BorderLayout.NORTH);

        label17.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label17.setForeground(new java.awt.Color(32, 52, 71));
        label17.setBackground(new java.awt.Color(242, 242, 242));
        label17.setText("7");
        panel15.add(label17, java.awt.BorderLayout.CENTER);

        label18.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label18.setForeground(new java.awt.Color(35, 92, 126));
        label18.setBackground(new java.awt.Color(242, 242, 242));
        label18.setText("Dari 8 transaksi demo");
        panel15.add(label18, java.awt.BorderLayout.SOUTH);

        panel6.add(panel15);

        panel19.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel19.setForeground(new java.awt.Color(0, 0, 0));
        panel19.setBackground(new java.awt.Color(255, 255, 255));
        panel19.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel19.setLayout(new java.awt.BorderLayout(0, 9));

        label20.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label20.setForeground(new java.awt.Color(92, 112, 130));
        label20.setBackground(new java.awt.Color(242, 242, 242));
        label20.setText("Energi tersalurkan");
        panel19.add(label20, java.awt.BorderLayout.NORTH);

        label21.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label21.setForeground(new java.awt.Color(32, 52, 71));
        label21.setBackground(new java.awt.Color(242, 242, 242));
        label21.setText("168 kWh");
        panel19.add(label21, java.awt.BorderLayout.CENTER);

        label22.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label22.setForeground(new java.awt.Color(35, 92, 126));
        label22.setBackground(new java.awt.Color(242, 242, 242));
        label22.setText("Total sesi selesai");
        panel19.add(label22, java.awt.BorderLayout.SOUTH);

        panel6.add(panel19);

        panel5.add(panel6, java.awt.BorderLayout.NORTH);

        panel23.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel23.setForeground(new java.awt.Color(0, 0, 0));
        panel23.setBackground(new java.awt.Color(255, 255, 255));
        panel23.setOpaque(false);
        panel23.setLayout(new java.awt.BorderLayout(18, 0));

        panel24.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel24.setForeground(new java.awt.Color(0, 0, 0));
        panel24.setBackground(new java.awt.Color(255, 255, 255));
        panel24.setOpaque(false);
        panel24.setLayout(new java.awt.BorderLayout(0, 18));

        panel25.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel25.setForeground(new java.awt.Color(0, 0, 0));
        panel25.setBackground(new java.awt.Color(255, 255, 255));
        panel25.setOpaque(false);
        panel25.setLayout(new java.awt.GridLayout(1, 2, 16, 0));

        panel26.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel26.setForeground(new java.awt.Color(0, 0, 0));
        panel26.setBackground(new java.awt.Color(255, 255, 255));
        panel26.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        panel27.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel27.setForeground(new java.awt.Color(0, 0, 0));
        panel27.setBackground(new java.awt.Color(255, 255, 255));
        panel27.setOpaque(false);
        panel27.setLayout(new java.awt.BorderLayout());

        label28.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label28.setForeground(new java.awt.Color(32, 52, 71));
        label28.setBackground(new java.awt.Color(242, 242, 242));
        label28.setText("Tren sesi pengisian");
        panel27.add(label28, java.awt.BorderLayout.NORTH);

        label29.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label29.setForeground(new java.awt.Color(92, 112, 130));
        label29.setBackground(new java.awt.Color(242, 242, 242));
        label29.setText("Sesi / minggu contoh");
        panel27.add(label29, java.awt.BorderLayout.SOUTH);

        panel26.add(panel27, java.awt.BorderLayout.NORTH);

        chart30.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chart30.setForeground(new java.awt.Color(0, 0, 0));
        chart30.setBackground(new java.awt.Color(255, 255, 255));
        panel26.add(chart30, java.awt.BorderLayout.CENTER);

        panel25.add(panel26);

        panel31.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel31.setForeground(new java.awt.Color(0, 0, 0));
        panel31.setBackground(new java.awt.Color(255, 255, 255));
        panel31.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        panel32.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel32.setForeground(new java.awt.Color(0, 0, 0));
        panel32.setBackground(new java.awt.Color(255, 255, 255));
        panel32.setOpaque(false);
        panel32.setLayout(new java.awt.BorderLayout());

        label33.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label33.setForeground(new java.awt.Color(32, 52, 71));
        label33.setBackground(new java.awt.Color(242, 242, 242));
        label33.setText("Konsumsi energi");
        panel32.add(label33, java.awt.BorderLayout.NORTH);

        label34.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label34.setForeground(new java.awt.Color(92, 112, 130));
        label34.setBackground(new java.awt.Color(242, 242, 242));
        label34.setText("kWh / minggu contoh");
        panel32.add(label34, java.awt.BorderLayout.SOUTH);

        panel31.add(panel32, java.awt.BorderLayout.NORTH);

        chart35.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chart35.setForeground(new java.awt.Color(0, 0, 0));
        chart35.setBackground(new java.awt.Color(255, 255, 255));
        panel31.add(chart35, java.awt.BorderLayout.CENTER);

        panel25.add(panel31);

        panel24.add(panel25, java.awt.BorderLayout.NORTH);

        panel36.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel36.setForeground(new java.awt.Color(0, 0, 0));
        panel36.setBackground(new java.awt.Color(255, 255, 255));
        panel36.setPreferredSize(new java.awt.Dimension(600, 285));
        panel36.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        panel37.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel37.setForeground(new java.awt.Color(0, 0, 0));
        panel37.setBackground(new java.awt.Color(255, 255, 255));
        panel37.setOpaque(false);
        panel37.setLayout(new java.awt.BorderLayout(10, 0));

        label38.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label38.setForeground(new java.awt.Color(32, 52, 71));
        label38.setBackground(new java.awt.Color(242, 242, 242));
        label38.setText("Transaksi terbaru");
        panel37.add(label38, java.awt.BorderLayout.WEST);

        allButton.setBackground(new java.awt.Color(241, 246, 250));
        allButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        allButton.setForeground(new java.awt.Color(32, 52, 71));
        allButton.setText("Lihat semua");
        allButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel37.add(allButton, java.awt.BorderLayout.EAST);

        panel36.add(panel37, java.awt.BorderLayout.NORTH);

        scrollPane39.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollPane39.setForeground(new java.awt.Color(0, 0, 0));
        scrollPane39.setBackground(new java.awt.Color(245, 245, 245));
        scrollPane39.setOpaque(true);
        scrollPane39.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        table.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table.setForeground(new java.awt.Color(32, 52, 71));
        table.setBackground(new java.awt.Color(255, 255, 255));
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TRX-008", "Rina Putri", "Jakarta Pusat", "Berlangsung"},
                {"TRX-007", "Budi Santoso", "Bandung", "Selesai"},
                {"TRX-006", "Andi Wijaya", "Surabaya", "Selesai"},
                {"TRX-005", "Siti Aminah", "Jakarta Pusat", "Selesai"}
            },
            new String [] {
                "ID", "Pengguna", "Lokasi", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane39.setViewportView(table);

        panel36.add(scrollPane39, java.awt.BorderLayout.CENTER);

        panel24.add(panel36, java.awt.BorderLayout.CENTER);

        panel23.add(panel24, java.awt.BorderLayout.CENTER);

        panel40.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel40.setForeground(new java.awt.Color(0, 0, 0));
        panel40.setBackground(new java.awt.Color(255, 255, 255));
        panel40.setPreferredSize(new java.awt.Dimension(250, 0));
        panel40.setOpaque(false);
        panel40.setLayout(new java.awt.GridLayout(2, 1, 0, 18));

        panel41.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel41.setForeground(new java.awt.Color(0, 0, 0));
        panel41.setBackground(new java.awt.Color(255, 255, 255));
        panel41.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        label42.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label42.setForeground(new java.awt.Color(32, 52, 71));
        label42.setBackground(new java.awt.Color(242, 242, 242));
        label42.setText("Notifikasi");
        panel41.add(label42, java.awt.BorderLayout.NORTH);

        label43.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label43.setForeground(new java.awt.Color(92, 112, 130));
        label43.setBackground(new java.awt.Color(242, 242, 242));
        label43.setText("<html><b>Charger offline</b><br>CHG-06 · Surabaya<br><br><b>Maintenance terjadwal</b><br>CHG-04 · Jakarta Pusat<br><br><b>Sesi aktif</b><br>TRX-008 · Rina Putri</html>");
        panel41.add(label43, java.awt.BorderLayout.CENTER);

        inspectButton.setBackground(new java.awt.Color(241, 246, 250));
        inspectButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        inspectButton.setForeground(new java.awt.Color(32, 52, 71));
        inspectButton.setText("Periksa charger");
        inspectButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel41.add(inspectButton, java.awt.BorderLayout.SOUTH);

        panel40.add(panel41);

        panel44.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel44.setForeground(new java.awt.Color(0, 0, 0));
        panel44.setBackground(new java.awt.Color(255, 255, 255));
        panel44.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        label45.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label45.setForeground(new java.awt.Color(32, 52, 71));
        label45.setBackground(new java.awt.Color(242, 242, 242));
        label45.setText("Status charger");
        panel44.add(label45, java.awt.BorderLayout.NORTH);

        panel46.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel46.setForeground(new java.awt.Color(0, 0, 0));
        panel46.setBackground(new java.awt.Color(255, 255, 255));
        panel46.setOpaque(false);
        panel46.setLayout(new java.awt.GridLayout(3, 1, 0, 14));

        panel47.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel47.setForeground(new java.awt.Color(0, 0, 0));
        panel47.setBackground(new java.awt.Color(255, 255, 255));
        panel47.setOpaque(false);
        panel47.setLayout(new java.awt.BorderLayout(0, 7));

        label48.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label48.setForeground(new java.awt.Color(22, 129, 100));
        label48.setBackground(new java.awt.Color(242, 242, 242));
        label48.setText("Online  ·  4 unit");
        panel47.add(label48, java.awt.BorderLayout.NORTH);

        progress49.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        progress49.setForeground(new java.awt.Color(22, 129, 100));
        progress49.setBackground(new java.awt.Color(241, 246, 250));
        progress49.setPreferredSize(new java.awt.Dimension(180, 7));
        progress49.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        progress49.setMaximum(6);
        progress49.setValue(4);
        progress49.setBorderPainted(false);
        panel47.add(progress49, java.awt.BorderLayout.CENTER);

        panel46.add(panel47);

        panel50.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel50.setForeground(new java.awt.Color(0, 0, 0));
        panel50.setBackground(new java.awt.Color(255, 255, 255));
        panel50.setOpaque(false);
        panel50.setLayout(new java.awt.BorderLayout(0, 7));

        label51.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label51.setForeground(new java.awt.Color(189, 64, 83));
        label51.setBackground(new java.awt.Color(242, 242, 242));
        label51.setText("Offline  ·  1 unit");
        panel50.add(label51, java.awt.BorderLayout.NORTH);

        progress52.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        progress52.setForeground(new java.awt.Color(189, 64, 83));
        progress52.setBackground(new java.awt.Color(241, 246, 250));
        progress52.setPreferredSize(new java.awt.Dimension(180, 7));
        progress52.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        progress52.setMaximum(6);
        progress52.setValue(1);
        progress52.setBorderPainted(false);
        panel50.add(progress52, java.awt.BorderLayout.CENTER);

        panel46.add(panel50);

        panel53.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel53.setForeground(new java.awt.Color(0, 0, 0));
        panel53.setBackground(new java.awt.Color(255, 255, 255));
        panel53.setOpaque(false);
        panel53.setLayout(new java.awt.BorderLayout(0, 7));

        label54.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label54.setForeground(new java.awt.Color(149, 97, 0));
        label54.setBackground(new java.awt.Color(242, 242, 242));
        label54.setText("Maintenance  ·  1 unit");
        panel53.add(label54, java.awt.BorderLayout.NORTH);

        progress55.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        progress55.setForeground(new java.awt.Color(149, 97, 0));
        progress55.setBackground(new java.awt.Color(241, 246, 250));
        progress55.setPreferredSize(new java.awt.Dimension(180, 7));
        progress55.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        progress55.setMaximum(6);
        progress55.setValue(1);
        progress55.setBorderPainted(false);
        panel53.add(progress55, java.awt.BorderLayout.CENTER);

        panel46.add(panel53);

        panel44.add(panel46, java.awt.BorderLayout.CENTER);

        label56.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label56.setForeground(new java.awt.Color(92, 112, 130));
        label56.setBackground(new java.awt.Color(242, 242, 242));
        label56.setText("6 unit di 3 lokasi demo");
        panel44.add(label56, java.awt.BorderLayout.SOUTH);

        panel40.add(panel44);

        panel23.add(panel40, java.awt.BorderLayout.EAST);

        panel5.add(panel23, java.awt.BorderLayout.CENTER);

        panel1.add(panel5, java.awt.BorderLayout.CENTER);

        add(panel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton allButton;
    private com.smartev.Theme.Chart chart30;
    private com.smartev.Theme.Chart chart35;
    private javax.swing.JButton inspectButton;
    private javax.swing.JLabel label10;
    private javax.swing.JLabel label12;
    private javax.swing.JLabel label13;
    private javax.swing.JLabel label14;
    private javax.swing.JLabel label16;
    private javax.swing.JLabel label17;
    private javax.swing.JLabel label18;
    private javax.swing.JLabel label20;
    private javax.swing.JLabel label21;
    private javax.swing.JLabel label22;
    private javax.swing.JLabel label28;
    private javax.swing.JLabel label29;
    private javax.swing.JLabel label3;
    private javax.swing.JLabel label33;
    private javax.swing.JLabel label34;
    private javax.swing.JLabel label38;
    private javax.swing.JLabel label4;
    private javax.swing.JLabel label42;
    private javax.swing.JLabel label43;
    private javax.swing.JLabel label45;
    private javax.swing.JLabel label48;
    private javax.swing.JLabel label51;
    private javax.swing.JLabel label54;
    private javax.swing.JLabel label56;
    private javax.swing.JLabel label8;
    private javax.swing.JLabel label9;
    private javax.swing.JPanel panel1;
    private com.smartev.Theme.RoundedPanel panel11;
    private com.smartev.Theme.RoundedPanel panel15;
    private com.smartev.Theme.RoundedPanel panel19;
    private javax.swing.JPanel panel2;
    private javax.swing.JPanel panel23;
    private javax.swing.JPanel panel24;
    private javax.swing.JPanel panel25;
    private com.smartev.Theme.RoundedPanel panel26;
    private javax.swing.JPanel panel27;
    private com.smartev.Theme.RoundedPanel panel31;
    private javax.swing.JPanel panel32;
    private com.smartev.Theme.RoundedPanel panel36;
    private javax.swing.JPanel panel37;
    private javax.swing.JPanel panel40;
    private com.smartev.Theme.RoundedPanel panel41;
    private com.smartev.Theme.RoundedPanel panel44;
    private javax.swing.JPanel panel46;
    private javax.swing.JPanel panel47;
    private javax.swing.JPanel panel5;
    private javax.swing.JPanel panel50;
    private javax.swing.JPanel panel53;
    private javax.swing.JPanel panel6;
    private com.smartev.Theme.RoundedPanel panel7;
    private javax.swing.JProgressBar progress49;
    private javax.swing.JProgressBar progress52;
    private javax.swing.JProgressBar progress55;
    private javax.swing.JScrollPane scrollPane39;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
