# Project Specification: Ujian Akhir Semester (UAS) - Pemrograman Berorientasi Objek (PBO) 2026

> **AI Agent Context & Directive:**
> Dokumen ini berisi spesifikasi teknis, arsitektural, dan fungsional lengkap untuk pengembangan prototipe aplikasi desktop berbasis Java. Gunakan spesifikasi ini sebagai *Single Source of Truth* dalam merancang struktur proyek, skema database, implementasi kode OOP, antarmuka pengguna (GUI), fitur cerdas (*Smart Feature*), serta skenario pengujian.

---

## 1. Informasi Administratif & Metadata
- **Institusi:** Program Studi Teknik Informatika, Departemen Teknik Elektronika, Fakultas Teknik, Universitas Negeri Padang (2026)
- **Dosen Pengampu:** Drs. Denny Kurniadi, M.Kom.
- **Seksi:** `202613430076` & `202613430077` (Jumat)
- **Batas Pengumpulan:** Kamis, 17 Desember 2026 | 20.00 WIB
- **Format Penamaan Arsip:** `UAS_PBO_KelompokXX_NamaProject.zip`

### Kebijakan Etika & Penggunaan AI
- AI diperbolehkan sebagai alat bantu pengembangan; bagian yang dibantu AI **wajib dideklarasikan** dalam laporan.
- Gunakan **data dummy** secara eksklusif (dilarang menggunakan data pribadi/rahasia).
- Aplikasi bersifat **prototipe edukasi**, bukan untuk pengambilan keputusan profesional/medis/finansial nyata.

---

## 2. Tech Stack & Lingkungan Pengembangan
AI Agent **wajib** menggunakan konfigurasi dan teknologi berikut:
- **Bahasa Pemrograman:** Java (JDK kompatibel dengan NetBeans & Maven)
- **Build Tool:** Apache Maven (`pom.xml`)
- **GUI Framework:** Java Swing dengan NetBeans GUI Builder (wajib menyertakan pasangan file `.java` dan `.form`)
- **Database & Konektivitas:** MySQL / MariaDB via JDBC (`Connection`, `PreparedStatement`, `ResultSet`)
- **File I/O (Excel):** Apache POI (untuk fitur Impor dan Ekspor `.xlsx`)
- **Visualisasi Data:** Library grafik Java (misal: JFreeChart atau komponen custom Swing Graphics) yang dinamis berdasarkan data database.

---

## 3. Arsitektur & Ketentuan Teknis OOP (Wajib)
Struktur kode harus menerapkan arsitektur modular (*Separation of Concerns*) dengan pemisahan package yang jelas: `model`, `dao`, `service`, `view`, dan `config`/`util`.

### Checklist Implementasi OOP:
1. **Modularitas & Class:** Minimal **5 class fungsional buatan sendiri** di luar class `JFrame` dan class `Koneksi`.
2. **Encapsulation:** Seluruh atribut model bersifat `private` dengan *getter/setter* dan validasi yang tepat; penggunaan `public` dan `protected` secara proporsional.
3. **Constructor & Casting:** Implementasi constructor berparameter/overloading, serta penggunaan *type casting* dan *Wrapper Class* (`Integer`, `Double`, `BigDecimal` khusus untuk nilai mata uang).
4. **Inheritance, Overriding, & `super`:** Minimal **1 Superclass bisnis** dan **2 Subclass relevan** yang mengimplementasikan *method overriding* dan pemanggilan `super` (Catatan: `extends JFrame` tidak dihitung sebagai pemenuhan syarat ini).
5. **Abstraction:** Minimal **1 `abstract class`** dan **1 `interface`** buatan sendiri yang diimplementasikan dalam logika bisnis.
6. **Polymorphism:** Penggunaan referensi superclass/interface untuk mengeksekusi perilaku berbeda secara dinamis saat runtime.
7. **Collections & Control Flow:** Penggunaan `Array` dan `ArrayList` untuk pengelolaan koleksi objek, disertai percabangan, pengulangan, dan validasi input.
8. **Exception Handling:** Penanganan eksepsi (`try-catch-finally` / *try-with-resources*) pada validasi input, transaksi database, dan operasi File I/O.
9. **Multithreading:** Implementasi `SwingWorker` (atau mekanisme *asynchronous* setara) untuk proses berat (impor/ekspor Excel, query kompleks, kalkulasi algoritma) agar UI thread (EDT) tetap responsif.

---

## 4. Spesifikasi Database & Keamanan Data
- **Skema Relasional:** Minimal **4 tabel berelasi** (memiliki Primary Key & Foreign Key) yang telah dinormalisasi hingga **3NF**.
- **Operasi SQL:** Mencakup `SELECT`, `INSERT`, `UPDATE`, `DELETE`, `JOIN`, dan fungsi agregasi (`SUM`, `COUNT`, `AVG`, dll.).
- **Manajemen Transaksi (ACID):** Wajib menerapkan `conn.setAutoCommit(false)`, `conn.commit()`, dan `conn.rollback()` pada operasi transaksi multi-langkah yang membutuhkan konsistensi data.
- **Keamanan:**
  - Wajib menggunakan `PreparedStatement` (*parameterized query*) untuk mencegah SQL Injection.
  - Password pengguna di database wajib di-hash (misal: SHA-256 atau BCrypt).
  - Validasi input sisi klien sebelum eksekusi query.
- **Volume Data Uji (Dummy):**
  - Minimal **20 record** data master secara keseluruhan.
  - Minimal **30 record** data transaksi yang representatif.

---

## 5. Spesifikasi Antarmuka Pengguna (Minimal Views)
Setiap halaman GUI harus memiliki navigasi yang konsisten, ikon, dialog konfirmasi (`JOptionPane`), serta tipografi dan palet warna yang seragam:

| Halaman / Modul | Fungsionalitas Wajib |
| :--- | :--- |
| **1. Login** | Autentikasi pengguna berbasis database (hash password) dan pembatasan hak akses (*role-based access*). |
| **2. Dashboard** | Ringkasan metrik/statistik utama (KPI) dan minimal **1 grafik dinamis** yang ditarik langsung dari data aplikasi. |
| **3. Data Master** | Operasi CRUD penuh, fitur pencarian (*search*), pengurutan (*sorting*), dan validasi duplikasi Primary Key. |
| **4. Transaksi** | Pemrosesan logika bisnis inti, validasi aturan domain, perhitungan otomatis, dan manajemen *commit/rollback*. |
| **5. Smart Feature** | Antarmuka interaktif untuk menjalankan algoritma rekomendasi, klasifikasi, prioritas, atau alokasi (termasuk simulasi perbandingan alternatif). |
| **6. Laporan** | Filter data dinamis, rekapitulasi, **Ekspor ke Excel (`.xlsx`)**, dan fitur **Impor dari Excel (`.xlsx`)** dengan validasi sebelum masuk ke database. |

---

## 6. Katalog Studi Kasus & Fokus Algoritmik
*Pilih salah satu studi kasus di bawah ini sebagai konteks domain aplikasi yang akan dibangun:*

### Klaster A: Healthcare Technology
1. **`SmartBed` (Manajemen Tempat Tidur RS)**
   - **Master:** Pasien, Ruangan, Tempat Tidur, Kelas Pelayanan.
   - **Inheritance:** `RuangRawat` $\rightarrow$ `KelasReguler`, `KelasVIP`.
   - **Algoritma & Smart Feature:** Pencarian bed, hitung durasi inap & tarif, pencegahan alokasi ganda (*double booking*), rekomendasi bed berdasarkan kelas, anggaran, dan ketersediaan.
   - **Eksperimen:** Bandingkan *First Available* vs *Pemeringkatan Kelas/Biaya* saat kelas utama penuh.
2. **`SmartPharma` (Pengendalian Persediaan Farmasi)**
   - **Master:** Obat, Kategori, Pemasok, Batch Obat.
   - **Inheritance:** `ProdukFarmasi` $\rightarrow$ `ObatTablet`, `ObatCair`, `AlatKesehatan`.
   - **Algoritma & Smart Feature:** Algoritma FEFO (*First-Expired, First-Out*), cek stok minimum, filter batch layak (non-expired), rekomendasi batch keluar & prioritas *restock*.
   - **Eksperimen:** Bandingkan FIFO vs FEFO pada kasus permintaan lintas batch dan adanya batch kedaluwarsa.
3. **`SmartMedLab` (Penjadwalan Pemeriksaan Lab)**
   - **Master:** Pasien, Jenis Pemeriksaan, Alat Lab, Petugas.
   - **Inheritance:** `Pemeriksaan` $\rightarrow$ `Hematologi`, `KimiaKlinik`, `Mikrobiologi`.
   - **Algoritma & Smart Feature:** Penjadwalan berbasis durasi, kapasitas alat, dan antrean; rekomendasi jadwal berdasarkan ketersediaan alat dan prioritas petugas.
   - **Eksperimen:** Bandingkan FIFO vs *Shortest Processing Time* (SPT) dengan simulasi alat rusak/tidak tersedia.

### Klaster B: Banking & Financial Technology
4. **`SmartBank` (Simulasi Transaksi Perbankan)**
   - **Master:** Nasabah, Rekening, Jenis Rekening, Pengguna.
   - **Inheritance:** `Rekening` $\rightarrow$ `Tabungan`, `Giro`, `Deposito`.
   - **Algoritma & Smart Feature:** Validasi saldo, limit transaksi, biaya admin, wajib `commit`/`rollback` saat transfer, rekomendasi jenis rekening sesuai profil nasabah. *(Wajib pakai `BigDecimal`)*.
   - **Eksperimen:** Simulasi kegagalan jaringan setelah proses debit sebelum kredit (uji konsistensi saldo).
5. **`SmartCredit` (Simulasi Kredit & Kelayakan)**
   - **Master:** Pemohon, Jenis Kredit, Tenor, Aturan Pembiayaan.
   - **Inheritance:** `Kredit` $\rightarrow$ `KreditKendaraan`, `KreditUsaha`, `KreditMultiguna`.
   - **Algoritma & Smart Feature:** Kalkulasi bunga *flat* vs *efektif*, cicilan bulanan, *Debt-to-Income Ratio* (ambang simulasi 30%), rekomendasi tenor sesuai anggaran.
   - **Eksperimen:** Perbandingan bunga flat vs efektif pada pinjaman Rp24 juta (10%/tahun, 24 bulan, pendapatan Rp5 juta).
6. **`SmartFraud` (Monitoring Anomali Transaksi)**
   - **Master:** Nasabah, Rekening, Jenis Transaksi, Aturan Monitoring.
   - **Inheritance:** `Transaksi` $\rightarrow$ `Transfer`, `Penarikan`, `Pembayaran`.
   - **Algoritma & Smart Feature:** Analisis rata-rata historis, frekuensi transaksi, *rule-based risk scoring*, klasifikasi prioritas peninjauan petugas.
   - **Eksperimen:** Bandingkan *ambang batas tetap (static threshold)* vs *ambang berbasis riwayat (dynamic baseline)*.

### Klaster C: UMKM & Business Technology
7. **`SmartCost` (Analisis HPP & Profitabilitas)**
   - **Master:** Produk, Bahan Baku, Tenaga Kerja, Komponen Biaya.
   - **Inheritance:** `Biaya` $\rightarrow$ `BiayaTetap`, `BiayaVariabel`.
   - **Algoritma & Smart Feature:** Perhitungan HPP per unit, margin keuntungan, *Break-Even Point* (BEP), rekomendasi harga jual & target penjualan minimum.
   - **Eksperimen:** Bandingkan strategi *Cost-Plus Markup* vs *Target Margin* saat biaya bahan baku naik 15%.
8. **`SmartFulfillment` (Manajemen Pesanan Multichannel)**
   - **Master:** Produk, Pelanggan, Saluran Penjualan, Jasa Pengiriman.
   - **Inheritance:** `Pesanan` $\rightarrow$ `PesananOffline`, `PesananMarketplace`, `PesananMediaSosial`.
   - **Algoritma & Smart Feature:** Kalkulasi biaya layanan platform, reservasi stok, pemeringkatan prioritas pemenuhan pesanan berdasarkan tenggat waktu (*deadline*) dan stok.
   - **Eksperimen:** Bandingkan FIFO vs *Prioritas Tenggat* saat 5 pesanan masuk bersamaan namun stok hanya cukup untuk 3.
9. **`SmartCatering` (Perencanaan Produksi Katering)**
   - **Master:** Menu, Resep, Bahan Baku, Paket Katering, Pelanggan.
   - **Inheritance:** `PaketKatering` $\rightarrow$ `PaketHarian`, `PaketPrasmanan`, `PaketAcara`.
   - **Algoritma & Smart Feature:** *Recipe scaling* (kebutuhan bahan per porsi), HPP, kapasitas dapur, rekomendasi kombinasi menu sesuai jumlah porsi dan anggaran.
   - **Eksperimen:** Bandingkan paket menu tetap vs kombinasi alternatif saat terjadi kenaikan harga bahan baku.

### Klaster D: Agriculture & Environmental Technology
10. **`SmartAgro` (Perencanaan Produksi & Panen)**
    - **Master:** Petani, Lahan, Komoditas, Biaya Produksi.
    - **Inheritance:** `Komoditas` $\rightarrow$ `Sayuran`, `Buah`, `TanamanPangan`.
    - **Algoritma & Smart Feature:** Estimasi hasil panen (luas $\times$ produktivitas), analisis biaya & profitabilitas, perbandingan rekomendasi komoditas berdasarkan luas lahan dan modal.
    - **Eksperimen:** Bandingkan pemilihan komoditas berbasis *volume hasil panen* vs *estimasi keuntungan bersih*.
11. **`SmartWasteBank` (Bank Sampah & Ekonomi Sirkular)**
    - **Master:** Nasabah, Jenis Sampah, Kategori Material, Harga.
    - **Inheritance:** `Sampah` $\rightarrow$ `Plastik`, `Kertas`, `Logam`.
    - **Algoritma & Smart Feature:** Konversi berat ke nilai ekonomi, manajemen saldo tabungan sampah, prioritas penjualan material ke pengepul berdasarkan kapasitas gudang dan nilai jual.
    - **Eksperimen:** Bandingkan prioritas pengosongan gudang berbasis *volume/berat terbesar* vs *nilai ekonomi tertinggi*.
12. **`SmartFoodRescue` (Distribusi Surplus Pangan)**
    - **Master:** Donatur, Produk Pangan, Penerima Manfaat, Kendaraan Distribusi.
    - **Inheritance:** `DonasiPangan` $\rightarrow$ `PanganKering`, `PanganSegar`, `PanganSiapSaji`.
    - **Algoritma & Smart Feature:** Cek kelayakan verifikasi & batas waktu konsumsi, kapasitas kendaraan, rekomendasi alokasi donasi berdasarkan urgensi waktu dan kebutuhan penerima.
    - **Eksperimen:** Bandingkan alokasi berbasis *urgensi kedaluwarsa* vs *jumlah kebutuhan penerima*.

### Klaster E: Industrial & Public Service Technology
13. **`SmartMaintenance` (Pemeliharaan Mesin Industri)**
    - **Master:** Mesin, Teknisi, Jenis Pemeliharaan, Suku Cadang.
    - **Inheritance:** `Mesin` $\rightarrow$ `MesinProduksi`, `MesinPengemasan`, `MesinPendingin`.
    - **Algoritma & Smart Feature:** Pelacakan interval servis, jam operasional, *downtime*, skor prioritas pemeliharaan mesin berdasarkan urgensi gangguan dan ketersediaan teknisi.
    - **Eksperimen:** Bandingkan penjadwalan berbasis *urutan laporan (FCFS)* vs *skor prioritas risiko*.
14. **`SmartDisaster` (Logistik Bantuan Bencana - *Rekomendasi 3 Anggota*)**
    - **Master:** Donatur, Jenis Bantuan, Posko, Wilayah Terdampak.
    - **Inheritance:** `Bantuan` $\rightarrow$ `BantuanPangan`, `BantuanSandang`, `BantuanPerlengkapan`.
    - **Algoritma & Smart Feature:** Kalkulasi kebutuhan, stok posko, defisit, dan rekomendasi alokasi proporsional berdasarkan kebutuhan belum terpenuhi dan tingkat prioritas wilayah.
    - **Eksperimen:** Bandingkan *pembagian merata (equal)* vs *pembagian proporsional* saat stok (500 paket) lebih kecil dari total kebutuhan (800 paket).
15. **`SmartEV` (Reservasi & Manajemen Pengisian EV)**
    - **Master:** Pengguna, Kendaraan Listrik, Charger, Tarif.
    - **Inheritance:** `Charger` $\rightarrow$ `StandardCharger`, `FastCharger`.
    - **Algoritma & Smart Feature:** Pemeriksaan kompatibilitas konektor, estimasi energi (kWh), durasi, dan biaya; rekomendasi charger berdasarkan kompatibilitas, ketersediaan, waktu tunggu, dan anggaran.
    - **Eksperimen:** Bandingkan *First Available* vs *Multi-Criteria Scoring* saat Fast Charger penuh namun Standard Charger tersedia.

---

## 7. Standar Pengujian & Evaluasi (QA)
Aplikasi harus diuji menggunakan metode *Black-Box Testing* (minimal 12 skenario dasar + skenario khusus studi kasus + pengujian *boundary value* dan *database connection failure*):

- `TC-01`: Login dengan kredensial valid $\rightarrow$ Masuk ke Dashboard sesuai role.
- `TC-02`: Login dengan kredensial tidak valid $\rightarrow$ Akses ditolak dengan pesan error yang jelas.
- `TC-03`: Tambah data master valid $\rightarrow$ Data tersimpan ke database dan tabel GUI ter-refresh.
- `TC-04`: Tambah/ubah data dengan input kosong/tidak valid $\rightarrow$ Validasi menolak proses sebelum menyentuh DB.
- `TC-05`: Input Primary Key duplikat $\rightarrow$ Sistem menangkap eksepsi dan menolak duplikasi dengan ramah.
- `TC-06`: Update data master $\rightarrow$ Perubahan tersimpan akurat di database.
- `TC-07`: Delete data master $\rightarrow$ Terhapus jika tidak melanggar *Foreign Key constraint*, atau ditolak jika berelasi.
- `TC-08`: Eksekusi transaksi normal $\rightarrow$ Perhitungan bisnis akurat, stok/saldo terbarui, tercatat di histori.
- `TC-09`: Eksekusi transaksi tidak valid / simulasi kegagalan $\rightarrow$ Transaksi ditolak/di-`rollback`, integritas data terjaga.
- `TC-10`: Impor file Excel (`.xlsx`) $\rightarrow$ Data valid ter-parsing, tervalidasi, dan tersimpan ke DB via `SwingWorker`.
- `TC-11`: Ekspor laporan ke Excel (`.xlsx`) $\rightarrow$ File berhasil dibuat dan dapat dibuka tanpa korup.
- `TC-12`: Eksekusi *Smart Feature* $\rightarrow$ Output rekomendasi/alokasi/skor sesuai dengan aturan algoritma dan simulasi manual.

---

## 8. Struktur Direktori Pengumpulan (Deliverables)
Pastikan struktur proyek dan arsip pengumpulan mengikuti hierarki folder wajib berikut:

```text
UAS_PBO_KelompokXX_NamaProject/
├── 01_SourceCode/          # Root proyek Maven NetBeans (pom.xml, src/main/java, .form, resources/icons)
├── 02_Database/            # database.sql (DDL struktur tabel 3NF + DML minimal 20 master & 30 transaksi)
├── 03_Laporan/             # Laporan_Project.docx dan Laporan_Project.pdf (20-35 halaman, format A4)
├── 04_Presentasi/          # Presentasi_UAS.pptx (Maksimal 10 slide untuk demo 10 menit)
└── 05_DataPengujian/       # Data_Import.xlsx, Hasil_Export.xlsx, Hasil_Pengujian.pdf
```

---

## 9. Instruksi Eksekusi untuk AI Agent
Jika Anda adalah AI Agent yang ditugaskan membantu pengembangan proyek ini, ikuti urutan kerja berikut:
1. **Konfirmasi Studi Kasus:** Tanyakan atau pastikan studi kasus mana (dari 15 pilihan di Bagian 6) yang dipilih oleh pengguna.
2. **Desain Skema Database (`database.sql`):** Buat DDL MySQL/MariaDB yang memenuhi 3NF (minimal 4 tabel), lengkap dengan *dummy data* (20+ master, 30+ transaksi).
3. **Setup Maven (`pom.xml`):** Konfigurasikan dependensi wajib (`mysql-connector-j`, `poi`, `poi-ooxml`, dan library grafik seperti `jfreechart`).
4. **Implementasi Layer Model & OOP:** Bangun hierarki class (`abstract class`, `interface`, superclass, minimal 2 subclass dengan `overriding` dan `super`, serta enkapsulasi ketat).
5. **Implementasi Layer DAO & Service:** Buat koneksi JDBC yang aman (`PreparedStatement`), manajemen transaksi (`commit`/`rollback`), serta logika algoritma inti dan *Smart Feature* (termasuk opsi perbandingan alternatif untuk eksperimen).
6. **Implementasi GUI Swing (`.java` & `.form`) & Worker:** Bangun antarmuka pengguna yang bersih dan responsif menggunakan `SwingWorker` untuk operasi I/O Excel dan pemrosesan berat.
7. **Verifikasi & Unit/Integration Testing:** Pastikan seluruh `TC-01` hingga `TC-12` berjalan tanpa error sebelum membantu penyusunan dokumentasi teknis.