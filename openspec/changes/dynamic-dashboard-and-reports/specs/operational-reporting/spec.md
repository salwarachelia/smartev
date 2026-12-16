# Spec Delta

## Purpose

Menyajikan dashboard dan laporan SmartEV dari data database yang dapat difilter serta direkapitulasi.

## ADDED Requirements

### Requirement: KPI dan grafik dinamis
Sistem SHALL mengambil KPI serta sedikitnya satu grafik dari agregasi transaksi dan charger yang tersimpan.

#### Scenario: Data transaksi berubah
- **WHEN** transaksi selesai baru tersimpan
- **THEN** dashboard setelah muat ulang menampilkan KPI dan grafik yang mencerminkan data terbaru

### Requirement: Filter laporan
Sistem SHALL memfilter rekap laporan berdasarkan periode, lokasi, dan status yang didukung.

#### Scenario: Filter periode diterapkan
- **WHEN** pengguna memilih rentang tanggal valid
- **THEN** tabel dan total laporan hanya memakai transaksi dalam rentang tersebut

### Requirement: Rekap agregat
Sistem SHALL menampilkan total sesi, energi, pendapatan, dan metrik rata-rata yang relevan.

#### Scenario: Tidak ada data pada filter
- **WHEN** filter tidak memiliki transaksi cocok
- **THEN** sistem menampilkan rekap nol atau keadaan kosong tanpa gagal
