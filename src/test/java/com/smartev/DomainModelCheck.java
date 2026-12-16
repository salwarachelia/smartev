package com.smartev;

import com.smartev.model.Charger;
import com.smartev.model.FastCharger;
import com.smartev.model.StandardCharger;
import com.smartev.model.Tariff;
import com.smartev.service.ChargerCalculationService;
import java.math.BigDecimal;

/** Jalankan dengan -ea. */
public class DomainModelCheck {
    public static void main(String[] args) {
        expectInvalid(() -> new Tariff("TRF-1", new BigDecimal("-1")));
        expectInvalid(() -> new StandardCharger("CHG-1", "CCS2", BigDecimal.ZERO));
        Charger standard = new StandardCharger("CHG-1", "CCS2", new BigDecimal("22"));
        Charger fast = new FastCharger("CHG-2", "CCS2", new BigDecimal("120"));
        BigDecimal energy = new BigDecimal("20");
        assert standard.estimateDurationMinutes(energy) == 55;
        assert fast.estimateDurationMinutes(energy) == 15;
        ChargerCalculationService service = new ChargerCalculationService();
        service.add(standard);
        service.add(fast);
        assert service.getChargers().size() == 2;
        assert service.shortestDuration(energy) == 15;
        assert service.estimateCost(standard, new BigDecimal("1.005"), new Tariff("TRF-1", new BigDecimal("1000")))
                .equals(new BigDecimal("1005"));
        System.out.println("PASS: validasi model, ArrayList, polymorphism, dan HALF_UP.");
    }
    private static void expectInvalid(Runnable action) {
        try { action.run(); throw new AssertionError("Validasi harus menolak input."); }
        catch (IllegalArgumentException expected) { }
    }
}
