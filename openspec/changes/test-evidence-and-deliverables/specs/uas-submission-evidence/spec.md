# Spec Delta

## Purpose

Menyediakan bukti pengujian dan paket berkas SmartEV yang dapat dinilai terhadap seluruh persyaratan UAS.

## ADDED Requirements

### Requirement: Bukti test case UAS
Sistem proyek SHALL mendokumentasikan input, ekspektasi, hasil aktual, dan bukti untuk TC-01 sampai TC-12.

#### Scenario: Penguji meninjau test case
- **WHEN** penguji membuka hasil pengujian
- **THEN** setiap TC memiliki status dan bukti yang dapat ditelusuri

### Requirement: Pengujian SmartEV khusus
Sistem proyek SHALL mencatat hasil konektor tidak cocok, bentrok reservasi, charger penuh, batas energi/anggaran, dan eksperimen rekomendasi.

#### Scenario: Kasus domain dijalankan
- **WHEN** kasus domain SmartEV diuji
- **THEN** hasil aktual dapat dibandingkan dengan aturan yang didokumentasikan

### Requirement: Paket pengumpulan
Sistem proyek SHALL menyediakan struktur source, database, laporan, presentasi, dan data pengujian sesuai format arsip UAS.

#### Scenario: Paket diperiksa sebelum submit
- **WHEN** checklist packaging dijalankan
- **THEN** seluruh berkas wajib tersedia dengan nama dan struktur yang sesuai
