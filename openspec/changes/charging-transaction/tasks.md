# Tasks

## 1. Aturan dan persistensi transaksi

- [x] 1.1 Implementasikan service reservasi dengan cek kompatibilitas, batas energi, status, dan bentrok waktu; verifikasi kasus tidak valid ditolak.
- [x] 1.2 Implementasikan DAO transaksi memakai setAutoCommit(false), commit, rollback, dan pemulihan koneksi; verifikasi kegagalan tidak menyisakan data parsial pada TC-09.
- [x] 1.3 Hitung energi, durasi, dan biaya memakai model Charger/Tariff; verifikasi hasil normal pada TC-08.

## 2. UI dan histori

- [x] 2.1 Tambahkan input reservasi/pengisian ke TransaksiPanel form dan dialog konfirmasi; verifikasi transaksi valid muncul pada histori dan status charger berubah.
- [x] 2.2 Jalankan test konektor tidak cocok, bentrok, charger penuh, serta boundary energi; verifikasi bukti hasil tercatat.
