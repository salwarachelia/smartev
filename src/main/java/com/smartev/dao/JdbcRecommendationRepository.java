package com.smartev.dao;

import com.smartev.Database;
import com.smartev.model.RecommendationRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/** Query kandidat ONLINE. Antrean dihitung dari sesi aktif saat waktu yang diminta. */
public final class JdbcRecommendationRepository implements RecommendationRepository {
    private static final String SQL = """
            SELECT c.charger_id, c.charger_name, c.location, c.charger_type,
                   c.max_power_kw, t.price_per_kwh,
                   COALESCE(TIMESTAMPDIFF(MINUTE, ?, MAX(CASE
                       WHEN tx.reserved_start <= ? AND tx.reserved_end > ? THEN tx.reserved_end
                       END)), 0) AS wait_minutes
            FROM chargers c
            JOIN tariffs t ON t.connector_type = c.connector_type AND t.is_active = TRUE
                AND ((c.charger_type = 'FAST' AND t.tariff_name LIKE '%Fast%')
                  OR (c.charger_type = 'STANDARD' AND t.tariff_name LIKE '%Standard%'))
            LEFT JOIN charging_transactions tx ON tx.charger_id = c.charger_id
                AND tx.status IN ('RESERVED', 'IN_PROGRESS')
            WHERE c.status = 'ONLINE' AND c.connector_type = ?
              AND (? IS NULL OR c.location = ?)
            GROUP BY c.charger_id, c.charger_name, c.location, c.charger_type,
                     c.max_power_kw, t.price_per_kwh
            ORDER BY wait_minutes, c.charger_id
            """;

    @Override public List<RecommendationRow> findCandidates(RecommendationRequest request) throws SQLException {
        List<RecommendationRow> rows = new ArrayList<>();
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(SQL)) {
            Timestamp time = Timestamp.valueOf(request.requestedAt());
            statement.setTimestamp(1, time);
            statement.setTimestamp(2, time);
            statement.setTimestamp(3, time);
            statement.setString(4, request.connectorType());
            statement.setString(5, request.location());
            statement.setString(6, request.location());
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) rows.add(new RecommendationRow(
                        result.getString("charger_id"), result.getString("charger_name"),
                        result.getString("location"), result.getString("charger_type"),
                        result.getBigDecimal("max_power_kw"), result.getBigDecimal("price_per_kwh"),
                        Math.max(0, result.getInt("wait_minutes"))));
            }
        }
        return rows;
    }
}
