# Tasks

## 1. Skema dan data dummy

- [x] 1.1 Buat `database/database.sql` yang membuat ulang schema `smartev` dan tabel `users`, `evs`, `chargers`, `tariffs`, serta `charging_transactions`; verifikasi semua tabel memiliki PK dan FK melalui `SHOW CREATE TABLE`.
- [x] 1.2 Tambahkan kolom domain, tipe `DECIMAL` untuk uang/energi, status yang tervalidasi, dan indeks foreign key; verifikasi insert transaksi dengan foreign key tidak valid ditolak MySQL/MariaDB.
- [x] 1.3 Isi data dummy sekurangnya 20 master dan 30 transaksi dengan variasi lokasi, konektor, status, dan histori; verifikasi `COUNT(*)` terhadap batas tersebut.
- [x] 1.4 Tambahkan skenario seed Fast Charger penuh serta Standard Charger kompatibel tersedia; verifikasi query filter konektor dan ketersediaan mengembalikan kedua kandidat dengan status berbeda.
- [x] 1.5 Dokumentasikan perintah inisialisasi ulang dan peringatan reset data di README atau dokumentasi database; verifikasi skrip dijalankan dua kali menghasilkan jumlah record yang sama.

## 2. Konfigurasi JDBC

- [x] 2.1 Buat konfigurasi JDBC terpusat pada package `com.smartev.config` yang membaca system property lalu environment variable `DB_URL`, `DB_USER`, dan `DB_PASSWORD`; verifikasi konfigurasi lengkap dapat membuka koneksi MySQL/MariaDB.
- [x] 2.2 Ganti atau delegasikan `com.smartev.Database` lama ke konfigurasi baru tanpa URL, username, atau password hardcoded; verifikasi pencarian source tidak menemukan kredensial koneksi operasional.
- [x] 2.3 Tambahkan contoh konfigurasi tanpa rahasia dan aturan ignore bila file lokal digunakan; verifikasi `git status` tidak menampilkan kredensial lokal.
- [x] 2.4 Tambahkan pemeriksaan koneksi dengan kesalahan yang dapat dibedakan untuk konfigurasi kosong, server tidak tersedia, dan login ditolak; verifikasi setiap kondisi memberi pesan aman tanpa membocorkan password.

## 3. Verifikasi dan artefak pengumpulan

- [x] 3.1 Jalankan Maven build setelah perubahan konfigurasi; verifikasi `mvn clean package` berhasil pada JDK proyek.
- [x] 3.2 Jalankan skrip pada MySQL/MariaDB target dan catat hasil count, FK, serta seed eksperimen rekomendasi; verifikasi bukti siap dipakai pada pengujian UAS.
- [x] 3.3 Siapkan `02_Database/database.sql` sebagai salinan artefak saat perakitan paket `UAS_PBO_KelompokXX_NamaProject`; verifikasi isi sama dengan skrip sumber `database/database.sql`.

## Workflow follow-up

- Terapkan change dengan `$openspec-apply-change database-schema-and-config` setelah review proposal.
- Arsipkan change setelah implementasi dan verifikasi selesai.
