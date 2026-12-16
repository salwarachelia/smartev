package com.smartev;

import com.smartev.dao.MasterDataDao.Type;
import com.smartev.service.ExcelService;
import com.smartev.service.MasterDataService;
import com.smartev.service.Session;
import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Form master data; SQL dan validasi berada pada service. */
public class DataPanel extends javax.swing.JPanel {
    private final MasterDataService masters = new MasterDataService();
    private final ExcelService excel = new ExcelService();
    private List<Map<String, Object>> rows = List.of();
    private TableRowSorter<DefaultTableModel> sorter;

    public DataPanel() {
        initComponents();
        typeCombo.addActionListener(e -> loadData());
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }
        });
        addButton.addActionListener(e -> edit(null));
        importButton.addActionListener(e -> importWorkbook());
        editButton.addActionListener(e -> { Map<String, Object> row = selected(); if (row != null) edit(row); });
        deleteButton.addActionListener(e -> delete());
        detailButton.addActionListener(e -> Theme.detail(this, table));
        boolean admin = Session.isAdmin();
        addButton.setVisible(admin); importButton.setVisible(admin); editButton.setVisible(admin); deleteButton.setVisible(admin);
        loadData();
    }

    private Type type() { return (Type) typeCombo.getSelectedItem(); }
    private Map<String, Object> selected() {
        int row = table.getSelectedRow();
        if (row < 0) { Dialog.warning(this, "Pilih satu data terlebih dahulu."); return null; }
        return rows.get(table.convertRowIndexToModel(row));
    }
    private void loadData() {
        Type type = type();
        new SwingWorker<List<Map<String, Object>>, Void>() {
            @Override protected List<Map<String, Object>> doInBackground() throws Exception { return masters.list(type); }
            @Override protected void done() {
                try {
                    rows = get();
                    String[] columns = type.columns().stream().filter(c -> !c.startsWith("password_")).toArray(String[]::new);
                    DefaultTableModel model = new DefaultTableModel(columns, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
                    for (Map<String, Object> row : rows) model.addRow(java.util.Arrays.stream(columns).map(row::get).toArray());
                    table.setModel(model); sorter = new TableRowSorter<>(model); table.setRowSorter(sorter);
                    titleLabel.setText("Data " + type.name()); statusLabel.setText(rows.size() + " data dari database"); filter();
                } catch (Exception ex) { statusLabel.setText("Database belum siap: " + message(ex)); }
            }
        }.execute();
    }
    private void filter() {
        if (sorter == null) return;
        String text = searchField.getText().trim();
        sorter.setRowFilter(text.isEmpty() ? null : javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
    }
    private void edit(Map<String, Object> row) {
        MasterEditorDialog dialog = new MasterEditorDialog(javax.swing.SwingUtilities.getWindowAncestor(this), type(), row);
        if (!dialog.showEditor()) return;
        runWrite(() -> { if (row == null) masters.create(type(), dialog.values()); else masters.update(type(), dialog.values()); });
    }
    private void delete() {
        Map<String, Object> row = selected(); if (row == null) return;
        if (!Dialog.confirm(this, "Hapus data " + row.get(type().columns().getFirst()) + "?")) return;
        runWrite(() -> masters.delete(type(), String.valueOf(row.get(type().columns().getFirst()))));
    }
    private void importWorkbook() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".xlsx")) { Dialog.warning(this, "Pilih file .xlsx."); return; }
        Type type = type(); Path path = file.toPath();
        importButton.setEnabled(false); statusLabel.setText("Memvalidasi workbook...");
        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception { masters.importRows(type, excel.readMaster(path, type)); return null; }
            @Override protected void done() {
                importButton.setEnabled(true);
                try { get(); loadData(); Dialog.success(DataPanel.this, "Data XLSX berhasil diimpor."); }
                catch (Exception exception) { statusLabel.setText("Impor gagal: " + message(exception)); Dialog.error(DataPanel.this, message(exception)); }
            }
        }.execute();
    }
    private void runWrite(SqlAction action) {
        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception { action.run(); return null; }
            @Override protected void done() { try { get(); loadData(); Dialog.success(DataPanel.this, "Data berhasil disimpan."); } catch (Exception ex) { Dialog.error(DataPanel.this, message(ex)); } }
        }.execute();
    }
    private static String message(Exception ex) {
        Throwable cause = ex instanceof java.util.concurrent.ExecutionException && ex.getCause() != null ? ex.getCause() : ex;
        return cause instanceof java.sql.SQLException sql ? MasterDataService.userMessage(sql) : cause.getMessage();
    }
    @FunctionalInterface private interface SqlAction { void run() throws Exception; }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rootPanel = new javax.swing.JPanel(); headerPanel = new javax.swing.JPanel(); titleLabel = new javax.swing.JLabel();
        typeCombo = new javax.swing.JComboBox<>(); searchField = new javax.swing.JTextField(); addButton = Theme.button("Tambah", true); importButton = Theme.button("Impor XLSX", false);
        editButton = Theme.button("Ubah", false); deleteButton = Theme.button("Hapus", false); detailButton = Theme.button("Detail", false);
        scrollPane = Theme.scroll(null); table = Theme.table(new String[] {"ID"}, new Object[0][]); statusLabel = new javax.swing.JLabel();
        setLayout(new java.awt.BorderLayout()); setOpaque(false);
        rootPanel.setOpaque(false); rootPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 26, 26, 26)); rootPanel.setLayout(new java.awt.BorderLayout(0, 16));
        headerPanel.setOpaque(false); headerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 20)); titleLabel.setText("Data CHARGER"); headerPanel.add(titleLabel);
        typeCombo.setModel(new javax.swing.DefaultComboBoxModel<>(Type.values())); headerPanel.add(typeCombo);
        searchField.setColumns(16); searchField.putClientProperty("JTextField.placeholderText", "Cari data"); headerPanel.add(searchField);
        headerPanel.add(addButton); headerPanel.add(importButton); headerPanel.add(editButton); headerPanel.add(deleteButton); headerPanel.add(detailButton); rootPanel.add(headerPanel, java.awt.BorderLayout.NORTH);
        scrollPane.setViewportView(table); rootPanel.add(scrollPane, java.awt.BorderLayout.CENTER);
        statusLabel.setForeground(Theme.TEXT_MUTED); statusLabel.setText("Memuat data..."); rootPanel.add(statusLabel, java.awt.BorderLayout.SOUTH);
        add(rootPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton, deleteButton, detailButton, editButton, importButton;
    private javax.swing.JPanel headerPanel, rootPanel;
    private javax.swing.JTextField searchField;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JLabel statusLabel, titleLabel;
    private javax.swing.JTable table;
    private javax.swing.JComboBox<Type> typeCombo;
    // End of variables declaration//GEN-END:variables
}
