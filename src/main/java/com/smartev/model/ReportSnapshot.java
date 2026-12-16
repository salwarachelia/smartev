package com.smartev.model;

import java.util.List;

/** Rekap, seri grafik, dan baris lokasi untuk satu filter laporan. */
public record ReportSnapshot(ReportSummary summary, List<LocationReport> locations,
        List<Integer> energySeries, List<Integer> revenueSeries, List<String> availableLocations) {
}
