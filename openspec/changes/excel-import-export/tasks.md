# Tasks

## 1. Layanan Excel

- [ ] 1.1 Tambahkan dependensi Apache POI di pom.xml dan verifikasi Maven clean package berhasil.
- [ ] 1.2 Implementasikan ekspor laporan aktif ke `.xlsx`; verifikasi workbook dapat dibuka dan isi/header sesuai filter pada TC-11.
- [ ] 1.3 Implementasikan impor master `.xlsx` dengan validasi seluruh row dan transaksi penyimpanan; verifikasi baris salah tidak menciptakan data parsial pada TC-10.

## 2. UI dan artefak

- [ ] 2.1 Jalankan impor/ekspor melalui SwingWorker dengan progres dan pesan error; verifikasi UI tetap responsif.
- [ ] 2.2 Buat `05_DataPengujian/Data_Import.xlsx` dan `Hasil_Export.xlsx` dari proses nyata; verifikasi keduanya siap masuk paket submit.
