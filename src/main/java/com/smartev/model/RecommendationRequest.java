package com.smartev.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Input tervalidasi untuk pencarian rekomendasi charger. */
public record RecommendationRequest(String connectorType, String location,
        BigDecimal energyKwh, BigDecimal budget, LocalDateTime requestedAt) {
    public RecommendationRequest {
        if (connectorType == null || connectorType.isBlank())
            throw new IllegalArgumentException("Konektor wajib dipilih.");
        if (energyKwh == null || energyKwh.signum() <= 0 || energyKwh.compareTo(new BigDecimal("200")) > 0)
            throw new IllegalArgumentException("Kebutuhan energi harus lebih dari 0 sampai 200 kWh.");
        if (budget == null || budget.signum() < 0)
            throw new IllegalArgumentException("Anggaran tidak boleh negatif.");
        if (requestedAt == null) throw new IllegalArgumentException("Waktu pengisian wajib diisi.");
        location = location == null || location.isBlank() || "Semua lokasi".equals(location) ? null : location;
    }
}
