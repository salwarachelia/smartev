package com.smartev.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Koneksi JDBC dari system property atau environment lokal. */
public final class DatabaseConfig {
    private static final String URL_PROPERTY = "smartev.db.url";
    private static final String USER_PROPERTY = "smartev.db.user";
    private static final String PASSWORD_PROPERTY = "smartev.db.password";
    private static final Path LOCAL_FILE = Path.of("database.local.properties");

    private DatabaseConfig() {
    }

    public static Connection getConnection() throws SQLException {
        Properties local = localProperties();
        return DriverManager.getConnection(
                required(URL_PROPERTY, "DB_URL", "url", "URL", local),
                required(USER_PROPERTY, "DB_USER", "user", "username", local),
                password(local));
    }

    public static void checkConnection() throws SQLException {
        try (Connection connection = getConnection()) {
            if (!connection.isValid(3)) {
                throw new SQLException("Server database tidak merespons.", "08001");
            }
        }
    }

    public static String userMessage(SQLException exception) {
        if ("28000".equals(exception.getSQLState())) {
            return "Autentikasi database ditolak. Periksa username dan password lokal.";
        }
        if ("08001".equals(exception.getSQLState())) {
            String message = exception.getMessage();
            return message != null && message.startsWith("Konfigurasi")
                    ? message : "Server database tidak dapat dihubungi.";
        }
        return "Koneksi database gagal. Periksa konfigurasi dan server lokal.";
    }

    private static String required(String property, String environment, String localKey, String label, Properties local) throws SQLException {
        String value = System.getProperty(property);
        if (value == null || value.isBlank()) {
            value = System.getenv(environment);
        }
        if (value == null || value.isBlank()) value = local.getProperty(localKey);
        if (value == null || value.isBlank()) {
            throw new SQLException("Konfigurasi database belum lengkap: " + label + ".", "08001");
        }
        return value;
    }

    private static String password(Properties local) throws SQLException {
        String value = System.getProperty(PASSWORD_PROPERTY);
        if (value != null) return value;
        value = System.getenv("DB_PASSWORD");
        if (value != null) return value;
        if (local.containsKey("password")) return local.getProperty("password");
        throw new SQLException("Konfigurasi database belum lengkap: password.", "08001");
    }

    private static Properties localProperties() throws SQLException {
        Properties values = new Properties();
        if (!Files.isRegularFile(LOCAL_FILE)) return values;
        try (var reader = Files.newBufferedReader(LOCAL_FILE)) { values.load(reader); }
        catch (IOException exception) { throw new SQLException("Konfigurasi database lokal tidak dapat dibaca.", "08001", exception); }
        return values;
    }
}
