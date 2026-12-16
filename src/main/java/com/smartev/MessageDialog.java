package com.smartev;

/** Layout dikelola NetBeans GUI Builder; perilaku berada di luar blok generated. */
public class MessageDialog extends javax.swing.JDialog {
    private boolean confirmed;

    public MessageDialog() { this((java.awt.Window) null); }

    public MessageDialog(java.awt.Window owner) {
        super(owner, java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        initComponents();
        confirmButton.setForeground(Theme.TEXT);
        okButton.setForeground(Theme.TEXT);
        setBackground(new java.awt.Color(0, 0, 0, 0));
        getRootPane().setOpaque(false);
        closeButton.addActionListener(e -> dispose());
        cancelButton.addActionListener(e -> dispose());
        confirmButton.addActionListener(e -> { confirmed = true; dispose(); });
        okButton.addActionListener(e -> dispose());
        getRootPane().registerKeyboardAction(e -> dispose(),
                javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    public boolean showMessage(java.awt.Component parent, String title, String message,
            java.awt.Color color, String icon, boolean confirm) {
        confirmed = false;
        titleLabel.setText(title);
        messageLabel.setText("<html><div style='text-align:center;width:320px;'>" + message + "</div></html>");
        statusIcon.setText(icon);
        statusIcon.setForeground(color);
        cancelButton.setVisible(confirm);
        confirmButton.setVisible(confirm);
        okButton.setVisible(!confirm);
        getRootPane().setDefaultButton(confirm ? confirmButton : okButton);
        pack();
        setMinimumSize(new java.awt.Dimension(420, 270));
        setSize(Math.max(420, getWidth()), Math.max(270, getHeight()));
        setLocationRelativeTo(parent);
        setVisible(true);
        return confirmed;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dialogCard = new com.smartev.Theme.RoundedPanel();
        panel1 = new javax.swing.JPanel();
        label2 = new javax.swing.JLabel();
        closeButton = com.smartev.Theme.button("×", false);
        panel3 = new javax.swing.JPanel();
        statusIcon = new com.smartev.Theme.StatusIcon();
        spacer5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        titleLabel = new javax.swing.JLabel();
        spacer7 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        messageLabel = new javax.swing.JLabel();
        panel9 = new javax.swing.JPanel();
        cancelButton = com.smartev.Theme.button("Batal", false);
        confirmButton = com.smartev.Theme.button("Ya, Lanjutkan", true);
        okButton = com.smartev.Theme.button("Mengerti", true);

        setUndecorated(true);

        dialogCard.setBackground(new java.awt.Color(245, 248, 251));
        dialogCard.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 18, 12));
        dialogCard.setLayout(new java.awt.BorderLayout(0, 8));

        panel1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel1.setForeground(new java.awt.Color(0, 0, 0));
        panel1.setBackground(new java.awt.Color(255, 255, 255));
        panel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 5, 15));
        panel1.setLayout(new java.awt.BorderLayout());

        label2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        label2.setForeground(new java.awt.Color(32, 52, 71));
        label2.setBackground(new java.awt.Color(242, 242, 242));
        label2.setText("SmartEV");
        panel1.add(label2, java.awt.BorderLayout.WEST);

        closeButton.setBackground(new java.awt.Color(255, 255, 255));
        closeButton.setFont(new java.awt.Font("Segoe UI", 0, 23)); // NOI18N
        closeButton.setForeground(new java.awt.Color(92, 112, 130));
        closeButton.setText("×");
        closeButton.setMargin(new java.awt.Insets(0, 8, 0, 8));
        panel1.add(closeButton, java.awt.BorderLayout.EAST);
        closeButton.getAccessibleContext().setAccessibleName("Tutup dialog");

        dialogCard.add(panel1, java.awt.BorderLayout.NORTH);

        panel3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel3.setForeground(new java.awt.Color(0, 0, 0));
        panel3.setBackground(new java.awt.Color(255, 255, 255));
        panel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 30, 15, 30));
        panel3.setLayout(new javax.swing.BoxLayout(panel3, javax.swing.BoxLayout.Y_AXIS));

        statusIcon.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        statusIcon.setForeground(new java.awt.Color(149, 97, 0));
        statusIcon.setBackground(new java.awt.Color(242, 242, 242));
        statusIcon.setPreferredSize(new java.awt.Dimension(64, 64));
        statusIcon.setMaximumSize(new java.awt.Dimension(64, 64));
        statusIcon.setAlignmentX(0.5F);
        panel3.add(statusIcon);

        spacer5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer5.setForeground(new java.awt.Color(0, 0, 0));
        spacer5.setBackground(new java.awt.Color(255, 255, 255));
        spacer5.setPreferredSize(new java.awt.Dimension(0, 10));
        spacer5.setMinimumSize(new java.awt.Dimension(0, 10));
        spacer5.setMaximumSize(new java.awt.Dimension(32767, 10));
        panel3.add(spacer5);

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(32, 52, 71));
        titleLabel.setBackground(new java.awt.Color(242, 242, 242));
        titleLabel.setAlignmentX(0.5F);
        titleLabel.setText("Konfirmasi");
        panel3.add(titleLabel);

        spacer7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        spacer7.setForeground(new java.awt.Color(0, 0, 0));
        spacer7.setBackground(new java.awt.Color(255, 255, 255));
        spacer7.setPreferredSize(new java.awt.Dimension(0, 10));
        spacer7.setMinimumSize(new java.awt.Dimension(0, 10));
        spacer7.setMaximumSize(new java.awt.Dimension(32767, 10));
        panel3.add(spacer7);

        messageLabel.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        messageLabel.setForeground(new java.awt.Color(92, 112, 130));
        messageLabel.setBackground(new java.awt.Color(242, 242, 242));
        messageLabel.setAlignmentX(0.5F);
        messageLabel.setText("<html><div style='text-align:center;width:320px;'>Uji konfirmasi</div></html>");
        panel3.add(messageLabel);

        dialogCard.add(panel3, java.awt.BorderLayout.CENTER);

        panel9.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel9.setForeground(new java.awt.Color(0, 0, 0));
        panel9.setBackground(new java.awt.Color(255, 255, 255));
        panel9.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 15, 10));
        panel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 12, 10));

        cancelButton.setBackground(new java.awt.Color(241, 246, 250));
        cancelButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        cancelButton.setForeground(new java.awt.Color(92, 112, 130));
        cancelButton.setText("Batal");
        cancelButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        cancelButton.setPreferredSize(new java.awt.Dimension(145, 44));
        panel9.add(cancelButton);

        confirmButton.setBackground(new java.awt.Color(138, 207, 248));
        confirmButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        confirmButton.setForeground(new java.awt.Color(32, 52, 71));
        confirmButton.setText("Ya, Lanjutkan");
        confirmButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        confirmButton.setPreferredSize(new java.awt.Dimension(145, 44));
        panel9.add(confirmButton);

        okButton.setBackground(new java.awt.Color(138, 207, 248));
        okButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        okButton.setForeground(new java.awt.Color(32, 52, 71));
        okButton.setText("Mengerti");
        okButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        okButton.setPreferredSize(new java.awt.Dimension(145, 44));
        panel9.add(okButton);

        dialogCard.add(panel9, java.awt.BorderLayout.SOUTH);

        getContentPane().add(dialogCard, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JButton confirmButton;
    private com.smartev.Theme.RoundedPanel dialogCard;
    private javax.swing.JLabel label2;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JButton okButton;
    private javax.swing.JPanel panel1;
    private javax.swing.JPanel panel3;
    private javax.swing.JPanel panel9;
    private javax.swing.Box.Filler spacer5;
    private javax.swing.Box.Filler spacer7;
    private com.smartev.Theme.StatusIcon statusIcon;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
