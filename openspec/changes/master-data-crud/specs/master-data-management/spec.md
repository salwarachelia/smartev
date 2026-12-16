# Spec Delta

## Purpose

Menyediakan pengelolaan master pengguna, EV, charger, dan tarif yang dapat dicari, diurutkan, serta tersimpan aman.

## ADDED Requirements

### Requirement: CRUD master data
Sistem SHALL mengizinkan pengguna berwenang membuat, membaca, mengubah, dan menghapus master yang sesuai role.

#### Scenario: Master valid disimpan
- **WHEN** form master lengkap dan valid dikonfirmasi
- **THEN** record tersimpan dan tabel menampilkan data terbaru

### Requirement: Validasi dan duplikasi
Sistem SHALL menolak input wajib kosong, format tidak valid, dan primary key duplikat sebelum atau saat penyimpanan.

#### Scenario: Primary key sudah ada
- **WHEN** pengguna menyimpan master dengan primary key yang telah digunakan
- **THEN** sistem menolak data dan menjelaskan konflik tanpa membuat record kedua

### Requirement: Pencarian dan pengurutan
Sistem SHALL menyediakan pencarian dan pengurutan tabel master tanpa mengubah data sumber.

#### Scenario: Pengguna mencari charger
- **WHEN** pengguna memasukkan kata kunci atau memilih urutan kolom
- **THEN** tabel menampilkan baris yang sesuai dalam urutan yang dipilih
