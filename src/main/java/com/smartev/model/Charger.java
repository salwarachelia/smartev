package com.smartev.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Superclass bisnis charger. */
public abstract class Charger implements ChargingCalculator {
    private String chargerId;
    private String connectorType;
    private BigDecimal maxPowerKw;
    private Integer queueMinutes;

    protected Charger(String chargerId, String connectorType, BigDecimal maxPowerKw) {
        this(chargerId, connectorType, maxPowerKw, Integer.valueOf(0));
    }

    protected Charger(String chargerId, String connectorType, BigDecimal maxPowerKw, Integer queueMinutes) {
        setChargerId(chargerId);
        setConnectorType(connectorType);
        setMaxPowerKw(maxPowerKw);
        setQueueMinutes(queueMinutes);
    }

    public String getChargerId() { return chargerId; }
    public final void setChargerId(String chargerId) {
        if (chargerId == null || chargerId.isBlank()) throw new IllegalArgumentException("ID charger wajib diisi.");
        this.chargerId = chargerId.trim();
    }
    public String getConnectorType() { return connectorType; }
    public final void setConnectorType(String connectorType) {
        if (connectorType == null || connectorType.isBlank()) throw new IllegalArgumentException("Konektor wajib diisi.");
        this.connectorType = connectorType.trim();
    }
    public BigDecimal getMaxPowerKw() { return maxPowerKw; }
    public final void setMaxPowerKw(BigDecimal maxPowerKw) {
        if (maxPowerKw == null || maxPowerKw.signum() <= 0) throw new IllegalArgumentException("Daya charger harus lebih dari 0.");
        this.maxPowerKw = maxPowerKw;
    }
    public Integer getQueueMinutes() { return queueMinutes; }
    public final void setQueueMinutes(Integer queueMinutes) {
        if (queueMinutes == null || queueMinutes < 0) throw new IllegalArgumentException("Antrean tidak boleh negatif.");
        this.queueMinutes = queueMinutes;
    }
    protected final int chargeMinutes(BigDecimal energyKwh) {
        validateEnergy(energyKwh);
        return energyKwh.multiply(BigDecimal.valueOf(60)).divide(maxPowerKw, 0, RoundingMode.CEILING).intValueExact();
    }
    @Override public BigDecimal estimateCost(BigDecimal energyKwh, Tariff tariff) {
        validateEnergy(energyKwh);
        if (tariff == null) throw new IllegalArgumentException("Tarif wajib diisi.");
        return energyKwh.multiply(tariff.getPricePerKwh()).setScale(0, RoundingMode.HALF_UP);
    }
    protected static void validateEnergy(BigDecimal energyKwh) {
        if (energyKwh == null || energyKwh.signum() <= 0) throw new IllegalArgumentException("Energi harus lebih dari 0.");
    }
}
