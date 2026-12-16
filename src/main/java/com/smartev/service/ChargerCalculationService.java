package com.smartev.service;

import com.smartev.model.Charger;
import com.smartev.model.Tariff;
import java.math.BigDecimal;
import java.util.ArrayList;

/** Koleksi typed charger; pemanggilan virtual membuktikan polymorphism runtime. */
public final class ChargerCalculationService {
    private final ArrayList<Charger> chargers = new ArrayList<>();

    public void add(Charger charger) {
        if (charger == null) throw new IllegalArgumentException("Charger wajib diisi.");
        chargers.add(charger);
    }
    public ArrayList<Charger> getChargers() { return new ArrayList<>(chargers); }
    public int shortestDuration(BigDecimal energyKwh) {
        return chargers.stream().mapToInt(charger -> charger.estimateDurationMinutes(energyKwh)).min()
                .orElseThrow(() -> new IllegalStateException("Belum ada charger."));
    }
    public BigDecimal estimateCost(Charger charger, BigDecimal energyKwh, Tariff tariff) {
        return charger.estimateCost(energyKwh, tariff);
    }
}
