# SmartEV — Panduan Pengembangan

@C:\Users\Asus\.codex\RTK.md

## 1. Acuan dan ruang lingkup

- Acuan persyaratan tugas: `spesifikasi_proyek_uas_pbo_2026.md`. Baca dokumen tersebut sepenuhnya sebelum mengembangkan fitur.
- Studi kasus sudah dipilih: **SmartEV — Reservasi & Manajemen Pengisian EV**; tidak perlu menanyakan pilihan studi kasus lagi.
- Proyek merupakan prototipe edukasi. Gunakan data dummy saja dan deklarasikan bagian yang dibantu AI dalam laporan.
- Aturan lama yang melarang GUI Builder dan `JOptionPane`, mewajibkan tema dark navy, atau membatasi seluruh kode ke satu package sudah digantikan panduan ini.
- Tema light, warna utama `#8ACFF8`, FlatLaf, card/dialog rounded, dan scroll yang nyaman tetap mengikuti permintaan pengguna; spesifikasi tugas tidak menentukan tema gelap.
- Persyaratan di bawah merupakan target pengembangan, bukan klaim bahwa fitur sudah tersedia. Periksa kode aktual sebelum menyatakan statusnya.

## 2. Teknologi dan GUI

- Java, Apache Maven, Java Swing, dan NetBeans GUI Builder.
- Form GUI wajib memiliki pasangan `.java` dan `.form` yang sinkron dan dapat dibuka pada tab Design NetBeans. Jangan membuat `.form` kosong hanya untuk memenuhi keberadaan file.
- Pertahankan metadata GUI Builder dan blok generated code. Tempatkan logika bisnis di luar `initComponents()` dan event handler hanya memanggil service.
- Verifikasi kompatibilitas form melalui NetBeans; keberhasilan kompilasi saja tidak membuktikan form dapat diedit melalui GUI Builder.
- Gunakan JDK yang kompatibel dengan NetBeans dan Maven; periksa versi proyek aktual sebelum mengubah target JDK.
- MySQL/MariaDB melalui JDBC (`Connection`, `PreparedStatement`, `ResultSet`).
- Apache POI (`poi`, `poi-ooxml`) untuk impor dan ekspor `.xlsx`. CSV boleh dipertahankan sebagai tambahan, bukan pengganti Excel.
- Grafik harus dinamis berdasarkan data database. Komponen custom Swing Graphics diperbolehkan oleh bagian 2 spesifikasi; JFreeChart dapat dipakai bila diperlukan. Bagian 9 menyebut dependensi grafik, sehingga dokumentasikan pilihan custom bila digunakan.
- Pusatkan tema melalui `Theme.java`; pertahankan FlatLaf dan gunakan ikon, tipografi, serta warna secara konsisten.
- Gunakan `JOptionPane` untuk dialog konfirmasi sesuai spesifikasi. `Dialog.java` dapat tetap menjadi pembungkus terpusat dengan styling FlatLaf; larangan lama terhadap `JOptionPane` tidak berlaku.
- Pertahankan lima menu utama: Dashboard, Data, Transaksi, Rekomendasi, Laporan. Login merupakan halaman terpisah.

## 3. Struktur dan OOP wajib

Gunakan root package `com.smartev` dengan pemisahan tanggung jawab:

```text
src/main/java/com/smartev/
    Main.java
    model/       # Entitas dan hierarki bisnis
    dao/         # Akses SQL
    service/     # Aturan bisnis, transaksi, rekomendasi, Excel
    view/        # JFrame/JPanel beserta pasangan .form
    config/      # Konfigurasi koneksi
    util/        # Theme, Dialog, utilitas bersama sesuai kebutuhan
src/main/resources/icons/
src/test/java/com/smartev/
database/database.sql
```

- Inspeksi struktur aktual sebelum memindahkan atau membuat file. Migrasikan bertahap, perbarui package/import, dan hindari kelas duplikat atau direktori kosong yang tidak diperlukan.
- Minimal lima kelas fungsional buatan sendiri di luar kelas `JFrame` dan koneksi.
- Atribut model `private`, getter/setter dan validasi yang tepat; gunakan `public`/`protected` secara proporsional.
- Terapkan constructor berparameter dan overloading, casting yang relevan, serta wrapper seperti `Integer` dan `Double`.
- Gunakan `BigDecimal` untuk nilai mata uang dan aturan pembulatan yang jelas.
- Hierarki bisnis: superclass `Charger` dengan subclass `StandardCharger` dan `FastCharger`; gunakan overriding dan pemanggilan `super`.
- Minimal satu `abstract class` dan satu interface buatan sendiri yang digunakan dalam logika bisnis. `Charger` dapat menjadi abstract superclass.
- Tunjukkan polymorphism runtime melalui referensi superclass/interface. Pewarisan komponen Swing saja tidak memenuhi persyaratan bisnis.
- Gunakan array dan `ArrayList` untuk koleksi objek aplikasi, percabangan, perulangan, dan validasi input.
- Tangani exception pada validasi, database, dan File I/O; gunakan try-with-resources untuk resource yang harus ditutup.
- Gunakan `SwingWorker` atau mekanisme asynchronous setara untuk query berat, Excel, dan kalkulasi berat; perbarui komponen Swing di EDT.

## 4. Database dan keamanan

- Sediakan `database/database.sql` berisi DDL dan DML dummy; minimal empat tabel berelasi dengan Primary Key, Foreign Key, dan normalisasi 3NF.
- Entitas master SmartEV mencakup pengguna, kendaraan listrik, charger, dan tarif; tambahkan tabel transaksi/reservasi sesuai kebutuhan relasi.
- Minimal 20 record master secara keseluruhan dan 30 record transaksi representatif.
- Implementasikan `SELECT`, `INSERT`, `UPDATE`, `DELETE`, `JOIN`, serta agregasi seperti `SUM`, `COUNT`, dan `AVG` sesuai kebutuhan fitur.
- Gunakan `PreparedStatement` dengan parameter untuk input query, validasi sebelum query, dan penanganan duplikasi/FK yang ramah pengguna.
- Simpan password sebagai hash yang aman, misalnya BCrypt atau hash bersalt; jangan simpan password plaintext atau kredensial lokal dalam Git.
- Transaksi multi-langkah wajib memakai `setAutoCommit(false)`, `commit()`, dan `rollback()`; pastikan resource ditutup dan status koneksi dipulihkan bila dipakai ulang.
- Tolak reservasi bentrok dan charger yang tidak tersedia dengan pemeriksaan konsisten dalam transaksi database.

## 5. Fitur wajib

| Modul | Target implementasi |
| --- | --- |
| Login | Autentikasi database dengan hash password dan pembatasan akses berdasarkan role. |
| Dashboard | KPI dari data aplikasi/database dan minimal satu grafik dinamis. |
| Data | CRUD pengguna, kendaraan listrik, charger, dan tarif; pencarian, sorting, validasi input serta Primary Key duplikat. |
| Transaksi | Reservasi/pengisian, validasi aturan domain, perhitungan otomatis, pencatatan histori, serta commit/rollback. |
| Rekomendasi | Kompatibilitas konektor, estimasi energi (kWh), durasi dan biaya; rekomendasi berdasarkan kompatibilitas, ketersediaan, waktu tunggu dan anggaran. |
| Laporan | Filter dinamis, rekapitulasi database, ekspor dan impor `.xlsx` dengan validasi sebelum penyimpanan. |

- Smart Feature wajib menyediakan eksperimen **First Available vs Multi-Criteria Scoring** saat Fast Charger penuh tetapi Standard Charger tersedia.
- Jelaskan rumus, bobot, batas input, aturan pembulatan, dan hasil simulasi manual agar algoritma dapat diuji.
- Pertahankan fungsi existing yang masih relevan selama migrasi. Labeli data demo/placeholder dengan jelas; jangan menyamarkannya sebagai integrasi database.

## 6. Maven, Git, dan kualitas kode

- Semua dependensi dikelola di `pom.xml`; gunakan dependensi wajib dan hindari library tambahan yang tidak dibutuhkan.
- Jangan commit output build, `.class`, log, kredensial, atau konfigurasi IDE privat.
- Pertahankan `.gitignore` untuk `target/`, `build/`, `dist/`, `*.class`, `*.log`, `nbproject/private/`, `.idea/`, `.vscode/`, dan `.env`.
- Kode harus mudah dipahami pemula; hindari abstraksi di luar kebutuhan tugas.
- Sertakan deklarasi package dan seluruh import yang benar. Jangan memberikan potongan kode yang tidak dapat dikompilasi tanpa konteks.
- Bila memberikan kode melalui jawaban, sertakan file revisi lengkap jika praktis. Jelaskan file yang berubah dan dependensi tambahan.

## 7. Pengujian dan verifikasi

- Setelah perubahan kode, periksa kompilasi dan jalankan Maven build yang sesuai.
- Verifikasi tampilan GUI, tab Design `.form`, navigasi, tombol, dialog konfirmasi/error, konsistensi tema, dan responsivitas scroll.
- Jalankan serta dokumentasikan black-box testing berikut:

| Skenario | Hasil yang harus diverifikasi |
| --- | --- |
| TC-01 | Login valid masuk sesuai role. |
| TC-02 | Login tidak valid ditolak dengan pesan jelas. |
| TC-03 | Tambah master valid tersimpan di DB dan tabel refresh. |
| TC-04 | Input kosong/tidak valid ditolak sebelum akses DB. |
| TC-05 | Primary Key duplikat ditolak dengan ramah. |
| TC-06 | Update master tersimpan akurat. |
| TC-07 | Delete berhasil atau ditolak sesuai Foreign Key. |
| TC-08 | Transaksi normal menghitung dengan benar dan memperbarui status domain serta histori. |
| TC-09 | Transaksi tidak valid/gagal ditolak atau rollback tanpa data parsial. |
| TC-10 | Impor `.xlsx` tervalidasi dan tersimpan melalui `SwingWorker`. |
| TC-11 | Ekspor `.xlsx` dapat dibuka tanpa korup. |
| TC-12 | Rekomendasi dan perbandingan algoritma sesuai aturan serta simulasi manual. |

- Tambahkan pengujian khusus SmartEV: konektor tidak cocok, bentrok reservasi, charger penuh, batas energi/anggaran, serta First Available vs Multi-Criteria Scoring.
- Uji boundary value dan kegagalan koneksi database.
- Catat input, ekspektasi, hasil aktual, dan bukti pengujian. Jangan menyatakan fitur berhasil atau syarat terpenuhi tanpa verifikasi; sebutkan pemeriksaan yang belum dijalankan.

## 8. Berkas pengumpulan

Batas pengumpulan sesuai spesifikasi: **17 Desember 2026 pukul 20.00 WIB**.
Nama arsip: `UAS_PBO_KelompokXX_NamaProject.zip`; ganti identitas kelompok sesuai data pengguna, jangan mengarangnya.

```text
UAS_PBO_KelompokXX_NamaProject/
    01_SourceCode/       # Proyek Maven, .java/.form, resources/icons
    02_Database/         # database.sql beserta data dummy wajib
    03_Laporan/          # Laporan_Project.docx dan .pdf, A4, 20–35 halaman
    04_Presentasi/       # Presentasi_UAS.pptx, maksimal 10 slide, demo 10 menit
    05_DataPengujian/    # Data_Import.xlsx, Hasil_Export.xlsx, Hasil_Pengujian.pdf
```

- Susunan ini berlaku untuk paket pengumpulan; jangan memindahkan root proyek kerja hanya untuk membuat arsip sebelum diperlukan.
- Laporan mencakup deklarasi bantuan AI dan penggunaan data dummy.

## 9. Alur kerja agen

1. Baca `AGENTS.md`, aturan RTK, dan spesifikasi tugas; inspeksi repository serta `pom.xml`.
2. Inspeksi `Main.java`, `Theme.java`, `Dialog.java`, dan file terkait permintaan pada lokasi aktualnya.
3. Bedakan fitur existing, demo, dan bagian yang belum dibuat; pahami permintaan terbaru sebelum mengedit.
4. Untuk pengembangan aplikasi, urutkan pekerjaan: skema database/data dummy, dependensi, model OOP, DAO/service, GUI Builder/worker, lalu pengujian dan dokumentasi.
5. Kerjakan hanya lingkup yang diminta. Perubahan panduan ini tidak berarti seluruh fitur harus dibuat sekaligus.
6. Jelaskan perubahan secara singkat, gunakan komponen existing, dan minta klarifikasi hanya bila persyaratan penting benar-benar ambigu.
