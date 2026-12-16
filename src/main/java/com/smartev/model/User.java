package com.smartev.model;

/** Pengguna aplikasi; password tidak disimpan pada model domain. */
public class User {
    private String userId;
    private String fullName;
    private String role;
    private Boolean active;

    public User(String userId, String fullName, String role) {
        this(userId, fullName, role, Boolean.TRUE);
    }

    public User(String userId, String fullName, String role, Boolean active) {
        setUserId(userId);
        setFullName(fullName);
        setRole(role);
        setActive(active);
    }

    public String getUserId() { return userId; }
    public final void setUserId(String userId) { this.userId = required(userId, "ID pengguna"); }
    public String getFullName() { return fullName; }
    public final void setFullName(String fullName) { this.fullName = required(fullName, "Nama pengguna"); }
    public String getRole() { return role; }
    public final void setRole(String role) {
        if (!"ADMIN".equals(role) && !"OPERATOR".equals(role)) throw new IllegalArgumentException("Role harus ADMIN atau OPERATOR.");
        this.role = role;
    }
    public Boolean isActive() { return active; }
    public final void setActive(Boolean active) {
        if (active == null) throw new IllegalArgumentException("Status pengguna wajib diisi.");
        this.active = active;
    }
    private static String required(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " wajib diisi.");
        return value.trim();
    }
}
