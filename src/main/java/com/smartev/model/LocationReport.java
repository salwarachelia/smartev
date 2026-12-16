package com.smartev.model;

import java.math.BigDecimal;

/** Rekap transaksi untuk satu lokasi charger. */
public record LocationReport(String location, long sessions, BigDecimal energyKwh, BigDecimal revenue) {
}
