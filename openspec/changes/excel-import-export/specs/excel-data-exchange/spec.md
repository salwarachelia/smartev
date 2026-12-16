# Spec Delta

## Purpose

Menyediakan pertukaran data Excel SmartEV yang tervalidasi dan tidak membuat antarmuka berhenti merespons.

## ADDED Requirements

### Requirement: Ekspor XLSX
Sistem SHALL mengekspor data laporan terfilter ke berkas `.xlsx` yang dapat dibuka aplikasi spreadsheet.

#### Scenario: Ekspor berhasil
- **WHEN** pengguna memilih lokasi penyimpanan yang dapat ditulis
- **THEN** sistem menghasilkan workbook berisi header dan baris sesuai filter aktif

### Requirement: Impor XLSX tervalidasi
Sistem SHALL memvalidasi struktur, tipe kolom, dan isi setiap baris sebelum data impor disimpan.

#### Scenario: Baris Excel tidak valid
- **WHEN** workbook memuat data wajib kosong atau format salah
- **THEN** sistem melaporkan baris bermasalah dan tidak menyimpan data parsial

### Requirement: Proses file asynchronous
Sistem SHALL menjalankan impor dan ekspor file besar di luar EDT serta memperbarui UI setelah proses selesai.

#### Scenario: Impor sedang berjalan
- **WHEN** pengguna memulai impor workbook
- **THEN** UI tetap dapat digambar dan menampilkan status proses sampai selesai atau gagal
