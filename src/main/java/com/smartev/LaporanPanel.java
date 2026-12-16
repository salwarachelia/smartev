package com.smartev;

import com.smartev.service.ExcelService;
import java.io.File;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.SwingWorker;
/** Layout dikelola NetBeans GUI Builder; perilaku berada di luar blok generated. */
public class LaporanPanel extends javax.swing.JPanel {
    private final com.smartev.service.ReportingService reports = new com.smartev.service.ReportingService();
    private final ExcelService excel = new ExcelService();

    public LaporanPanel() {
        initComponents();
        exportButton.addActionListener(e -> export());
        applyFilterButton.addActionListener(e -> refresh());
    }

    public void refresh() {
        final String from = fromField.getText(), until = untilField.getText();
        final String location = String.valueOf(locationCombo.getSelectedItem()), status = String.valueOf(statusCombo.getSelectedItem());
        new javax.swing.SwingWorker<com.smartev.model.ReportSnapshot, Void>() {
            @Override protected com.smartev.model.ReportSnapshot doInBackground() throws Exception { return reports.report(from, until, location, status); }
            @Override protected void done() {
                try { render(get(), location); }
                catch (Exception exception) { Throwable cause = exception.getCause() == null ? exception : exception.getCause(); label4.setText("FILTER TIDAK VALID"); label35.setText(cause.getMessage()); }
            }
        }.execute();
    }

    private void render(com.smartev.model.ReportSnapshot data, String selectedLocation) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) table.getModel();
        model.setRowCount(0);
        for (com.smartev.model.LocationReport row : data.locations()) model.addRow(new Object[] {row.location(), row.sessions(), row.energyKwh(), row.revenue()});
        label4.setText("DATABASE"); label9.setText(String.valueOf(data.summary().sessions()));
        label13.setText(data.summary().energyKwh().stripTrailingZeros().toPlainString() + " kWh");
        label17.setText("Rp" + data.summary().revenue().stripTrailingZeros().toPlainString());
        label21.setText(String.valueOf(data.locations().size()));
        label10.setText("Semua status sesuai filter"); label14.setText("Rata-rata " + data.summary().averageEnergyKwh().stripTrailingZeros().toPlainString() + " kWh/sesi");
        label18.setText("Akumulasi data terfilter"); label22.setText("Lokasi dengan transaksi cocok");
        label26.setText("Tren energi - tujuh hari terakhir (kWh)"); label29.setText("Tren pendapatan - tujuh hari terakhir (Rp)");
        chart27.setValues(values(data.energySeries())); chart30.setValues(values(data.revenueSeries()));
        label35.setText(data.locations().isEmpty() ? "Tidak ada transaksi untuk filter ini." : "Rekap dari transaksi database.");
        if (locationCombo.getItemCount() != data.availableLocations().size() + 1) {
            locationCombo.removeAllItems(); locationCombo.addItem("Semua lokasi");
            for (String item : data.availableLocations()) locationCombo.addItem(item);
            locationCombo.setSelectedItem(selectedLocation);
            if (locationCombo.getSelectedIndex() < 0) locationCombo.setSelectedIndex(0);
        }
    }

    private static int[] values(java.util.List<Integer> source) {
        if (source.isEmpty()) return new int[] {0};
        int[] values = new int[source.size()]; for (int i = 0; i < values.length; i++) values[i] = source.get(i); return values;
    }

    private void export() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("laporan-smartev-" + LocalDate.now() + ".xlsx"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        Path file = chooser.getSelectedFile().toPath();
        if (!file.getFileName().toString().toLowerCase().endsWith(".xlsx")) file = file.resolveSibling(file.getFileName() + ".xlsx");
        if (file.toFile().exists() && !Dialog.confirm(this, "File sudah ada. Timpa file ini?")) return;
        String[] headers = new String[table.getColumnCount()];
        for (int column = 0; column < headers.length; column++) headers[column] = table.getColumnName(column);
        List<Object[]> rows = new ArrayList<>();
        for (int row = 0; row < table.getRowCount(); row++) {
            Object[] values = new Object[headers.length];
            for (int column = 0; column < headers.length; column++) values[column] = table.getValueAt(row, column);
            rows.add(values);
        }
        Path target = file;
        exportButton.setEnabled(false); label35.setText("Mengekspor laporan XLSX...");
        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception { excel.exportReport(target, headers, rows); return null; }
            @Override protected void done() {
                exportButton.setEnabled(true);
                try { get(); label35.setText("Laporan XLSX berhasil diekspor."); Dialog.success(LaporanPanel.this, "Laporan XLSX berhasil disimpan."); }
                catch (Exception exception) { Dialog.error(LaporanPanel.this, "Ekspor gagal: " + message(exception)); }
            }
        }.execute();
    }

    private static String message(Exception exception) {
        Throwable cause = exception.getCause() == null ? exception : exception.getCause();
        return cause.getMessage() == null ? "File tidak dapat disimpan." : cause.getMessage();
    }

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
        panel25 = new com.smartev.Theme.RoundedPanel();
        label26 = new javax.swing.JLabel();
        chart27 = new com.smartev.Theme.Chart(true, 18, 24, 16, 32, 20, 28, 30);
        panel28 = new com.smartev.Theme.RoundedPanel();
        label29 = new javax.swing.JLabel();
        chart30 = new com.smartev.Theme.Chart(false, 45, 60, 40, 80, 50, 70, 75);
        panel31 = new com.smartev.Theme.RoundedPanel();
        panel32 = new javax.swing.JPanel();
        label33 = new javax.swing.JLabel();
        filterPanel = new javax.swing.JPanel();
        fromField = new javax.swing.JTextField();
        untilField = new javax.swing.JTextField();
        locationCombo = new javax.swing.JComboBox();
        statusCombo = new javax.swing.JComboBox();
        applyFilterButton = com.smartev.Theme.button("Filter", false);
        exportButton = com.smartev.Theme.button("Ekspor XLSX", true);
        scrollPane34 = com.smartev.Theme.scroll(null);
        table = com.smartev.Theme.table(new String[] {"Lokasi", "Sesi selesai", "Energi (kWh)", "Pendapatan (Rp)"}, new Object[0][]);
        label35 = new javax.swing.JLabel();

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
        label3.setText("Ringkasan kinerja berdasarkan transaksi demo yang selesai.");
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
        panel5.setLayout(new java.awt.BorderLayout(0, 20));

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
        label8.setText("Sesi selesai");
        panel7.add(label8, java.awt.BorderLayout.NORTH);

        label9.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label9.setForeground(new java.awt.Color(32, 52, 71));
        label9.setBackground(new java.awt.Color(242, 242, 242));
        label9.setText("7");
        panel7.add(label9, java.awt.BorderLayout.CENTER);

        label10.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label10.setForeground(new java.awt.Color(35, 92, 126));
        label10.setBackground(new java.awt.Color(242, 242, 242));
        label10.setText("Sesi aktif tidak dihitung");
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
        label12.setText("Energi");
        panel11.add(label12, java.awt.BorderLayout.NORTH);

        label13.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label13.setForeground(new java.awt.Color(32, 52, 71));
        label13.setBackground(new java.awt.Color(242, 242, 242));
        label13.setText("168 kWh");
        panel11.add(label13, java.awt.BorderLayout.CENTER);

        label14.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label14.setForeground(new java.awt.Color(35, 92, 126));
        label14.setBackground(new java.awt.Color(242, 242, 242));
        label14.setText("Akumulasi sesi selesai");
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
        label16.setText("Pendapatan");
        panel15.add(label16, java.awt.BorderLayout.NORTH);

        label17.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label17.setForeground(new java.awt.Color(32, 52, 71));
        label17.setBackground(new java.awt.Color(242, 242, 242));
        label17.setText("Rp420.000");
        panel15.add(label17, java.awt.BorderLayout.CENTER);

        label18.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label18.setForeground(new java.awt.Color(35, 92, 126));
        label18.setBackground(new java.awt.Color(242, 242, 242));
        label18.setText("Tarif Rp2.500/kWh");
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
        label20.setText("Lokasi");
        panel19.add(label20, java.awt.BorderLayout.NORTH);

        label21.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        label21.setForeground(new java.awt.Color(32, 52, 71));
        label21.setBackground(new java.awt.Color(242, 242, 242));
        label21.setText("3");
        panel19.add(label21, java.awt.BorderLayout.CENTER);

        label22.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        label22.setForeground(new java.awt.Color(35, 92, 126));
        label22.setBackground(new java.awt.Color(242, 242, 242));
        label22.setText("Jaringan demo");
        panel19.add(label22, java.awt.BorderLayout.SOUTH);

        panel6.add(panel19);

        panel5.add(panel6, java.awt.BorderLayout.NORTH);

        panel23.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel23.setForeground(new java.awt.Color(0, 0, 0));
        panel23.setBackground(new java.awt.Color(255, 255, 255));
        panel23.setOpaque(false);
        panel23.setLayout(new java.awt.BorderLayout(0, 20));

        panel24.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel24.setForeground(new java.awt.Color(0, 0, 0));
        panel24.setBackground(new java.awt.Color(255, 255, 255));
        panel24.setOpaque(false);
        panel24.setLayout(new java.awt.GridLayout(1, 2, 18, 0));

        panel25.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel25.setForeground(new java.awt.Color(0, 0, 0));
        panel25.setBackground(new java.awt.Color(255, 255, 255));
        panel25.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        label26.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label26.setForeground(new java.awt.Color(32, 52, 71));
        label26.setBackground(new java.awt.Color(242, 242, 242));
        label26.setText("Tren energi · minggu contoh (kWh)");
        panel25.add(label26, java.awt.BorderLayout.NORTH);

        chart27.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chart27.setForeground(new java.awt.Color(0, 0, 0));
        chart27.setBackground(new java.awt.Color(255, 255, 255));
        panel25.add(chart27, java.awt.BorderLayout.CENTER);

        panel24.add(panel25);

        panel28.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel28.setForeground(new java.awt.Color(0, 0, 0));
        panel28.setBackground(new java.awt.Color(255, 255, 255));
        panel28.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        label29.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label29.setForeground(new java.awt.Color(32, 52, 71));
        label29.setBackground(new java.awt.Color(242, 242, 242));
        label29.setText("Tren pendapatan · contoh (ribu Rp)");
        panel28.add(label29, java.awt.BorderLayout.NORTH);

        chart30.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chart30.setForeground(new java.awt.Color(0, 0, 0));
        chart30.setBackground(new java.awt.Color(255, 255, 255));
        panel28.add(chart30, java.awt.BorderLayout.CENTER);

        panel24.add(panel28);

        panel23.add(panel24, java.awt.BorderLayout.NORTH);

        panel31.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel31.setForeground(new java.awt.Color(0, 0, 0));
        panel31.setBackground(new java.awt.Color(255, 255, 255));
        panel31.setPreferredSize(new java.awt.Dimension(750, 245));
        panel31.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        panel32.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel32.setForeground(new java.awt.Color(0, 0, 0));
        panel32.setBackground(new java.awt.Color(255, 255, 255));
        panel32.setOpaque(false);
        panel32.setLayout(new java.awt.BorderLayout(10, 0));

        label33.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        label33.setForeground(new java.awt.Color(32, 52, 71));
        label33.setBackground(new java.awt.Color(242, 242, 242));
        label33.setText("Kinerja per lokasi");
        panel32.add(label33, java.awt.BorderLayout.WEST);

        filterPanel.setOpaque(false);
        filterPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 6, 0));
        fromField.setColumns(8);
        fromField.setToolTipText("Tanggal mulai yyyy-MM-dd");
        fromField.putClientProperty("JTextField.placeholderText", "Mulai yyyy-MM-dd");
        filterPanel.add(fromField);
        untilField.setColumns(8);
        untilField.setToolTipText("Tanggal akhir yyyy-MM-dd");
        untilField.putClientProperty("JTextField.placeholderText", "Akhir yyyy-MM-dd");
        filterPanel.add(untilField);
        locationCombo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua lokasi" }));
        filterPanel.add(locationCombo);
        statusCombo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua status", "RESERVED", "IN_PROGRESS", "COMPLETED", "CANCELLED" }));
        filterPanel.add(statusCombo);
        filterPanel.add(applyFilterButton);
        panel32.add(filterPanel, java.awt.BorderLayout.CENTER);

        exportButton.setBackground(new java.awt.Color(138, 207, 248));
        exportButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        exportButton.setForeground(new java.awt.Color(35, 92, 126));
        exportButton.setText("Ekspor XLSX");
        exportButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel32.add(exportButton, java.awt.BorderLayout.EAST);

        panel31.add(panel32, java.awt.BorderLayout.NORTH);

        scrollPane34.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        scrollPane34.setForeground(new java.awt.Color(0, 0, 0));
        scrollPane34.setBackground(new java.awt.Color(245, 245, 245));
        scrollPane34.setOpaque(true);
        scrollPane34.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        table.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table.setForeground(new java.awt.Color(32, 52, 71));
        table.setBackground(new java.awt.Color(255, 255, 255));
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Jakarta Pusat",  new Integer(2),  new Integer(56),  new Integer(140000)},
                {"Bandung",  new Integer(3),  new Integer(78),  new Integer(195000)},
                {"Surabaya",  new Integer(2),  new Integer(34),  new Integer(85000)}
            },
            new String [] {
                "Lokasi", "Sesi selesai", "Energi (kWh)", "Pendapatan (Rp)"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class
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
        scrollPane34.setViewportView(table);

        panel31.add(scrollPane34, java.awt.BorderLayout.CENTER);

        panel23.add(panel31, java.awt.BorderLayout.CENTER);

        panel5.add(panel23, java.awt.BorderLayout.CENTER);

        panel1.add(panel5, java.awt.BorderLayout.CENTER);

        label35.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        label35.setForeground(new java.awt.Color(92, 112, 130));
        label35.setBackground(new java.awt.Color(242, 242, 242));
        label35.setText("Grafik memakai minggu ilustrasi; tabel merangkum sesi selesai dari halaman Transaksi.");
        panel1.add(label35, java.awt.BorderLayout.SOUTH);

        add(panel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.smartev.Theme.Chart chart27;
    private com.smartev.Theme.Chart chart30;
    private javax.swing.JButton applyFilterButton;
    private javax.swing.JButton exportButton;
    private javax.swing.JPanel filterPanel;
    private javax.swing.JTextField fromField;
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
    private javax.swing.JLabel label26;
    private javax.swing.JLabel label29;
    private javax.swing.JLabel label3;
    private javax.swing.JLabel label33;
    private javax.swing.JLabel label35;
    private javax.swing.JComboBox locationCombo;
    private javax.swing.JLabel label4;
    private javax.swing.JLabel label8;
    private javax.swing.JLabel label9;
    private javax.swing.JPanel panel1;
    private com.smartev.Theme.RoundedPanel panel11;
    private com.smartev.Theme.RoundedPanel panel15;
    private com.smartev.Theme.RoundedPanel panel19;
    private javax.swing.JPanel panel2;
    private javax.swing.JPanel panel23;
    private javax.swing.JPanel panel24;
    private com.smartev.Theme.RoundedPanel panel25;
    private com.smartev.Theme.RoundedPanel panel28;
    private com.smartev.Theme.RoundedPanel panel31;
    private javax.swing.JPanel panel32;
    private javax.swing.JPanel panel5;
    private javax.swing.JPanel panel6;
    private com.smartev.Theme.RoundedPanel panel7;
    private javax.swing.JScrollPane scrollPane34;
    private javax.swing.JComboBox statusCombo;
    private javax.swing.JTable table;
    private javax.swing.JTextField untilField;
    // End of variables declaration//GEN-END:variables
}
