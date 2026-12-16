# Proposal

## Why

SmartEV masih memakai data demo dalam memori; `Database.java` hanya menyediakan URL dan kredensial lokal yang belum dipakai. Aplikasi memerlukan fondasi MySQL/MariaDB yang dapat direproduksi untuk memenuhi syarat data dummy, relasi, dan akses JDBC UAS.

## What Changes

- Menyediakan `database/database.sql` sebagai satu skrip DDL dan DML dummy yang dapat dijalankan ulang pada MySQL/MariaDB.
- Membuat skema 3NF untuk pengguna, kendaraan listrik, charger, tarif, serta reservasi/pengisian dengan primary key dan foreign key.
- Mengisi sekurangnya 20 data master dan 30 transaksi representatif, termasuk status charger serta kasus data untuk fitur rekomendasi dan bentrok reservasi mendatang.
- Memindahkan detail koneksi JDBC dari kelas root ke konfigurasi terpusat yang tidak menyimpan kredensial lokal di Git.
- Menetapkan pemeriksaan koneksi dan pesan kegagalan yang dapat dipakai DAO pada perubahan berikutnya.

## Capabilities

### New Capabilities

- `database-schema`: Skema SmartEV 3NF beserta data dummy terukur dan hubungan data yang siap dipakai modul aplikasi.
- `database-connection`: Konfigurasi serta pembuatan koneksi JDBC yang aman dan konsisten untuk MySQL/MariaDB.

### Modified Capabilities

Tidak ada.

## Impact

- Menambah `database/database.sql`, package konfigurasi, dan contoh konfigurasi tanpa rahasia.
- Memindahkan atau menggantikan `src/main/java/com/smartev/Database.java` tanpa menghubungkan UI demo ke database dalam perubahan ini.
- Tidak menambah dependensi Maven; `mysql-connector-j` 9.5.0 sudah tersedia di `pom.xml`.
