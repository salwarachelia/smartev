package com.smartev;

import com.smartev.dao.MasterDataDao.Type;
import com.smartev.model.User;
import com.smartev.service.MasterDataService;
import com.smartev.service.PasswordHasher;
import com.smartev.service.Session;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/** Pemeriksaan tanpa MySQL: hash, role, validasi awal, dan metadata form. */
public class AuthenticationAndMasterCheck {
    public static void main(String[] args) throws Exception {
        String salt = PasswordHasher.salt();
        String hash = PasswordHasher.hash("rahasia".toCharArray(), salt);
        assert PasswordHasher.matches("rahasia".toCharArray(), salt, hash);
        assert !PasswordHasher.matches("salah".toCharArray(), salt, hash);
        Session.start(new User("USR-X", "Operator", "OPERATOR"));
        try { new MasterDataService().delete(Type.CHARGER, "CHG-X"); throw new AssertionError("operator lolos"); }
        catch (SecurityException expected) { }
        Session.clear();
        assert Files.readString(Path.of("database/database.sql")).contains("password_hash");
        assert Files.readString(Path.of("src/main/java/com/smartev/LoginFrame.form")).contains("usernameField");
        Map<String, Object> invalid = new LinkedHashMap<>();
        try { Session.start(new User("USR-A", "Admin", "ADMIN")); new MasterDataService().create(Type.CHARGER, invalid); throw new AssertionError("input kosong lolos"); }
        catch (IllegalArgumentException expected) { } finally { Session.clear(); }
        System.out.println("PASS: hash, role, validasi awal, dan form autentikasi/master.");
    }
}
