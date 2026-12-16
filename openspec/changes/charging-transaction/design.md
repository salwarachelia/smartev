# Design

## Context

Transaksi demo belum menerima input atau memakai database.

## Goals / Non-Goals

**Goals:** service reservasi, validasi, perhitungan BigDecimal, DAO atomik, dan UI transaksi.

**Non-Goals:** optimasi rekomendasi multi-kriteria.

## Decisions

- Service mengunci alur: validasi, cek bentrok, insert transaksi, update charger, commit/rollback.
- Pemeriksaan bentrok memakai charger dan interval waktu di dalam transaksi database.
- Dialog konfirmasi berjalan setelah kalkulasi dan sebelum simpan.

## Risks / Trade-offs

- [Race condition reservasi] → cek ulang sebelum insert dalam koneksi yang sama.
