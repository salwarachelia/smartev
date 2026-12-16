package com.smartev.dao;

import com.smartev.Database;
import com.smartev.model.ReservationRequest;
import com.smartev.model.ReservationResult;
import com.smartev.model.DashboardSnapshot;
import com.smartev.model.LocationReport;
import com.smartev.model.ReportFilter;
import com.smartev.model.ReportSnapshot;
import com.smartev.model.ReportSummary;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/** Akses reservasi atomik. Semua cek dan tulis memakai koneksi sama. */
public final class TransactionDao {
    public ReservationResult reserve(ReservationRequest request, int durationMinutes, BigDecimal amount) throws SQLException {
        try (Connection connection = Database.getConnection()) {
            boolean autoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);
            try {
                Map<String, Object> source = source(connection, request);
                if (!"ONLINE".equals(source.get("chargerStatus"))) throw new IllegalStateException("Charger tidak tersedia.");
                LocalDateTime end = request.start().plusMinutes(durationMinutes);
                if (conflict(connection, request.chargerId(), request.start(), end)) throw new IllegalStateException("Jadwal charger bentrok.");
                try (PreparedStatement statement = connection.prepareStatement("INSERT INTO charging_transactions (transaction_id,user_id,ev_id,charger_id,tariff_id,reserved_start,reserved_end,energy_kwh,total_amount,status) VALUES (?,?,?,?,?,?,?,?,?,?)")) {
                    statement.setString(1, request.transactionId()); statement.setString(2, request.userId()); statement.setString(3, request.evId()); statement.setString(4, request.chargerId()); statement.setString(5, request.tariffId());
                    statement.setTimestamp(6, Timestamp.valueOf(request.start())); statement.setTimestamp(7, Timestamp.valueOf(end)); statement.setBigDecimal(8, request.energyKwh()); statement.setBigDecimal(9, amount); statement.setString(10, "RESERVED"); statement.executeUpdate();
                }
                if (!request.start().isAfter(LocalDateTime.now())) updateStatus(connection, request.chargerId(), "BUSY");
                connection.commit();
                return new ReservationResult(request.transactionId(), end, durationMinutes, request.energyKwh(), amount, "RESERVED");
            } catch (Exception exception) {
                connection.rollback();
                if (exception instanceof SQLException sql) throw sql;
                if (exception instanceof RuntimeException runtime) throw runtime;
                throw new SQLException("Reservasi gagal disimpan.", exception);
            } finally { connection.setAutoCommit(autoCommit); }
        }
    }
    public Map<String, Object> source(Connection connection, ReservationRequest request) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT e.connector_type ev_connector,e.battery_capacity_kwh,c.connector_type charger_connector,c.charger_type,c.max_power_kw,c.status,t.connector_type tariff_connector,t.price_per_kwh,t.is_active FROM evs e JOIN chargers c ON c.charger_id=? JOIN tariffs t ON t.tariff_id=? WHERE e.ev_id=? AND e.user_id=?")) {
            statement.setString(1, request.chargerId()); statement.setString(2, request.tariffId()); statement.setString(3, request.evId()); statement.setString(4, request.userId());
            try (ResultSet result = statement.executeQuery()) { if (!result.next()) throw new IllegalArgumentException("EV, charger, atau tarif tidak ditemukan."); return Map.of("evConnector", result.getString("ev_connector"), "chargerConnector", result.getString("charger_connector"), "tariffConnector", result.getString("tariff_connector"), "chargerType", result.getString("charger_type"), "power", result.getBigDecimal("max_power_kw"), "chargerStatus", result.getString("status"), "battery", result.getBigDecimal("battery_capacity_kwh"), "price", result.getBigDecimal("price_per_kwh"), "tariffActive", result.getBoolean("is_active")); }
        }
    }
    private boolean conflict(Connection connection, String chargerId, LocalDateTime start, LocalDateTime end) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT 1 FROM charging_transactions WHERE charger_id=? AND status IN ('RESERVED','IN_PROGRESS') AND reserved_start < ? AND reserved_end > ? LIMIT 1")) { statement.setString(1, chargerId); statement.setTimestamp(2, Timestamp.valueOf(end)); statement.setTimestamp(3, Timestamp.valueOf(start)); try (ResultSet result = statement.executeQuery()) { return result.next(); } }
    }
    private void updateStatus(Connection connection, String chargerId, String status) throws SQLException { try (PreparedStatement statement = connection.prepareStatement("UPDATE chargers SET status=? WHERE charger_id=?")) { statement.setString(1, status); statement.setString(2, chargerId); statement.executeUpdate(); } }
    public java.util.List<Object[]> history() throws SQLException {
        java.util.List<Object[]> rows = new java.util.ArrayList<>();
        String sql = "SELECT x.transaction_id,u.full_name,c.location,x.energy_kwh,x.total_amount,x.status FROM charging_transactions x JOIN users u ON u.user_id=x.user_id JOIN chargers c ON c.charger_id=x.charger_id ORDER BY x.created_at DESC";
        try (Connection connection = Database.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {
            while (result.next()) rows.add(new Object[] { result.getString(1), result.getString(2), result.getString(3), result.getBigDecimal(4), result.getBigDecimal(5), result.getString(6) });
        }
        return rows;
    }

    public DashboardSnapshot dashboard() throws SQLException {
        try (Connection connection = Database.getConnection()) {
            long chargers = singleLong(connection, "SELECT COUNT(*) FROM chargers");
            long locations = singleLong(connection, "SELECT COUNT(DISTINCT location) FROM chargers");
            long online = singleLong(connection, "SELECT COUNT(*) FROM chargers WHERE status='ONLINE'");
            Map<String, Long> statuses = chargerStatuses(connection);
            ReportSummary completed = summary(connection, new ReportFilter(null, null, null, "COMPLETED"));
            return new DashboardSnapshot(chargers, locations, online, completed, statuses,
                    series(connection, "COUNT(*)"), series(connection, "COALESCE(SUM(energy_kwh),0)"), recent(connection));
        }
    }

    public ReportSnapshot report(ReportFilter filter) throws SQLException {
        try (Connection connection = Database.getConnection()) {
            return new ReportSnapshot(summary(connection, filter), locations(connection, filter),
                    series(connection, "COALESCE(SUM(x.energy_kwh),0)", filter),
                    series(connection, "COALESCE(SUM(x.total_amount),0)", filter), availableLocations(connection));
        }
    }

    private ReportSummary summary(Connection connection, ReportFilter filter) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) sessions, COALESCE(SUM(x.energy_kwh),0) energy, COALESCE(SUM(x.total_amount),0) revenue, COALESCE(AVG(x.energy_kwh),0) average_energy FROM charging_transactions x JOIN chargers c ON c.charger_id=x.charger_id");
        List<Object> values = filters(sql, filter);
        try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            bind(statement, values);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) return ReportSummary.EMPTY;
                return new ReportSummary(result.getLong("sessions"), result.getBigDecimal("energy"), result.getBigDecimal("revenue"), result.getBigDecimal("average_energy"));
            }
        }
    }

    private List<LocationReport> locations(Connection connection, ReportFilter filter) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT c.location, COUNT(*) sessions, COALESCE(SUM(x.energy_kwh),0) energy, COALESCE(SUM(x.total_amount),0) revenue FROM charging_transactions x JOIN chargers c ON c.charger_id=x.charger_id");
        List<Object> values = filters(sql, filter);
        sql.append(" GROUP BY c.location ORDER BY c.location");
        List<LocationReport> rows = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            bind(statement, values);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) rows.add(new LocationReport(result.getString("location"), result.getLong("sessions"), result.getBigDecimal("energy"), result.getBigDecimal("revenue")));
            }
        }
        return rows;
    }

    private List<Integer> series(Connection connection, String aggregate) throws SQLException {
        return series(connection, aggregate, new ReportFilter(null, null, null, null));
    }

    private List<Integer> series(Connection connection, String aggregate, ReportFilter filter) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT DATE(x.reserved_start) day, ").append(aggregate).append(" value FROM charging_transactions x JOIN chargers c ON c.charger_id=x.charger_id");
        List<Object> values = filters(sql, filter);
        sql.append(" GROUP BY DATE(x.reserved_start) ORDER BY day DESC LIMIT 7");
        List<Integer> reversed = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            bind(statement, values);
            try (ResultSet result = statement.executeQuery()) { while (result.next()) reversed.add(result.getBigDecimal("value").intValue()); }
        }
        java.util.Collections.reverse(reversed);
        return reversed;
    }

    private List<Object[]> recent(Connection connection) throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT x.transaction_id,u.full_name,c.location,x.status FROM charging_transactions x JOIN users u ON u.user_id=x.user_id JOIN chargers c ON c.charger_id=x.charger_id ORDER BY x.created_at DESC LIMIT 4";
        try (PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) {
            while (result.next()) rows.add(new Object[] { result.getString(1), result.getString(2), result.getString(3), result.getString(4) });
        }
        return rows;
    }

    private Map<String, Long> chargerStatuses(Connection connection) throws SQLException {
        Map<String, Long> statuses = new LinkedHashMap<>();
        try (PreparedStatement statement = connection.prepareStatement("SELECT status, COUNT(*) total FROM chargers GROUP BY status"); ResultSet result = statement.executeQuery()) {
            while (result.next()) statuses.put(result.getString("status"), result.getLong("total"));
        }
        return statuses;
    }

    private List<String> availableLocations(Connection connection) throws SQLException {
        List<String> locations = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement("SELECT DISTINCT location FROM chargers ORDER BY location"); ResultSet result = statement.executeQuery()) {
            while (result.next()) locations.add(result.getString(1));
        }
        return locations;
    }

    private static long singleLong(Connection connection, String sql) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql); ResultSet result = statement.executeQuery()) { result.next(); return result.getLong(1); }
    }

    private static List<Object> filters(StringBuilder sql, ReportFilter filter) {
        List<String> clauses = new ArrayList<>(); List<Object> values = new ArrayList<>();
        if (filter.from() != null) { clauses.add("DATE(x.reserved_start) >= ?"); values.add(java.sql.Date.valueOf(filter.from())); }
        if (filter.until() != null) { clauses.add("DATE(x.reserved_start) <= ?"); values.add(java.sql.Date.valueOf(filter.until())); }
        if (filter.location() != null && !filter.location().isBlank()) { clauses.add("c.location = ?"); values.add(filter.location()); }
        if (filter.status() != null && !filter.status().isBlank()) { clauses.add("x.status = ?"); values.add(filter.status()); }
        if (!clauses.isEmpty()) sql.append(" WHERE ").append(String.join(" AND ", clauses));
        return values;
    }

    private static void bind(PreparedStatement statement, List<Object> values) throws SQLException {
        for (int i = 0; i < values.size(); i++) statement.setObject(i + 1, values.get(i));
    }
}
