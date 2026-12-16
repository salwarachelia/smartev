# Design

## Context

UI SmartEV saat ini memakai data statis dan `Database.java` memuat URL, pengguna `root`, serta password kosong di package root. Driver MySQL sudah tersedia. Lihat `proposal.md` dan delta specs untuk perilaku yang ditambahkan.

## Goals / Non-Goals

**Goals:**

- Menyediakan skema dan seed data MySQL/MariaDB yang dapat dipakai ulang pada mesin anggota kelompok.
- Memisahkan konfigurasi JDBC dari UI dan kode domain masa depan.
- Menyiapkan data relasional yang cukup untuk CRUD, transaksi, laporan, dan eksperimen rekomendasi berikutnya.

**Non-Goals:**

- Menghubungkan panel UI demo ke database.
- Membuat DAO, autentikasi, CRUD, atau logika commit/rollback reservasi.
- Membuat artefak zip `02_Database`; skrip sumber tetap berada di `database/database.sql` dan akan disalin saat perakitan paket pengumpulan.

## Decisions

### Satu skrip reset dan seed

`database/database.sql` akan membuat database `smartev`, menghapus tabel anak-ke-induk secara terukur, lalu membuat ulang skema dan seed. Ini membuat setup lokal deterministik. Alternatif migrasi inkremental tidak dipilih karena proyek masih prototipe dan belum memiliki data pengguna yang harus dipertahankan.

### Model relasional inti

Skema memakai `users`, `evs`, `chargers`, `tariffs`, dan `charging_transactions`. Kendaraan memiliki pemilik; transaksi mereferensikan kendaraan, charger, dan tarif. Nilai uang serta energi disimpan sebagai `DECIMAL`, tanggal sebagai `DATETIME`, dan status dibatasi oleh enum atau constraint yang kompatibel dengan MySQL/MariaDB. Riwayat harga tarif tersimpan melalui foreign key agar perhitungan transaksi tidak kehilangan konteksnya.

### Seed data dirancang untuk modul berikutnya

Seed memuat sekurangnya 20 total master serta 30 transaksi. Baris data mencakup konektor yang berbeda, charger Standard/Fast, kondisi online/offline/maintenance, reservasi, sesi aktif, pembatalan, dan sesi selesai. Satu skenario sengaja menempatkan Fast Charger kompatibel dalam keadaan penuh dan Standard Charger kompatibel tersedia.

### Konfigurasi runtime tanpa kredensial versi kontrol

Kelas konfigurasi baru akan membaca system property lebih dulu, lalu environment variable `DB_URL`, `DB_USER`, dan `DB_PASSWORD`; password tidak memiliki nilai default. Dokumentasi menyediakan nama variabel, bukan nilai rahasia. Alternatif file properties yang dilacak ditolak karena rawan menyimpan kredensial; file lokal dapat ditambahkan kemudian bila diperlukan dan tetap diabaikan Git.

### Batas perubahan kelas koneksi

`Database.java` lama akan diganti atau didelegasikan ke konfigurasi baru agar pemanggil masa depan memiliki satu jalur koneksi. Kegagalan konfigurasi atau `SQLException` diteruskan sebagai informasi yang dapat dipetakan UI ke dialog; pemeriksaan koneksi tidak dijalankan di EDT.

## Risks / Trade-offs

- [Skrip reset menghapus data pada schema `smartev`] → Dokumentasikan bahwa skrip hanya untuk data dummy lokal dan target schema harus ditinjau sebelum eksekusi.
- [MySQL dan MariaDB berbeda pada fitur SQL tertentu] → Gunakan DDL umum serta validasi skrip pada versi lokal yang dipakai kelompok.
- [Password environment belum diisi] → Berikan kegagalan konfigurasi yang jelas tanpa mencetak rahasia.
- [Pencegahan tabrakan reservasi tidak dapat dijamin oleh foreign key] → Implementasikan query pemeriksaan dan transaksi ACID pada change `charging-transaction`.

## Migration Plan

1. Tambahkan skrip database dan konfigurasi JDBC baru tanpa mengubah UI demo.
2. Jalankan skrip pada MySQL/MariaDB lokal dan verifikasi jumlah record serta foreign key.
3. Konfigurasikan variabel runtime pada mesin pengembang dan jalankan pemeriksaan koneksi.
4. Saat DAO tersedia, arahkan akses data ke konfigurasi baru.
5. Rollback dengan mengembalikan pemanggil ke kelas koneksi lama; data dummy dapat dibuat ulang dengan skrip.

## Open Questions

Tidak ada. Nama schema `smartev` dan konektor MySQL/MariaDB sudah ditetapkan oleh proyek dan spesifikasi.
