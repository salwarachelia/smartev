package com.smartev.model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Set;

/** Filter laporan operasional; nilai null berarti tanpa batas. */
public record ReportFilter(LocalDate from, LocalDate until, String location, String status) {
    private static final Set<String> STATUSES = Set.of("RESERVED", "IN_PROGRESS", "COMPLETED", "CANCELLED");

    public static ReportFilter parse(String from, String until, String location, String status) {
        LocalDate start = date(from, "Tanggal mulai");
        LocalDate end = date(until, "Tanggal akhir");
        if (start != null && end != null && start.isAfter(end)) throw new IllegalArgumentException("Tanggal mulai tidak boleh melewati tanggal akhir.");
        String safeStatus = status == null || status.isBlank() || "Semua status".equals(status) ? null : status;
        if (safeStatus != null && !STATUSES.contains(safeStatus)) throw new IllegalArgumentException("Status laporan tidak dikenal.");
        return new ReportFilter(start, end, location == null || location.isBlank() || "Semua lokasi".equals(location) ? null : location, safeStatus);
    }

    private static LocalDate date(String value, String label) {
        if (value == null || value.isBlank()) return null;
        try { return LocalDate.parse(value); }
        catch (DateTimeParseException exception) { throw new IllegalArgumentException(label + " harus memakai format yyyy-MM-dd."); }
    }
}
