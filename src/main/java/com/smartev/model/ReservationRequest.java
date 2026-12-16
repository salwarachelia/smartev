package com.smartev.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Input reservasi sebelum transaksi database dimulai. */
public record ReservationRequest(String transactionId, String userId, String evId,
        String chargerId, String tariffId, LocalDateTime start, BigDecimal energyKwh) { }
