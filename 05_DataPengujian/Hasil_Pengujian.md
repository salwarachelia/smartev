# Hasil Pengujian SmartEV

Tanggal verifikasi: 17 Desember 2026. Semua data yang diuji adalah data dummy lokal. Status `GAGAL` berarti bukti aktual tidak memenuhi ekspektasi; status itu tidak diubah menjadi lulus.

## Lingkungan

| Item | Nilai |
| --- | --- |
| Java/Maven | JDK release 21; Maven package berhasil |
| Database | MySQL lokal `smartev`, konfigurasi `database.local.properties` |
| Data awal | `database/database.sql`: 25 master, 30 transaksi dummy |
| Perintah build | `mvn package -DskipTests` |
| Perintah check | `java -ea -cp target/classes;target/test-classes;<classpath Maven> com.smartev.<Check>` |

## Matriks TC-01 sampai TC-12

| ID | Input / langkah | Expected | Actual | Status | Bukti |
| --- | --- | --- | --- | --- | --- |
| TC-01 | Login `admin.smartev/admin123`, lalu `rina.putri/operator123` | Role ADMIN/OPERATOR terbaca | Kedua login diterima dan role sesuai | LULUS | `LiveDatabaseCheck`: `PASS: TC-01...` |
| TC-02 | Login `admin.smartev/salah` | Akses ditolak | `SecurityException` tertangkap test | LULUS | `LiveDatabaseCheck` |
| TC-03 | Tambah user, EV, charger, tarif uji | Data tersimpan dan dapat dicari | Semua record ada di daftar sebelum cleanup | LULUS | `LiveDatabaseCheck` |
| TC-04 | Charger tanpa ID; filter tanggal invalid | Ditolak sebelum DB | Validasi model dan filter menolak | LULUS | `AuthenticationAndMasterCheck`, `ReportingFilterCheck` |
| TC-05 | Tambah charger ID yang sama | Duplikasi ditolak ramah | `SQLException` tertangkap, pesan berisi `digunakan` | LULUS | `LiveDatabaseCheck` |
| TC-06 | Ubah charger uji ke FAST/MAINTENANCE | Perubahan tersimpan | Nama `Charger Uji Update` ditemukan | LULUS | `LiveDatabaseCheck` |
| TC-07 | Hapus user yang masih memiliki EV | Ditolak oleh FK | `SQLException` tertangkap, pesan berisi `dipakai` | LULUS | `LiveDatabaseCheck` |
| TC-08 | Buat reservasi 10 kWh di CHG-001 | Total dan durasi positif, histori tersimpan | Reservasi awal ditolak `Jadwal charger bentrok` | GAGAL | `ReservationLiveCheck`, stack trace 17-12-2026 |
| TC-09 | Bentrok, energi 72.61 kWh, konektor TYPE2 | Ditolak/rollback | Tidak tercapai karena langkah TC-08 gagal lebih dulu | BLOCKED | `ReservationLiveCheck` |
| TC-10 | Impor XLSX berisi dua charger ID sama | Seluruh impor rollback | Tidak ada `CHG-XLSX-T` sesudah gagal | LULUS | `ExcelImportLiveCheck`: `PASS: TC-10 rollback impor XLSX.` |
| TC-11 | Ekspor XLSX dan parse angka invalid | XLSX valid; input invalid ditolak | Check lulus; hanya ada warning Log4j provider | LULUS | `ExcelServiceCheck`: `PASS: TC-11 dan validasi file TC-10.` |
| TC-12 | Request CCS2 Jakarta, 20 kWh, Rp200.000, 2026-12-16 18:30 | First Available CHG-001; scoring CHG-002 | Hasil sesuai seed dan hitungan manual | LULUS | `RecommendationLiveCheck` |

## Kasus SmartEV dan Boundary

| Kasus | Input | Actual | Status | Bukti |
| --- | --- | --- | --- | --- |
| Konektor tidak cocok | EV CCS2 ke CHG-005 TYPE2 | Ditulis di `ReservationLiveCheck`, belum dieksekusi karena bentrok awal | BLOCKED | `ReservationLiveCheck:20` |
| Bentrok reservasi | Dua request CHG-001 pada waktu sama | Request pertama sudah bentrok record existing | GAGAL | `ReservationLiveCheck:17` |
| Charger penuh | CHG-002 ditempati 18:00-20:00 | Wait fast 90 menit; CHG-001 wait 0 | LULUS | `RecommendationLiveCheck` |
| Batas energi | EV-001 72.60 kWh, request 72.61 kWh | Skenario ada, belum tercapai karena bentrok awal | BLOCKED | `ReservationLiveCheck:20` |
| Batas anggaran | Anggaran Rp200.000, energi 20 kWh | Dua kandidat berada dalam anggaran pada seed | LULUS | `RecommendationLiveCheck` |
| First Available vs score | Fast penuh, Standard tersedia | First Available `CHG-001`; score `CHG-002` | LULUS | `RecommendationLiveCheck` |
| Tanggal laporan | akhir lebih kecil dari awal / format salah | Ditolak | LULUS | `ReportingFilterCheck` |
| Kegagalan koneksi | Test konfigurasi kosong | Gagal di assertion karena file lokal mengisi konfigurasi | GAGAL | `DatabaseConfigCheck:21` |

## Rincian Hasil Check

Lulus: `DomainModelCheck`, `SecurityAndMasterCheck`, `AuthenticationAndMasterCheck`, `ReportingFilterCheck`, `RecommendationServiceCheck`, `ExcelServiceCheck`, `LiveDatabaseCheck`, `ExcelImportLiveCheck`, `RecommendationLiveCheck`, `ReportingLiveCheck`.

Gagal: `DatabaseConfigCheck` (konfigurasi lokal tidak diisolasi), `ReservationLiveCheck` (waktu memakai `LocalDateTime.now()` dan bertabrakan dengan data lokal). Warning `Log4j API could not find a logging provider` muncul saat pemeriksaan Excel; tidak menggagalkan proses XLSX.

## Tindak Lanjut Sebelum Submit

1. Ubah test konfigurasi agar `database.local.properties` tidak ikut terbaca saat skenario konfigurasi kosong.
2. Pilih slot reservasi yang dipastikan kosong atau isolasi data test, lalu jalankan ulang TC-08 dan TC-09.
3. Setelah semua hasil nyata tersedia, konversi dokumen ini sendiri ke PDF bila diperlukan pengumpulan. PDF tidak dibuat oleh change ini atas permintaan pengguna.
