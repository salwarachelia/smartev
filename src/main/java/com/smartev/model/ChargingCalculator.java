package com.smartev.model;

import java.math.BigDecimal;

/** Kontrak perhitungan bisnis charger. */
public interface ChargingCalculator {
    int estimateDurationMinutes(BigDecimal energyKwh);
    BigDecimal estimateCost(BigDecimal energyKwh, Tariff tariff);
}
