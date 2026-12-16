package com.smartev.model;

import java.math.BigDecimal;

/** Charger DC Fast dengan lima menit persiapan konektor. */
public final class FastCharger extends Charger {
    public FastCharger(String chargerId, String connectorType, BigDecimal maxPowerKw) {
        super(chargerId, connectorType, maxPowerKw);
    }
    @Override public int estimateDurationMinutes(BigDecimal energyKwh) {
        return getQueueMinutes() + 5 + chargeMinutes(energyKwh);
    }
}
