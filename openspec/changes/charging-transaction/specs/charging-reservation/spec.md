# Spec Delta

## Purpose

Menyediakan reservasi dan pencatatan pengisian EV yang menghitung biaya serta menjaga data tetap konsisten.

## ADDED Requirements

### Requirement: Validasi reservasi
Sistem SHALL menolak reservasi bila konektor tidak cocok, charger tidak tersedia, waktu bertabrakan, atau kebutuhan energi melampaui batas domain.

#### Scenario: Slot charger bertabrakan
- **WHEN** pengguna membuat reservasi pada charger dan rentang waktu yang telah dipesan
- **THEN** sistem menolak reservasi tanpa menyimpan data parsial

### Requirement: Perhitungan sesi
Sistem SHALL menghitung energi, estimasi durasi, dan biaya dari charger serta tarif yang dipilih.

#### Scenario: Sesi valid dibuat
- **WHEN** pengguna menyimpan transaksi pengisian valid
- **THEN** sistem menampilkan hasil perhitungan dan mencatat histori transaksi

### Requirement: Konsistensi transaksi
Sistem SHALL menyimpan transaksi dan perubahan status charger sebagai satu unit atomik.

#### Scenario: Penyimpanan gagal di tengah proses
- **WHEN** salah satu perubahan database transaksi gagal
- **THEN** sistem melakukan rollback sehingga histori dan status charger tidak berbeda
