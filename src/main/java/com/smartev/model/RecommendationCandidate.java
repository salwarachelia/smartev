package com.smartev.model;

import java.math.BigDecimal;

/** Kandidat charger beserta estimasi yang tampil di hasil rekomendasi. */
public record RecommendationCandidate(String chargerId, String chargerName, String location,
        String chargerType, BigDecimal powerKw, BigDecimal pricePerKwh,
        int waitMinutes, int durationMinutes, BigDecimal estimatedCost, BigDecimal score) {
    public boolean isFast() {
        return "FAST".equals(chargerType);
    }
}
