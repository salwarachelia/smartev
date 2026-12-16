package com.smartev.model;

import java.math.BigDecimal;

/** Tarif per kWh; biaya akhir dibulatkan Rupiah HALF_UP. */
public class Tariff {
    private String tariffId;
    private BigDecimal pricePerKwh;

    public Tariff(String tariffId, BigDecimal pricePerKwh) {
        setTariffId(tariffId);
        setPricePerKwh(pricePerKwh);
    }

    public String getTariffId() { return tariffId; }
    public final void setTariffId(String tariffId) {
        if (tariffId == null || tariffId.isBlank()) throw new IllegalArgumentException("ID tarif wajib diisi.");
        this.tariffId = tariffId.trim();
    }
    public BigDecimal getPricePerKwh() { return pricePerKwh; }
    public final void setPricePerKwh(BigDecimal pricePerKwh) {
        if (pricePerKwh == null || pricePerKwh.signum() < 0) throw new IllegalArgumentException("Tarif tidak boleh negatif.");
        this.pricePerKwh = pricePerKwh;
    }
}
