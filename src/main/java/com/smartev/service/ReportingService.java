package com.smartev.service;

import com.smartev.dao.TransactionDao;
import com.smartev.model.DashboardSnapshot;
import com.smartev.model.ReportFilter;
import com.smartev.model.ReportSnapshot;
import java.sql.SQLException;

/** Aturan filter dan akses rekap operasional. */
public final class ReportingService {
    private final TransactionDao transactions = new TransactionDao();

    public DashboardSnapshot dashboard() throws SQLException { return transactions.dashboard(); }

    public ReportSnapshot report(String from, String until, String location, String status) throws SQLException {
        return transactions.report(filter(from, until, location, status));
    }

    public static ReportFilter filter(String from, String until, String location, String status) { return ReportFilter.parse(from, until, location, status); }
}
