package com.smartev;

import java.awt.Window;
import java.util.LinkedHashMap;
import java.util.Map;

/** Editor generik empat master; metadata komponen tersedia pada .form. */
public class MasterEditorDialog extends javax.swing.JDialog {
    private final com.smartev.dao.MasterDataDao.Type type;
    private final Map<String, Object> original;
    private boolean accepted;

    public MasterEditorDialog(Window owner, com.smartev.dao.MasterDataDao.Type type, Map<String, Object> original) {
        super(owner, ModalityType.APPLICATION_MODAL);
        this.type = type; this.original = original;
        initComponents(); bind(); pack(); setLocationRelativeTo(owner);
    }
    private void bind() {
        setTitle((original == null ? "Tambah " : "Ubah ") + type.name());
        java.util.List<String> columns = type.columns();
        for (int i = 0; i < fields.length; i++) {
            boolean visible = i < columns.size() && !(type == com.smartev.dao.MasterDataDao.Type.USER && (i == 4 || i == 5));
            labels[i].setVisible(visible); fields[i].setVisible(visible);
            if (!visible) continue;
            String key = columns.get(i); labels[i].setText(key.replace('_', ' '));
            Object value = original == null ? "" : original.get(key); fields[i].setText(value == null ? "" : value.toString());
            if (i == 0 && original != null) fields[i].setEditable(false);
        }
        if (type == com.smartev.dao.MasterDataDao.Type.USER) { labels[4].setVisible(true); fields[4].setVisible(true); labels[4].setText("password" + (original == null ? "" : " (kosongkan bila tetap)")); fields[4].setText(""); }
        pack();
    }
    public boolean showEditor() { setVisible(true); return accepted; }
    public Map<String, Object> values() {
        Map<String, Object> values = new LinkedHashMap<>();
        java.util.List<String> columns = type.columns();
        for (int i = 0; i < columns.size(); i++) if (!(type == com.smartev.dao.MasterDataDao.Type.USER && (i == 4 || i == 5))) values.put(columns.get(i), fields[i].getText().trim());
        if (type == com.smartev.dao.MasterDataDao.Type.USER) values.put("password", fields[4].getText());
        return values;
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        editorPanel = new Theme.RoundedPanel(); fieldPanel = new javax.swing.JPanel(); buttonPanel = new javax.swing.JPanel(); saveButton = Theme.button("Simpan", true); cancelButton = Theme.button("Batal", false);
        labels = new javax.swing.JLabel[8]; fields = new javax.swing.JTextField[8];
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); editorPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 24, 22, 24)); editorPanel.setLayout(new java.awt.BorderLayout(0, 16));
        fieldPanel.setOpaque(false); fieldPanel.setLayout(new java.awt.GridLayout(8, 2, 10, 10));
        for (int i = 0; i < fields.length; i++) { labels[i] = new javax.swing.JLabel(); fields[i] = new javax.swing.JTextField(22); fieldPanel.add(labels[i]); fieldPanel.add(fields[i]); }
        editorPanel.add(fieldPanel, java.awt.BorderLayout.CENTER); buttonPanel.setOpaque(false); buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT)); buttonPanel.add(cancelButton); buttonPanel.add(saveButton); editorPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);
        saveButton.addActionListener(e -> { accepted = true; dispose(); }); cancelButton.addActionListener(e -> dispose()); setContentPane(editorPanel);
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonPanel, fieldPanel;
    private javax.swing.JButton cancelButton, saveButton;
    private com.smartev.Theme.RoundedPanel editorPanel;
    private javax.swing.JLabel[] labels;
    private javax.swing.JTextField[] fields;
    // End of variables declaration//GEN-END:variables
}
