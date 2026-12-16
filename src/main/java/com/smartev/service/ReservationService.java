package com.smartev.service;

import com.smartev.Database;
import com.smartev.dao.TransactionDao;
import com.smartev.model.Charger;
import com.smartev.model.FastCharger;
import com.smartev.model.ReservationRequest;
import com.smartev.model.ReservationResult;
import com.smartev.model.StandardCharger;
import com.smartev.model.Tariff;
import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.Map;

/** Aturan domain reservasi sebelum DAO menyimpan atomik. */
public final class ReservationService {
    private final TransactionDao transactions = new TransactionDao();
    public ReservationResult reserve(ReservationRequest request) throws Exception {
        validateRequest(request);
        try (Connection connection = Database.getConnection()) {
            Map<String, Object> data = transactions.source(connection, request);
            validateSource(request, data);
            Charger charger = "FAST".equals(data.get("chargerType"))
                    ? new FastCharger(request.chargerId(), (String) data.get("chargerConnector"), (BigDecimal) data.get("power"))
                    : new StandardCharger(request.chargerId(), (String) data.get("chargerConnector"), (BigDecimal) data.get("power"));
            Tariff tariff = new Tariff(request.tariffId(), (BigDecimal) data.get("price"));
            return transactions.reserve(request, charger.estimateDurationMinutes(request.energyKwh()), charger.estimateCost(request.energyKwh(), tariff));
        }
    }
    private static void validateRequest(ReservationRequest request) {
        if (request == null || blank(request.transactionId()) || blank(request.userId()) || blank(request.evId()) || blank(request.chargerId()) || blank(request.tariffId())) throw new IllegalArgumentException("ID transaksi, pengguna, EV, charger, dan tarif wajib diisi.");
        if (request.start() == null || request.start().isBefore(LocalDateTime.now().minusMinutes(1))) throw new IllegalArgumentException("Waktu reservasi tidak valid.");
        if (request.energyKwh() == null || request.energyKwh().signum() <= 0) throw new IllegalArgumentException("Energi harus lebih dari 0.");
    }
    private static void validateSource(ReservationRequest request, Map<String, Object> data) {
        if (!data.get("evConnector").equals(data.get("chargerConnector")) || !data.get("evConnector").equals(data.get("tariffConnector"))) throw new IllegalArgumentException("Konektor EV, charger, dan tarif harus cocok.");
        if (!"ONLINE".equals(data.get("chargerStatus"))) throw new IllegalArgumentException("Charger tidak tersedia.");
        if (!(Boolean) data.get("tariffActive")) throw new IllegalArgumentException("Tarif tidak aktif.");
        if (request.energyKwh().compareTo((BigDecimal) data.get("battery")) > 0) throw new IllegalArgumentException("Energi melebihi kapasitas baterai EV.");
    }
    private static boolean blank(String value) { return value == null || value.isBlank(); }
}
