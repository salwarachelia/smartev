package com.smartev.service;

import com.smartev.model.User;

/** Sesi desktop proses-lokal. */
public final class Session {
    private static User current;
    private Session() { }
    public static void start(User user) { if (user == null || !user.isActive()) throw new IllegalArgumentException("Pengguna tidak aktif."); current = user; }
    public static User current() { return current; }
    public static boolean isAdmin() { return current != null && "ADMIN".equals(current.getRole()); }
    public static void requireAdmin() { if (!isAdmin()) throw new SecurityException("Aksi ini hanya untuk admin."); }
    public static void clear() { current = null; }
}
