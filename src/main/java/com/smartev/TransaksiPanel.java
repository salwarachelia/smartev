package com.smartev;

/** Layout dikelola NetBeans GUI Builder; perilaku berada di luar blok generated. */
public class TransaksiPanel extends javax.swing.JPanel {
    private final com.smartev.dao.TransactionDao transactions = new com.smartev.dao.TransactionDao();
    private final com.smartev.service.ReservationService reservations = new com.smartev.service.ReservationService();
    public TransaksiPanel() {
        initComponents();
        Theme.filter(table, searchField, statusCombo, 5);
        detailButton.addActionListener(e -> Theme.detail(this, table));
        exportButton.addActionListener(e -> Theme.export(this, table));
        reserveButton.addActionListener(e -> reserve());
        loadHistory();
    }
    private void reserve() {
        ReservationDialog dialog = new ReservationDialog(javax.swing.SwingUtilities.getWindowAncestor(this));
        if (!dialog.showDialog()) return;
        if (!Dialog.confirm(this, "Simpan reservasi dan kunci charger bila sesi dimulai sekarang?")) return;
        new javax.swing.SwingWorker<com.smartev.model.ReservationResult, Void>() {
            @Override protected com.smartev.model.ReservationResult doInBackground() throws Exception { return reservations.reserve(dialog.request()); }
            @Override protected void done() { try { com.smartev.model.ReservationResult result=get(); Dialog.success(TransaksiPanel.this, "Reservasi " + result.transactionId() + " tersimpan. Biaya Rp" + result.totalAmount()); loadHistory(); } catch (Exception exception) { Throwable cause=exception.getCause()==null?exception:exception.getCause(); Dialog.error(TransaksiPanel.this, cause.getMessage()); } }
        }.execute();
    }
    private void loadHistory() {
        new javax.swing.SwingWorker<java.util.List<Object[]>, Void>() {
            @Override protected java.util.List<Object[]> doInBackground() throws Exception { return transactions.history(); }
            @Override protected void done() { try { javax.swing.table.DefaultTableModel model=(javax.swing.table.DefaultTableModel)table.getModel(); model.setRowCount(0); for(Object[] row:get()) model.addRow(row); label4.setText("DATABASE"); } catch(Exception ignored) { } }
        }.execute();
    }
    static Object[][] demoRows() {
        return new Object[][]{
            {"TRX-008", "Rina Putri", "Jakarta Pusat", 12, 30000, "Berlangsung"},
            {"TRX-007", "Budi Santoso", "Bandung", 30, 75000, "Selesai"},
            {"TRX-006", "Andi Wijaya", "Surabaya", 18, 45000, "Selesai"},
            {"TRX-005", "Siti Aminah", "Jakarta Pusat", 24, 60000, "Selesai"},
            {"TRX-004", "Dewi Lestari", "Bandung", 20, 50000, "Selesai"},
            {"TRX-003", "Rudi Hartono", "Surabaya", 16, 40000, "Selesai"},
            {"TRX-002", "Ayu Pratiwi", "Jakarta Pusat", 32, 80000, "Selesai"},
            {"TRX-001", "Fajar Hadi", "Bandung", 28, 70000, "Selesai"}
        };
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        panel2 = new javax.swing.JPanel();
        label3 = new javax.swing.JLabel();
        label4 = new javax.swing.JLabel();
        panel5 = new javax.swing.JPanel();
        label6 = new javax.swing.JLabel();
        exportButton = com.smartev.Theme.button("Ekspor CSV", true);
        reserveButton = com.smartev.Theme.button("Tambah Transaksi", true);
        panel7 = new javax.swing.JPanel();
        panel8 = new javax.swing.JPanel();
        panel9 = new com.smartev.Theme.RoundedPanel();
        label10 = new javax.swing.JLabel();
        label11 = new javax.swing.JLabel();
        label12 = new javax.swing.JLabel();
        panel13 = new com.smartev.Theme.RoundedPanel();
        label14 = new javax.swing.JLabel();
        label15 = new javax.swing.JLabel();
        label16 = new javax.swing.JLabel();
        panel17 = new com.smartev.Theme.RoundedPanel();
        label18 = new javax.swing.JLabel();
        label19 = new javax.swing.JLabel();
        label20 = new javax.swing.JLabel();
        panel21 = new com.smartev.Theme.RoundedPanel();
        label22 = new javax.swing.JLabel();
        label23 = new javax.swing.JLabel();
        label24 = new javax.swing.JLabel();
        panel25 = new com.smartev.Theme.RoundedPanel();
        panel26 = new javax.swing.JPanel();
        label27 = new javax.swing.JLabel();
        panel28 = new javax.swing.JPanel();
        label29 = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        statusCombo = new javax.swing.JComboBox();
        detailButton = com.smartev.Theme.button("Detail", false);
        scrollPane30 = com.smartev.Theme.scroll(null);
        table = com.smartev.Theme.table(new String[] {"ID", "Pengguna", "Lokasi", "Energi (kWh)", "Biaya (Rp)", "Status"}, new Object[0][]);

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
        label3.setText("Riwayat sesi pengisian dan pembayaran.");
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
        panel5.setLayout(new java.awt.BorderLayout());

        label6.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label6.setForeground(new java.awt.Color(92, 112, 130));
        label6.setBackground(new java.awt.Color(242, 242, 242));
        label6.setText("CSV mengikuti filter dan urutan tabel.");
        panel5.add(label6, java.awt.BorderLayout.WEST);

        exportButton.setBackground(new java.awt.Color(138, 207, 248));
        exportButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        exportButton.setForeground(new java.awt.Color(35, 92, 126));
        exportButton.setText("Ekspor CSV");
        exportButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel5.add(exportButton, java.awt.BorderLayout.EAST);
        panel5.add(reserveButton, java.awt.BorderLayout.CENTER);

        panel1.add(panel5, java.awt.BorderLayout.SOUTH);

        panel7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel7.setForeground(new java.awt.Color(0, 0, 0));
        panel7.setBackground(new java.awt.Color(255, 255, 255));
        panel7.setOpaque(false);
        panel7.setLayout(new java.awt.BorderLayout(0, 20));

        panel8.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel8.setForeground(new java.awt.Color(0, 0, 0));
        panel8.setBackground(new java.awt.Color(255, 255, 255));
        panel8.setOpaque(false);
        panel8.setLayout(new java.awt.GridLayout(1, 4, 14, 0));

        panel9.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel9.setForeground(new java.awt.Color(0, 0, 0));
        panel9.setBackground(new java.awt.Color(255, 255, 255));
        panel9.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel9.setLayout(new java.awt.BorderLayout(0, 9));

        label10.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label10.setForeground(new java.awt.Color(92, 112, 130));
        label10.setBackground(new java.awt.Color(242, 242, 242));
        label10.setText("Total transaksi");
        panel9.add(label10, java.awt.BorderLayout.NORTH);

        label11.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label11.setForeground(new java.awt.Color(32, 52, 71));
        label11.setBackground(new java.awt.Color(242, 242, 242));
        label11.setText("8");
        panel9.add(label11, java.awt.BorderLayout.CENTER);

        label12.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label12.setForeground(new java.awt.Color(35, 92, 126));
        label12.setBackground(new java.awt.Color(242, 242, 242));
        label12.setText("Riwayat demo");
        panel9.add(label12, java.awt.BorderLayout.SOUTH);

        panel8.add(panel9);

        panel13.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel13.setForeground(new java.awt.Color(0, 0, 0));
        panel13.setBackground(new java.awt.Color(255, 255, 255));
        panel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel13.setLayout(new java.awt.BorderLayout(0, 9));

        label14.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label14.setForeground(new java.awt.Color(92, 112, 130));
        label14.setBackground(new java.awt.Color(242, 242, 242));
        label14.setText("Sesi selesai");
        panel13.add(label14, java.awt.BorderLayout.NORTH);

        label15.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label15.setForeground(new java.awt.Color(32, 52, 71));
        label15.setBackground(new java.awt.Color(242, 242, 242));
        label15.setText("7");
        panel13.add(label15, java.awt.BorderLayout.CENTER);

        label16.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label16.setForeground(new java.awt.Color(35, 92, 126));
        label16.setBackground(new java.awt.Color(242, 242, 242));
        label16.setText("1 sesi berlangsung");
        panel13.add(label16, java.awt.BorderLayout.SOUTH);

        panel8.add(panel13);

        panel17.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel17.setForeground(new java.awt.Color(0, 0, 0));
        panel17.setBackground(new java.awt.Color(255, 255, 255));
        panel17.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel17.setLayout(new java.awt.BorderLayout(0, 9));

        label18.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label18.setForeground(new java.awt.Color(92, 112, 130));
        label18.setBackground(new java.awt.Color(242, 242, 242));
        label18.setText("Energi selesai");
        panel17.add(label18, java.awt.BorderLayout.NORTH);

        label19.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label19.setForeground(new java.awt.Color(32, 52, 71));
        label19.setBackground(new java.awt.Color(242, 242, 242));
        label19.setText("168 kWh");
        panel17.add(label19, java.awt.BorderLayout.CENTER);

        label20.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label20.setForeground(new java.awt.Color(35, 92, 126));
        label20.setBackground(new java.awt.Color(242, 242, 242));
        label20.setText("Tarif demo Rp2.500/kWh");
        panel17.add(label20, java.awt.BorderLayout.SOUTH);

        panel8.add(panel17);

        panel21.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel21.setForeground(new java.awt.Color(0, 0, 0));
        panel21.setBackground(new java.awt.Color(255, 255, 255));
        panel21.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));
        panel21.setLayout(new java.awt.BorderLayout(0, 9));

        label22.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label22.setForeground(new java.awt.Color(92, 112, 130));
        label22.setBackground(new java.awt.Color(242, 242, 242));
        label22.setText("Pendapatan");
        panel21.add(label22, java.awt.BorderLayout.NORTH);

        label23.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label23.setForeground(new java.awt.Color(32, 52, 71));
        label23.setBackground(new java.awt.Color(242, 242, 242));
        label23.setText("Rp420.000");
        panel21.add(label23, java.awt.BorderLayout.CENTER);

        label24.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label24.setForeground(new java.awt.Color(35, 92, 126));
        label24.setBackground(new java.awt.Color(242, 242, 242));
        label24.setText("Dari sesi selesai");
        panel21.add(label24, java.awt.BorderLayout.SOUTH);

        panel8.add(panel21);

        panel7.add(panel8, java.awt.BorderLayout.NORTH);

        panel25.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel25.setForeground(new java.awt.Color(0, 0, 0));
        panel25.setBackground(new java.awt.Color(255, 255, 255));
        panel25.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        panel26.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel26.setForeground(new java.awt.Color(0, 0, 0));
        panel26.setBackground(new java.awt.Color(255, 255, 255));
        panel26.setOpaque(false);
        panel26.setLayout(new java.awt.BorderLayout(10, 0));

        label27.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label27.setForeground(new java.awt.Color(32, 52, 71));
        label27.setBackground(new java.awt.Color(242, 242, 242));
        label27.setText("Riwayat transaksi");
        panel26.add(label27, java.awt.BorderLayout.WEST);

        panel28.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel28.setForeground(new java.awt.Color(0, 0, 0));
        panel28.setBackground(new java.awt.Color(255, 255, 255));
        panel28.setOpaque(false);
        panel28.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        label29.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label29.setForeground(new java.awt.Color(92, 112, 130));
        label29.setBackground(new java.awt.Color(242, 242, 242));
        label29.setText("Cari");
        panel28.add(label29);

        searchField.setBackground(new java.awt.Color(255, 255, 255));
        searchField.setColumns(16);
        searchField.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        searchField.setForeground(new java.awt.Color(32, 52, 71));
        searchField.setToolTipText("Cari transaksi, pengguna, atau lokasi");
        searchField.putClientProperty("JTextField.placeholderText", "Cari transaksi, pengguna, atau lokasi");
        panel28.add(searchField);
        searchField.getAccessibleContext().setAccessibleName("Cari transaksi, pengguna, atau lokasi");

        statusCombo.setBackground(new java.awt.Color(255, 255, 255));
        statusCombo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        statusCombo.setForeground(new java.awt.Color(32, 52, 71));
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua status", "Selesai", "Berlangsung" }));
        panel28.add(statusCombo);
        statusCombo.getAccessibleContext().setAccessibleName("Filter status transaksi");

        detailButton.setBackground(new java.awt.Color(241, 246, 250));
        detailButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        detailButton.setForeground(new java.awt.Color(32, 52, 71));
        detailButton.setText("Detail");
        detailButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel28.add(detailButton);

        panel26.add(panel28, java.awt.BorderLayout.EAST);

        panel25.add(panel26, java.awt.BorderLayout.NORTH);

        scrollPane30.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollPane30.setForeground(new java.awt.Color(0, 0, 0));
        scrollPane30.setBackground(new java.awt.Color(245, 245, 245));
        scrollPane30.setOpaque(true);
        scrollPane30.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        table.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table.setForeground(new java.awt.Color(32, 52, 71));
        table.setBackground(new java.awt.Color(255, 255, 255));
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TRX-008", "Rina Putri", "Jakarta Pusat",  new Integer(12),  new Integer(30000), "Berlangsung"},
                {"TRX-007", "Budi Santoso", "Bandung",  new Integer(30),  new Integer(75000), "Selesai"},
                {"TRX-006", "Andi Wijaya", "Surabaya",  new Integer(18),  new Integer(45000), "Selesai"},
                {"TRX-005", "Siti Aminah", "Jakarta Pusat",  new Integer(24),  new Integer(60000), "Selesai"},
                {"TRX-004", "Dewi Lestari", "Bandung",  new Integer(20),  new Integer(50000), "Selesai"},
                {"TRX-003", "Rudi Hartono", "Surabaya",  new Integer(16),  new Integer(40000), "Selesai"},
                {"TRX-002", "Ayu Pratiwi", "Jakarta Pusat",  new Integer(32),  new Integer(80000), "Selesai"},
                {"TRX-001", "Fajar Hadi", "Bandung",  new Integer(28),  new Integer(70000), "Selesai"}
            },
            new String [] {
                "ID", "Pengguna", "Lokasi", "Energi (kWh)", "Biaya (Rp)", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane30.setViewportView(table);

        panel25.add(scrollPane30, java.awt.BorderLayout.CENTER);

        panel7.add(panel25, java.awt.BorderLayout.CENTER);

        panel1.add(panel7, java.awt.BorderLayout.CENTER);

        add(panel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton detailButton;
    private javax.swing.JButton exportButton;
    private javax.swing.JButton reserveButton;
    private javax.swing.JLabel label10;
    private javax.swing.JLabel label11;
    private javax.swing.JLabel label12;
    private javax.swing.JLabel label14;
    private javax.swing.JLabel label15;
    private javax.swing.JLabel label16;
    private javax.swing.JLabel label18;
    private javax.swing.JLabel label19;
    private javax.swing.JLabel label20;
    private javax.swing.JLabel label22;
    private javax.swing.JLabel label23;
    private javax.swing.JLabel label24;
    private javax.swing.JLabel label27;
    private javax.swing.JLabel label29;
    private javax.swing.JLabel label3;
    private javax.swing.JLabel label4;
    private javax.swing.JLabel label6;
    private javax.swing.JPanel panel1;
    private com.smartev.Theme.RoundedPanel panel13;
    private com.smartev.Theme.RoundedPanel panel17;
    private javax.swing.JPanel panel2;
    private com.smartev.Theme.RoundedPanel panel21;
    private com.smartev.Theme.RoundedPanel panel25;
    private javax.swing.JPanel panel26;
    private javax.swing.JPanel panel28;
    private javax.swing.JPanel panel5;
    private javax.swing.JPanel panel7;
    private javax.swing.JPanel panel8;
    private com.smartev.Theme.RoundedPanel panel9;
    private javax.swing.JScrollPane scrollPane30;
    private javax.swing.JTextField searchField;
    private javax.swing.JComboBox statusCombo;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
