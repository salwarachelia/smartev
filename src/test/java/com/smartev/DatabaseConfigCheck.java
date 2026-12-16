package com.smartev;

import com.smartev.config.DatabaseConfig;
import java.sql.SQLException;

/** Jalankan dengan -ea; tambahkan --live untuk memeriksa database lokal. */
public final class DatabaseConfigCheck {
    private DatabaseConfigCheck() {
    }

    public static void main(String[] args) throws Exception {
        String[] keys = {"smartev.db.url", "smartev.db.user", "smartev.db.password"};
        String[] values = new String[keys.length];
        for (int i = 0; i < keys.length; i++) {
            values[i] = System.getProperty(keys[i]);
            System.clearProperty(keys[i]);
        }
        try {
            try {
                DatabaseConfig.getConnection();
                throw new AssertionError("Konfigurasi kosong harus ditolak.");
            } catch (SQLException exception) {
                assert DatabaseConfig.userMessage(exception).startsWith("Konfigurasi database belum lengkap");
            }
            assert DatabaseConfig.userMessage(new SQLException("denied", "28000"))
                    .startsWith("Autentikasi database ditolak");
            assert DatabaseConfig.userMessage(new SQLException("offline", "08001"))
                    .equals("Server database tidak dapat dihubungi.");
        } finally {
            for (int i = 0; i < keys.length; i++) {
                if (values[i] == null) System.clearProperty(keys[i]);
                else System.setProperty(keys[i], values[i]);
            }
        }
        if (args.length == 1 && "--live".equals(args[0])) DatabaseConfig.checkConnection();
        System.out.println("PASS: konfigurasi JDBC dan pesan kegagalan.");
    }
}
