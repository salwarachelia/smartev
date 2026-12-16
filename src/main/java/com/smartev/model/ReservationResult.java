package com.smartev.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Hasil kalkulasi dan penyimpanan reservasi. */
public record ReservationResult(String transactionId, LocalDateTime end,
        int durationMinutes, BigDecimal energyKwh, BigDecimal totalAmount, String status) { }
