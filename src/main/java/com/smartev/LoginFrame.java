package com.smartev;

import com.smartev.service.AuthenticationService;
import com.smartev.config.DatabaseConfig;

/** Layout dikelola NetBeans GUI Builder; perilaku berada di luar blok generated. */
public class LoginFrame extends javax.swing.JFrame {
    public LoginFrame() {
        initComponents();
        setSize(540, 430);
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(enterButton);
        enterButton.addActionListener(e -> login());
    }

    private void login() {
        enterButton.setEnabled(false);
        new javax.swing.SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception {
                new AuthenticationService().login(usernameField.getText(), passwordField.getPassword()); return null;
            }
            @Override protected void done() {
                enterButton.setEnabled(true);
                try { get(); new Main().setVisible(true); dispose(); }
                catch (java.util.concurrent.ExecutionException ex) {
                    Throwable cause = ex.getCause();
                    Dialog.error(LoginFrame.this, cause instanceof java.sql.SQLException sql ? DatabaseConfig.userMessage(sql) : safeMessage(cause));
                } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            }
        }.execute();
    }
    private static String safeMessage(Throwable cause) {
        return cause instanceof SecurityException || cause instanceof IllegalArgumentException
                ? cause.getMessage() : "Login belum dapat diproses.";
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        loginRoot = new javax.swing.JPanel();
        panel1 = new com.smartev.Theme.RoundedPanel();
        label2 = new javax.swing.JLabel();
        label3 = new javax.swing.JLabel();
        loginFields = new javax.swing.JPanel();
        usernameField = new javax.swing.JTextField();
        passwordField = new javax.swing.JPasswordField();
        enterButton = com.smartev.Theme.button("Masuk", true);

        setTitle("SmartEV — Akses Demo");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(242, 307));

        loginRoot.setBackground(new java.awt.Color(245, 248, 251));
        loginRoot.setBorder(javax.swing.BorderFactory.createEmptyBorder(30, 30, 30, 30));
        loginRoot.setLayout(new java.awt.GridBagLayout());

        panel1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        panel1.setForeground(new java.awt.Color(0, 0, 0));
        panel1.setBackground(new java.awt.Color(255, 255, 255));
        panel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 24, 28, 24));

        label2.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        label2.setForeground(new java.awt.Color(35, 92, 126));
        label2.setBackground(new java.awt.Color(242, 242, 242));
        label2.setText("SmartEV");
        panel1.add(label2, java.awt.BorderLayout.NORTH);

        label3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        label3.setForeground(new java.awt.Color(92, 112, 130));
        label3.setBackground(new java.awt.Color(242, 242, 242));
        label3.setText("Masuk dengan akun SmartEV.");
        loginFields.setOpaque(false);
        loginFields.setLayout(new java.awt.GridLayout(2, 1, 0, 10));
        usernameField.putClientProperty("JTextField.placeholderText", "Username");
        passwordField.putClientProperty("JTextField.placeholderText", "Password");
        loginFields.add(usernameField);
        loginFields.add(passwordField);
        panel1.add(loginFields, java.awt.BorderLayout.CENTER);

        enterButton.setBackground(new java.awt.Color(138, 207, 248));
        enterButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        enterButton.setForeground(new java.awt.Color(35, 92, 126));
        enterButton.setText("Masuk");
        enterButton.setMargin(new java.awt.Insets(10, 18, 10, 18));
        panel1.add(enterButton, java.awt.BorderLayout.SOUTH);

        loginRoot.add(panel1, new java.awt.GridBagConstraints());

        getContentPane().add(loginRoot, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton enterButton;
    private javax.swing.JPanel loginFields;
    private javax.swing.JLabel label2;
    private javax.swing.JLabel label3;
    private javax.swing.JPanel loginRoot;
    private javax.swing.JPasswordField passwordField;
    private com.smartev.Theme.RoundedPanel panel1;
    private javax.swing.JTextField usernameField;
    // End of variables declaration//GEN-END:variables
}
