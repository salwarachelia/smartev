package com.smartev;

import java.awt.Component;
import java.awt.Window;
import javax.swing.SwingUtilities;

/** API dialog bersama; layout berada di MessageDialog.java dan MessageDialog.form. */
public final class Dialog {
    private Dialog() { }

    public static void success(Component parent, String message) {
        show(parent, "Berhasil", message, Theme.SUCCESS, "✓", false);
    }

    public static void error(Component parent, String message) {
        show(parent, "Terjadi Kesalahan", message, Theme.DANGER, "!", false);
    }

    public static void warning(Component parent, String message) {
        show(parent, "Peringatan", message, Theme.WARNING, "!", false);
    }

    public static void info(Component parent, String message) {
        show(parent, "Informasi", message, Theme.INFO, "i", false);
    }

    public static boolean confirm(Component parent, String message) {
        return show(parent, "Konfirmasi", message, Theme.WARNING, "!", true);
    }

    private static boolean show(Component parent, String title, String message,
            java.awt.Color color, String icon, boolean confirm) {
        Window owner = parent instanceof Window ? (Window) parent
                : parent == null ? null : SwingUtilities.getWindowAncestor(parent);
        return new MessageDialog(owner).showMessage(parent, title, message, color, icon, confirm);
    }
}
