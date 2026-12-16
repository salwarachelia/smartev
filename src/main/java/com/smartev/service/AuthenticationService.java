package com.smartev.service;

import com.smartev.dao.UserDao;
import com.smartev.model.User;
import java.sql.SQLException;

public final class AuthenticationService {
    private final UserDao users = new UserDao();
    public User login(String username, char[] password) throws SQLException {
        Session.clear();
        if (username == null || username.isBlank()) throw new IllegalArgumentException("Username wajib diisi.");
        UserDao.LoginRow row = users.findLogin(username.trim()).orElseThrow(() -> new SecurityException("Username atau password salah."));
        if (!row.user().isActive() || !PasswordHasher.matches(password, row.salt(), row.hash())) throw new SecurityException("Username atau password salah.");
        Session.start(row.user()); return row.user();
    }
}
