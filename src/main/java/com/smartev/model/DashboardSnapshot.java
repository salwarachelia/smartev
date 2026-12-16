package com.smartev.model;

import java.util.List;
import java.util.Map;

/** Data sekali-muat untuk Dashboard agar view tidak mengakses DAO. */
public record DashboardSnapshot(long chargers, long locations, long onlineChargers,
        ReportSummary completed, Map<String, Long> chargerStatuses,
        List<Integer> sessionSeries, List<Integer> energySeries, List<Object[]> recentTransactions) {
}
