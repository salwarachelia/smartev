# Spec Delta

## Purpose

Menyediakan basis data SmartEV yang konsisten, dapat diisi ulang, dan siap mendukung fitur reservasi serta pengisian EV.

## ADDED Requirements

### Requirement: Skema SmartEV ternormalisasi
Sistem SHALL menyediakan satu skrip SQL yang membuat basis data SmartEV dengan tabel pengguna, kendaraan listrik, charger, tarif, dan transaksi reservasi/pengisian yang berelasi melalui primary key dan foreign key.

#### Scenario: Skrip dijalankan pada basis data kosong
- **WHEN** pengembang menjalankan skrip pada MySQL atau MariaDB yang didukung
- **THEN** seluruh tabel SmartEV dan relasinya tersedia tanpa langkah SQL tambahan

### Requirement: Integritas data transaksi
Sistem SHALL menolak transaksi yang merujuk pengguna, kendaraan, charger, atau tarif yang tidak ada serta menyimpan status transaksi yang mendukung reservasi, sesi berjalan, selesai, dan dibatalkan.

#### Scenario: Referensi induk tidak valid
- **WHEN** proses mencoba menyimpan transaksi dengan foreign key yang tidak tersedia
- **THEN** basis data menolak penyimpanan tersebut tanpa menciptakan transaksi parsial

### Requirement: Data dummy representatif
Sistem SHALL memuat sekurangnya 20 record master dan 30 record transaksi dummy yang memiliki variasi lokasi, konektor, tarif, status charger, dan status transaksi.

#### Scenario: Data demo selesai dimuat
- **WHEN** skrip selesai dijalankan
- **THEN** kuantitas record master dan transaksi memenuhi batas minimum spesifikasi UAS

### Requirement: Dataset eksperimen rekomendasi
Sistem SHALL memuat data dummy yang menggambarkan Fast Charger penuh dan Standard Charger kompatibel yang masih tersedia pada lokasi atau rentang waktu yang sama.

#### Scenario: Dataset dipakai oleh rekomendasi mendatang
- **WHEN** algoritma rekomendasi mencari charger kompatibel pada kondisi eksperimen
- **THEN** data menyediakan kandidat Fast Charger tidak tersedia dan kandidat Standard Charger tersedia untuk dibandingkan

### Requirement: Skrip dapat dijalankan ulang
Sistem SHALL mendokumentasikan atau menjalankan inisialisasi dengan hasil deterministik sehingga data dummy tidak berduplikasi ketika pengembang menyiapkan ulang basis data lokal.

#### Scenario: Basis data diinisialisasi ulang
- **WHEN** pengembang menjalankan prosedur inisialisasi sesuai dokumentasi pada database SmartEV lama
- **THEN** skema dan data dummy kembali ke kondisi awal yang sama
