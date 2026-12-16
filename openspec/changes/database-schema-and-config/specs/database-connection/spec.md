# Spec Delta

## Purpose

Menyediakan koneksi JDBC SmartEV yang konsisten tanpa menyimpan kredensial basis data lokal pada kode atau repositori.

## ADDED Requirements

### Requirement: Konfigurasi koneksi tanpa rahasia di Git
Sistem SHALL mengambil URL, pengguna, dan password koneksi MySQL/MariaDB dari konfigurasi runtime atau lingkungan lokal, dan SHALL NOT menyimpan password operasional dalam source code atau berkas yang dilacak Git.

#### Scenario: Proyek dibagikan ke anggota lain
- **WHEN** anggota baru melakukan clone repositori
- **THEN** repositori tidak menyediakan kredensial database operasional dan anggota dapat memasukkan konfigurasi lokalnya sendiri

### Requirement: Koneksi JDBC terpusat
Sistem SHALL menyediakan satu mekanisme konfigurasi yang menghasilkan koneksi JDBC baru untuk DAO tanpa menduplikasi URL atau kredensial pada kelas aplikasi.

#### Scenario: DAO meminta koneksi
- **WHEN** layanan akses data membutuhkan koneksi database
- **THEN** layanan memperoleh koneksi dari konfigurasi terpusat yang sama

### Requirement: Kegagalan koneksi dapat ditangani
Sistem SHALL mengembalikan informasi kegagalan yang dapat dibedakan ketika konfigurasi tidak lengkap, server tidak tersedia, atau autentikasi database ditolak.

#### Scenario: Server database tidak berjalan
- **WHEN** aplikasi memeriksa koneksi ke server yang tidak tersedia
- **THEN** pemeriksaan gagal tanpa menghentikan UI secara paksa dan menyediakan pesan yang dapat ditampilkan kepada pengguna
