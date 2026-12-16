package com.smartev.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;

/** SHA-256 bersalt untuk prototipe; password plaintext tidak disimpan. */
public final class PasswordHasher {
    private PasswordHasher() { }
    public static String salt() {
        byte[] bytes = new byte[16]; new SecureRandom().nextBytes(bytes); return hex(bytes);
    }
    public static String hash(char[] password, String salt) {
        if (password == null || password.length == 0 || salt == null || salt.isBlank())
            throw new IllegalArgumentException("Password dan salt wajib diisi.");
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(salt.getBytes(StandardCharsets.UTF_8));
            byte[] result = digest.digest(new String(password).getBytes(StandardCharsets.UTF_8));
            java.util.Arrays.fill(password, '\0');
            return hex(result);
        } catch (java.security.NoSuchAlgorithmException exception) { throw new IllegalStateException(exception); }
    }
    public static boolean matches(char[] password, String salt, String expected) {
        return MessageDigest.isEqual(hash(password, salt).getBytes(StandardCharsets.US_ASCII), expected.getBytes(StandardCharsets.US_ASCII));
    }
    private static String hex(byte[] bytes) { StringBuilder out = new StringBuilder(bytes.length * 2); for (byte b : bytes) out.append(String.format("%02x", b)); return out.toString(); }
}
