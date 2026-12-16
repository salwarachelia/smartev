package com.smartev.model;

import java.math.BigDecimal;

/** Nilai rekap yang sudah dibulatkan oleh database. */
public record ReportSummary(long sessions, BigDecimal energyKwh, BigDecimal revenue, BigDecimal averageEnergyKwh) {
    public static final ReportSummary EMPTY = new ReportSummary(0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
}
