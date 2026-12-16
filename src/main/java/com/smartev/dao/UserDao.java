package com.smartev.dao;

import com.smartev.Database;
import com.smartev.model.User;
import java.sql.*;
import java.util.Optional;

/** Query login parameterized. */
public final class UserDao {
    public record LoginRow(User user, String hash, String salt) { }
    public Optional<LoginRow> findLogin(String username) throws SQLException {
        String sql = "SELECT user_id, full_name, role, is_active, password_hash, password_salt FROM users WHERE username = ?";
        try (Connection c = Database.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, username);
            try (ResultSet r = s.executeQuery()) {
                if (!r.next()) return Optional.empty();
                return Optional.of(new LoginRow(new User(r.getString("user_id"), r.getString("full_name"), r.getString("role"), r.getBoolean("is_active")), r.getString("password_hash"), r.getString("password_salt")));
            }
        }
    }
}
