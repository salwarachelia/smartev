package com.smartev.model;

import java.math.BigDecimal;

/** Kendaraan listrik dan batas kapasitas baterai untuk validasi energi. */
public class ElectricVehicle {
    private String evId;
    private String connectorType;
    private BigDecimal batteryCapacityKwh;

    public ElectricVehicle(String evId, String connectorType, BigDecimal batteryCapacityKwh) {
        setEvId(evId);
        setConnectorType(connectorType);
        setBatteryCapacityKwh(batteryCapacityKwh);
    }

    public String getEvId() { return evId; }
    public final void setEvId(String evId) { this.evId = required(evId, "ID kendaraan"); }
    public String getConnectorType() { return connectorType; }
    public final void setConnectorType(String connectorType) { this.connectorType = required(connectorType, "Konektor"); }
    public BigDecimal getBatteryCapacityKwh() { return batteryCapacityKwh; }
    public final void setBatteryCapacityKwh(BigDecimal batteryCapacityKwh) {
        if (batteryCapacityKwh == null || batteryCapacityKwh.signum() <= 0) throw new IllegalArgumentException("Kapasitas baterai harus lebih dari 0.");
        this.batteryCapacityKwh = batteryCapacityKwh;
    }
    private static String required(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " wajib diisi.");
        return value.trim();
    }
}
