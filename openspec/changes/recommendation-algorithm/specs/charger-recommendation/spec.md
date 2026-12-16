# Spec Delta

## Purpose

Menyediakan rekomendasi charger yang dapat dijelaskan berdasarkan kebutuhan dan kondisi operasional EV.

## ADDED Requirements

### Requirement: Kandidat kompatibel
Sistem SHALL menyaring charger menurut konektor kendaraan, status tersedia, lokasi atau waktu tunggu, dan batas anggaran pengguna.

#### Scenario: Konektor tidak cocok
- **WHEN** charger memakai konektor yang tidak didukung kendaraan
- **THEN** charger tidak muncul sebagai kandidat rekomendasi

### Requirement: Estimasi rekomendasi
Sistem SHALL menampilkan estimasi energi, durasi, dan biaya bagi setiap kandidat valid.

#### Scenario: Pengguna memasukkan kebutuhan energi
- **WHEN** pengguna memilih kendaraan dan kebutuhan energi valid
- **THEN** sistem menghitung estimasi kandidat dengan aturan pembulatan yang dijelaskan

### Requirement: Perbandingan algoritma
Sistem SHALL membandingkan First Available dan Multi-Criteria Scoring pada skenario Fast Charger penuh serta Standard Charger tersedia.

#### Scenario: Eksperimen rekomendasi dijalankan
- **WHEN** dataset eksperimen dipilih
- **THEN** sistem menampilkan hasil kedua algoritma, skor atau alasan pilihan, dan perbedaan hasilnya
