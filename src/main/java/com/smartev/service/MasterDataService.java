package com.smartev.service;

import com.smartev.dao.MasterDataDao;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;

/** Validasi sebelum SQL dan pesan constraint ramah pengguna. */
public final class MasterDataService {
    private final MasterDataDao dao = new MasterDataDao();
    public List<Map<String,Object>> list(MasterDataDao.Type type) throws SQLException { return dao.list(type); }
    public void create(MasterDataDao.Type type, Map<String,Object> row) throws SQLException {
        Session.requireAdmin();
        prepareUser(type, row, true); validate(type,row, true); dao.insert(type,row);
    }
    public void update(MasterDataDao.Type type, Map<String,Object> row) throws SQLException {
        Session.requireAdmin();
        prepareUser(type, row, false); validate(type,row, false); dao.update(type,row);
    }
    public void importRows(MasterDataDao.Type type, List<Map<String, Object>> rows) throws SQLException {
        Session.requireAdmin();
        if (rows.isEmpty()) throw new IllegalArgumentException("Workbook tidak memiliki data untuk diimpor.");
        for (Map<String, Object> row : rows) {
            prepareUser(type, row, true);
            validate(type, row, true);
        }
        dao.insertAll(type, rows);
    }
    public void delete(MasterDataDao.Type type, String id) throws SQLException { Session.requireAdmin(); if(id==null||id.isBlank())throw new IllegalArgumentException("ID wajib dipilih."); dao.delete(type,id); }
    public static String userMessage(SQLException ex) { if("23000".equals(ex.getSQLState())) return ex.getErrorCode()==1451||ex.getErrorCode()==1452 ? "Data masih dipakai transaksi lain." : "ID atau data unik sudah digunakan."; return "Database gagal menyimpan data."; }
    private static void prepareUser(MasterDataDao.Type type, Map<String,Object> row, boolean create) {
        if (type != MasterDataDao.Type.USER) return;
        Object password = row.remove("password");
        if (password != null && !password.toString().isBlank()) {
            String salt = PasswordHasher.salt();
            row.put("password_salt", salt);
            row.put("password_hash", PasswordHasher.hash(password.toString().toCharArray(), salt));
        } else if (create) throw new IllegalArgumentException("Password wajib diisi.");
    }
    private static void validate(MasterDataDao.Type type, Map<String,Object> row, boolean create) {
        if (type == MasterDataDao.Type.TARIFF && "".equals(row.get("active_until"))) row.put("active_until", null);
        for(String key:type.columns()) {
            if (!create && type == MasterDataDao.Type.USER && ("password_hash".equals(key) || "password_salt".equals(key))) continue;
            if(!"active_until".equals(key) && (row.get(key)==null||row.get(key).toString().isBlank())) throw new IllegalArgumentException(key+" wajib diisi.");
        }
        if(type==MasterDataDao.Type.CHARGER && new BigDecimal(row.get("max_power_kw").toString()).signum()<=0) throw new IllegalArgumentException("Daya harus lebih dari 0.");
        if(type==MasterDataDao.Type.EV && new BigDecimal(row.get("battery_capacity_kwh").toString()).signum()<=0) throw new IllegalArgumentException("Kapasitas harus lebih dari 0.");
        if(type==MasterDataDao.Type.TARIFF && new BigDecimal(row.get("price_per_kwh").toString()).signum()<0) throw new IllegalArgumentException("Tarif tidak boleh negatif.");
    }
}
