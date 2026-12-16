# Spec Delta

## Purpose

Menyediakan login database aman dan pembatasan akses SmartEV berdasarkan role pengguna dummy.

## ADDED Requirements

### Requirement: Login tervalidasi
Sistem SHALL mengizinkan akses hanya ketika identitas dan password hash cocok dengan pengguna aktif di database.

#### Scenario: Login valid
- **WHEN** pengguna memasukkan kredensial valid
- **THEN** sistem membuka ruang kerja sesuai role pengguna

#### Scenario: Login tidak valid
- **WHEN** identitas atau password tidak cocok
- **THEN** sistem menolak login dengan pesan umum tanpa mengungkap password atau detail akun

### Requirement: Otorisasi role
Sistem SHALL membatasi menu atau aksi administratif menurut role sesi pengguna.

#### Scenario: Operator membuka aplikasi
- **WHEN** pengguna berrole operator berhasil login
- **THEN** aksi khusus admin tidak dapat dijalankan

### Requirement: Logout mengakhiri sesi
Sistem SHALL menghapus konteks pengguna aktif saat logout dikonfirmasi.

#### Scenario: Pengguna logout
- **WHEN** pengguna menyetujui logout
- **THEN** aplikasi kembali ke halaman login tanpa mempertahankan akses role sebelumnya
