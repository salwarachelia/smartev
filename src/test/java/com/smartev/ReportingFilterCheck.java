package com.smartev;

import com.smartev.model.ReportFilter;

/** Pemeriksaan validasi filter tanpa server database. */
public class ReportingFilterCheck {
    public static void main(String[] args) {
        ReportFilter empty = ReportFilter.parse("", "", "Semua lokasi", "Semua status");
        assert empty.from() == null && empty.until() == null && empty.location() == null && empty.status() == null;
        try { ReportFilter.parse("2026-12-18", "2026-12-17", "Bandung", "COMPLETED"); throw new AssertionError("Rentang terbalik diterima"); }
        catch (IllegalArgumentException expected) { }
        try { ReportFilter.parse("17-12-2026", "", "", ""); throw new AssertionError("Tanggal salah diterima"); }
        catch (IllegalArgumentException expected) { }
        System.out.println("PASS: filter laporan kosong, tanggal, dan status tervalidasi.");
    }
}
