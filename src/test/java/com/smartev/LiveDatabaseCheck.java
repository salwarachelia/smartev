package com.smartev;

import com.smartev.dao.MasterDataDao.Type;
import com.smartev.model.User;
import com.smartev.service.AuthenticationService;
import com.smartev.service.MasterDataService;
import com.smartev.service.Session;
import java.util.LinkedHashMap;
import java.util.Map;

/** Uji live data dummy. Record uji selalu dibersihkan pada finally. */
public class LiveDatabaseCheck {
    private static final MasterDataService MASTERS = new MasterDataService();
    public static void main(String[] args) throws Exception {
        String user = "USR-T99", ev = "EV-T99", charger = "CHG-T99", tariff = "TRF-T99";
        try {
            assert new AuthenticationService().login("admin.smartev", "admin123".toCharArray()).getRole().equals("ADMIN");
            try { new AuthenticationService().login("admin.smartev", "salah".toCharArray()); throw new AssertionError("Login salah diterima"); }
            catch (SecurityException expected) { }
            assert new AuthenticationService().login("rina.putri", "operator123".toCharArray()).getRole().equals("OPERATOR");
            Session.start(new User("USR-OP", "Operator", "OPERATOR"));
            try { MASTERS.delete(Type.CHARGER, charger); throw new AssertionError("Operator boleh hapus"); }
            catch (SecurityException expected) { }
            Session.start(new User("USR-001", "Admin SmartEV", "ADMIN"));
            MASTERS.create(Type.USER, row("user_id", user, "username", "uji.master", "full_name", "Uji Master", "email", "uji.master@smartev.test", "password", "uji123", "role", "OPERATOR", "is_active", true));
            MASTERS.create(Type.EV, row("ev_id", ev, "user_id", user, "plate_number", "B 9999 TEST", "brand", "Test", "model", "EV", "connector_type", "CCS2", "battery_capacity_kwh", "50.00"));
            MASTERS.create(Type.CHARGER, row("charger_id", charger, "charger_name", "Charger Uji", "location", "Lab", "charger_type", "STANDARD", "connector_type", "CCS2", "max_power_kw", "22.00", "status", "ONLINE"));
            MASTERS.create(Type.TARIFF, row("tariff_id", tariff, "tariff_name", "Tarif Uji", "connector_type", "CCS2", "price_per_kwh", "1000.00", "active_from", "2026-12-16", "active_until", "", "is_active", true));
            assert MASTERS.list(Type.USER).stream().anyMatch(r -> user.equals(r.get("user_id")));
            MASTERS.update(Type.CHARGER, row("charger_id", charger, "charger_name", "Charger Uji Update", "location", "Lab", "charger_type", "FAST", "connector_type", "CCS2", "max_power_kw", "60.00", "status", "MAINTENANCE"));
            assert MASTERS.list(Type.CHARGER).stream().anyMatch(r -> "Charger Uji Update".equals(r.get("charger_name")));
            try { MASTERS.create(Type.CHARGER, row("charger_id", charger, "charger_name", "Duplikat", "location", "Lab", "charger_type", "STANDARD", "connector_type", "CCS2", "max_power_kw", "22", "status", "ONLINE")); throw new AssertionError("PK duplikat diterima"); }
            catch (java.sql.SQLException expected) { assert MasterDataService.userMessage(expected).contains("digunakan"); }
            try { MASTERS.delete(Type.USER, user); throw new AssertionError("FK delete diterima"); }
            catch (java.sql.SQLException expected) { assert MasterDataService.userMessage(expected).contains("dipakai"); }
            System.out.println("PASS: TC-01, TC-02, TC-03, TC-05, TC-06, TC-07 dan role operator.");
        } finally {
            Session.start(new User("USR-001", "Admin SmartEV", "ADMIN"));
            cleanup(Type.EV, ev); cleanup(Type.CHARGER, charger); cleanup(Type.TARIFF, tariff); cleanup(Type.USER, user); Session.clear();
        }
    }
    private static void cleanup(Type type, String id) { try { MASTERS.delete(type, id); } catch (Exception ignored) { } }
    private static Map<String, Object> row(Object... values) { Map<String, Object> row = new LinkedHashMap<>(); for (int i = 0; i < values.length; i += 2) row.put((String) values[i], values[i + 1]); return row; }
}
