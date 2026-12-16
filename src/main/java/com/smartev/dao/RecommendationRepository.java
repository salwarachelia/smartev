package com.smartev.dao;

import com.smartev.model.RecommendationRequest;
import java.sql.SQLException;
import java.util.List;

/** Sumber kandidat mentah; dipisah agar rumus dapat diuji tanpa database. */
@FunctionalInterface
public interface RecommendationRepository {
    List<RecommendationRow> findCandidates(RecommendationRequest request) throws SQLException;

    record RecommendationRow(String chargerId, String chargerName, String location,
            String chargerType, java.math.BigDecimal powerKw,
            java.math.BigDecimal pricePerKwh, int waitMinutes) { }
}
