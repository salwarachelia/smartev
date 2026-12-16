package com.smartev;

import com.smartev.model.ReportSnapshot;
import com.smartev.service.ReportingService;
import java.math.BigDecimal;

/** Verifikasi agregasi laporan terhadap data dummy yang telah dimuat. */
public class ReportingLiveCheck {
    public static void main(String[] args) throws Exception {
        ReportingService reports = new ReportingService();
        assert reports.dashboard().completed().sessions() == 24;
        assert reports.dashboard().completed().energyKwh().compareTo(new BigDecimal("892.50")) == 0;
        ReportSnapshot all = reports.report("", "", "Semua lokasi", "Semua status");
        assert all.summary().sessions() == 30 && all.locations().size() == 3;
        assert reports.report("", "", "Bandung", "COMPLETED").summary().sessions() == 7;
        assert reports.report("2020-01-01", "2020-01-02", "Semua lokasi", "Semua status").summary().sessions() == 0;
        System.out.println("PASS: KPI, agregasi lokasi, dan empty-state laporan database.");
    }
}
