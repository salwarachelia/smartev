package com.smartev;

import com.smartev.dao.JdbcRecommendationRepository;
import com.smartev.model.RecommendationCandidate;
import com.smartev.model.RecommendationRequest;
import com.smartev.service.RecommendationService;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/** Form rekomendasi; query dan scoring berjalan di luar EDT. */
public class RekomendasiPanel extends javax.swing.JPanel {
    private final RecommendationService recommendations = new RecommendationService(new JdbcRecommendationRepository());

    public RekomendasiPanel() {
        initComponents();
        recommendButton.addActionListener(event -> recommend());
        detailButton.addActionListener(event -> Theme.detail(this, table));
        recommend();
    }

    private void recommend() {
        RecommendationRequest request;
        try {
            request = new RecommendationRequest(String.valueOf(connectorCombo.getSelectedItem()),
                    String.valueOf(locationCombo.getSelectedItem()),
                    new BigDecimal(energyField.getText().trim()), new BigDecimal(budgetField.getText().trim()), LocalDateTime.now());
        } catch (RuntimeException exception) {
            showError(exception.getMessage());
            return;
        }
        statusLabel.setText("Menghitung rekomendasi...");
        recommendButton.setEnabled(false);
        new SwingWorker<List<RecommendationCandidate>, Void>() {
            @Override protected List<RecommendationCandidate> doInBackground() throws Exception {
                return recommendations.candidates(request);
            }

            @Override protected void done() {
                recommendButton.setEnabled(true);
                try { showCandidates(get()); }
                catch (Exception exception) { showError(message(exception)); }
            }
        }.execute();
    }

    private void showCandidates(List<RecommendationCandidate> candidates) {
        DefaultTableModel model = new DefaultTableModel(new String[] {"Charger", "Lokasi", "Jenis", "Daya", "Tunggu", "Durasi", "Biaya", "Skor"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        for (RecommendationCandidate candidate : candidates) {
            model.addRow(new Object[] {candidate.chargerId(), candidate.location(), candidate.chargerType(), candidate.powerKw(), candidate.waitMinutes() + " mnt", candidate.durationMinutes() + " mnt", candidate.estimatedCost(), candidate.score()});
        }
        table.setModel(model);
        RecommendationCandidate first = recommendations.firstAvailable(candidates);
        RecommendationCandidate best = recommendations.bestScore(candidates);
        firstAvailableLabel.setText(first == null ? "First Available: tidak ada" : "First Available: " + first.chargerId() + " | tunggu " + first.waitMinutes() + " mnt");
        multiCriteriaLabel.setText(best == null ? "Multi-Criteria: tidak ada" : "Multi-Criteria: " + best.chargerId() + " | skor " + best.score());
        statusLabel.setText(candidates.isEmpty() ? "Tidak ada kandidat. Naikkan anggaran atau ubah kebutuhan." : candidates.size() + " kandidat. Bobot: harga 35%, durasi 30%, antrean 25%, Fast 10%.");
    }

    private void showError(String message) {
        ((DefaultTableModel) table.getModel()).setRowCount(0);
        firstAvailableLabel.setText("First Available: -");
        multiCriteriaLabel.setText("Multi-Criteria: -");
        statusLabel.setText(message == null ? "Rekomendasi belum dapat dihitung." : message);
    }

    private static String message(Exception exception) {
        Throwable cause = exception.getCause() == null ? exception : exception.getCause();
        return cause.getMessage();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rootPanel = new javax.swing.JPanel(); inputCard = new Theme.RoundedPanel(); titleLabel = new javax.swing.JLabel(); inputPanel = new javax.swing.JPanel();
        locationCombo = new javax.swing.JComboBox<>(); connectorCombo = new javax.swing.JComboBox<>(); energyField = new javax.swing.JTextField(); budgetField = new javax.swing.JTextField(); recommendButton = Theme.button("Cari rekomendasi", true);
        resultCard = new Theme.RoundedPanel(); resultHeader = new javax.swing.JPanel(); firstAvailableLabel = new javax.swing.JLabel(); multiCriteriaLabel = new javax.swing.JLabel(); detailButton = Theme.button("Lihat detail", false); scrollPane = Theme.scroll(null); table = Theme.table(new String[] {"Charger"}, new Object[0][]); statusLabel = new javax.swing.JLabel();
        setLayout(new java.awt.BorderLayout()); setOpaque(false);
        rootPanel.setOpaque(false); rootPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 26, 26, 26)); rootPanel.setLayout(new java.awt.BorderLayout(0, 16));
        inputCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 22, 20, 22)); inputCard.setLayout(new java.awt.BorderLayout(0, 12)); titleLabel.setFont(Theme.FONT_SUBTITLE); titleLabel.setText("Rekomendasi charger dari data database"); inputCard.add(titleLabel, java.awt.BorderLayout.NORTH);
        inputPanel.setOpaque(false); inputPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        locationCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Semua lokasi", "Jakarta Pusat", "Bandung", "Surabaya"})); connectorCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"CCS2", "TYPE2", "CHADEMO"}));
        energyField.setColumns(5); energyField.setText("20"); energyField.setToolTipText("Energi kWh"); budgetField.setColumns(10); budgetField.setText("200000"); budgetField.setToolTipText("Anggaran Rupiah");
        inputPanel.add(new javax.swing.JLabel("Lokasi")); inputPanel.add(locationCombo); inputPanel.add(new javax.swing.JLabel("Konektor")); inputPanel.add(connectorCombo); inputPanel.add(new javax.swing.JLabel("Energi kWh")); inputPanel.add(energyField); inputPanel.add(new javax.swing.JLabel("Anggaran Rp")); inputPanel.add(budgetField); inputPanel.add(recommendButton); inputCard.add(inputPanel, java.awt.BorderLayout.CENTER); rootPanel.add(inputCard, java.awt.BorderLayout.NORTH);
        resultCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 22, 20, 22)); resultCard.setLayout(new java.awt.BorderLayout(0, 12)); resultHeader.setOpaque(false); resultHeader.setLayout(new java.awt.BorderLayout(12, 0));
        javax.swing.JPanel algorithmPanel = new javax.swing.JPanel(new java.awt.GridLayout(2, 1)); algorithmPanel.setOpaque(false); firstAvailableLabel.setText("First Available: -"); multiCriteriaLabel.setText("Multi-Criteria: -"); algorithmPanel.add(firstAvailableLabel); algorithmPanel.add(multiCriteriaLabel); resultHeader.add(algorithmPanel, java.awt.BorderLayout.CENTER); resultHeader.add(detailButton, java.awt.BorderLayout.EAST); resultCard.add(resultHeader, java.awt.BorderLayout.NORTH);
        scrollPane.setViewportView(table); resultCard.add(scrollPane, java.awt.BorderLayout.CENTER); rootPanel.add(resultCard, java.awt.BorderLayout.CENTER); statusLabel.setForeground(Theme.TEXT_MUTED); statusLabel.setText("Siap menghitung rekomendasi."); rootPanel.add(statusLabel, java.awt.BorderLayout.SOUTH); add(rootPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField budgetField, energyField;
    private javax.swing.JComboBox<String> connectorCombo, locationCombo;
    private javax.swing.JButton detailButton, recommendButton;
    private javax.swing.JLabel firstAvailableLabel, multiCriteriaLabel, statusLabel, titleLabel;
    private com.smartev.Theme.RoundedPanel inputCard, resultCard;
    private javax.swing.JPanel inputPanel, resultHeader, rootPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
