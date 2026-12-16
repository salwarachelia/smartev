package com.smartev.dao;

import com.smartev.Database;
import java.sql.*;
import java.util.*;

/** CRUD master; nama tabel/kolom berasal enum, bukan input pengguna. */
public final class MasterDataDao {
    public enum Type {
        USER("users", "user_id", List.of("user_id","username","full_name","email","password_hash","password_salt","role","is_active")),
        EV("evs", "ev_id", List.of("ev_id","user_id","plate_number","brand","model","connector_type","battery_capacity_kwh")),
        CHARGER("chargers", "charger_id", List.of("charger_id","charger_name","location","charger_type","connector_type","max_power_kw","status")),
        TARIFF("tariffs", "tariff_id", List.of("tariff_id","tariff_name","connector_type","price_per_kwh","active_from","active_until","is_active"));
        final String table, id; final List<String> columns;
        Type(String table, String id, List<String> columns) { this.table=table; this.id=id; this.columns=columns; }
        public List<String> columns() { return columns; }
    }
    public List<Map<String,Object>> list(Type type) throws SQLException {
        List<Map<String,Object>> out = new ArrayList<>();
        try (Connection c=Database.getConnection(); PreparedStatement s=c.prepareStatement("SELECT * FROM "+type.table+" ORDER BY "+type.id); ResultSet r=s.executeQuery()) {
            while(r.next()) { Map<String,Object> row=new LinkedHashMap<>(); for(String col:type.columns) row.put(col,r.getObject(col)); out.add(row); }
        } return out;
    }
    public void insert(Type type, Map<String,Object> row) throws SQLException { write(type,row,false); }
    public void insertAll(Type type, List<Map<String,Object>> rows) throws SQLException {
        if (rows.isEmpty()) return;
        String sql = "INSERT INTO " + type.table + " (" + String.join(",", type.columns) + ") VALUES ("
                + String.join(",", Collections.nCopies(type.columns.size(), "?")) + ")";
        try (Connection connection = Database.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            boolean autoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);
            try {
                for (Map<String, Object> row : rows) {
                    int index = 1;
                    for (String column : type.columns) statement.setObject(index++, row.get(column));
                    statement.addBatch();
                }
                statement.executeBatch();
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(autoCommit);
            }
        }
    }
    public void update(Type type, Map<String,Object> row) throws SQLException { write(type,row,true); }
    private void write(Type type, Map<String,Object> row, boolean update) throws SQLException {
        List<String> columns=type.columns; String sql;
        // Password hash is retained when an existing user is edited.
        List<String> writable = update && type == Type.USER
                ? List.of("user_id", "username", "full_name", "email", "role", "is_active") : columns;
        if(update) { List<String> set=writable.stream().filter(c->!c.equals(type.id)).map(c->c+"=?").toList(); sql="UPDATE "+type.table+" SET "+String.join(",",set)+" WHERE "+type.id+"=?"; }
        else sql="INSERT INTO "+type.table+" ("+String.join(",",columns)+") VALUES ("+String.join(",",Collections.nCopies(columns.size(),"?"))+")";
        try(Connection c=Database.getConnection(); PreparedStatement s=c.prepareStatement(sql)) { int i=1; for(String col:update?writable:columns) if(!update||!col.equals(type.id)) s.setObject(i++,row.get(col)); if(update)s.setObject(i,row.get(type.id)); s.executeUpdate(); }
    }
    public void delete(Type type, String id) throws SQLException { try(Connection c=Database.getConnection(); PreparedStatement s=c.prepareStatement("DELETE FROM "+type.table+" WHERE "+type.id+"=?")){s.setString(1,id);s.executeUpdate();} }
}
