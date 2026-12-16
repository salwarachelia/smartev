package com.smartev;

import com.smartev.model.ReservationRequest;
import java.awt.Window;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Input reservasi sederhana; format waktu yyyy-MM-dd HH:mm. */
public class ReservationDialog extends javax.swing.JDialog {
    private boolean accepted;
    public ReservationDialog(Window owner) { super(owner, ModalityType.APPLICATION_MODAL); initComponents(); pack(); setLocationRelativeTo(owner); }
    public boolean showDialog() { setVisible(true); return accepted; }
    public ReservationRequest request() {
        return new ReservationRequest(transactionField.getText().trim(), userField.getText().trim(), evField.getText().trim(), chargerField.getText().trim(), tariffField.getText().trim(), LocalDateTime.parse(startField.getText().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")), new BigDecimal(energyField.getText().trim()));
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rootPanel = new Theme.RoundedPanel(); formPanel = new javax.swing.JPanel(); buttonPanel = new javax.swing.JPanel(); transactionField = new javax.swing.JTextField(18); userField = new javax.swing.JTextField(18); evField = new javax.swing.JTextField(18); chargerField = new javax.swing.JTextField(18); tariffField = new javax.swing.JTextField(18); startField = new javax.swing.JTextField(18); energyField = new javax.swing.JTextField(18); saveButton = Theme.button("Hitung & Simpan", true); cancelButton = Theme.button("Batal", false);
        setTitle("Reservasi Pengisian"); setDefaultCloseOperation(DISPOSE_ON_CLOSE); rootPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22,24,22,24)); rootPanel.setLayout(new java.awt.BorderLayout(0,16)); formPanel.setOpaque(false); formPanel.setLayout(new java.awt.GridLayout(7,2,8,8));
        addField("ID transaksi", transactionField); addField("ID pengguna", userField); addField("ID EV", evField); addField("ID charger", chargerField); addField("ID tarif", tariffField); addField("Mulai (yyyy-MM-dd HH:mm)", startField); addField("Energi (kWh)", energyField);
        rootPanel.add(formPanel, java.awt.BorderLayout.CENTER); buttonPanel.setOpaque(false); buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT)); buttonPanel.add(cancelButton); buttonPanel.add(saveButton); rootPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH); cancelButton.addActionListener(e -> dispose()); saveButton.addActionListener(e -> { accepted=true; dispose(); }); setContentPane(rootPanel);
    }
    private void addField(String label, javax.swing.JTextField field) { formPanel.add(new javax.swing.JLabel(label)); formPanel.add(field); }
    // </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonPanel, formPanel; private com.smartev.Theme.RoundedPanel rootPanel; private javax.swing.JButton saveButton, cancelButton; private javax.swing.JTextField transactionField, userField, evField, chargerField, tariffField, startField, energyField;
    // End of variables declaration//GEN-END:variables
}
