package com.smartev;

import java.nio.file.Path;
import javax.swing.UIManager;

/** Pemeriksaan metadata GUI Builder dan tema, tanpa koneksi database. */
public class UiSmokeCheck {
    public static void main(String[] args) throws Exception {
        checkForm(Main.class); checkForm(LoginFrame.class); checkForm(DashboardPanel.class); checkForm(DataPanel.class); checkForm(MasterEditorDialog.class); checkForm(TransaksiPanel.class); checkForm(ReservationDialog.class); checkForm(RekomendasiPanel.class); checkForm(LaporanPanel.class);
        Theme.install();
        assert UIManager.getLookAndFeel() instanceof com.formdev.flatlaf.FlatLightLaf;
        assert Theme.PRIMARY.equals(java.awt.Color.decode("#8ACFF8"));
        assert UIManager.getBoolean("ScrollPane.smoothScrolling");
        System.out.println("PASS: form GUI Builder dan tema FlatLaf.");
    }
    private static void checkForm(Class<?> type) throws Exception {
        Path form = Path.of("src/main/java", type.getName().replace('.', '/') + ".form");
        org.w3c.dom.Document document = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(form.toFile());
        assert "Form".equals(document.getDocumentElement().getTagName());
        for (String tag : new String[] {"Component", "Container"}) {
            org.w3c.dom.NodeList nodes = document.getElementsByTagName(tag);
            for (int i = 0; i < nodes.getLength(); i++) {
                org.w3c.dom.Element node = (org.w3c.dom.Element) nodes.item(i);
                type.getDeclaredField(node.getAttribute("name"));
            }
        }
    }
}
