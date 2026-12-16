package com.smartev.model;

import java.math.BigDecimal;

/** Charger AC Standard. */
public final class StandardCharger extends Charger {
    public StandardCharger(String chargerId, String connectorType, BigDecimal maxPowerKw) {
        super(chargerId, connectorType, maxPowerKw);
    }
    @Override public int estimateDurationMinutes(BigDecimal energyKwh) {
        return getQueueMinutes() + chargeMinutes(energyKwh);
    }
}
