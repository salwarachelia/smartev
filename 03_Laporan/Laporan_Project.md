# Laporan Proyek UAS PBO 2026

## SmartEV — Reservasi dan Manajemen Pengisian Kendaraan Listrik

**Kelompok:** belum diisi. Identitas anggota sengaja tidak dibuat-buat; isi sebelum pengumpulan.

**Mata kuliah:** Pemrograman Berorientasi Objek  
**Tahun:** 2026  
**Institusi:** Universitas Negeri Padang

---

## Pernyataan Penggunaan AI dan Data

Proyek ini memakai data dummy. Tidak ada data pribadi, kredensial produksi, atau keputusan operasional nyata. Bantuan AI digunakan untuk penataan kode, dokumentasi, matriks uji, dan review konsistensi terhadap spesifikasi. Seluruh perubahan, hasil build, dan hasil test harus diperiksa kembali oleh anggota kelompok sebelum dikumpulkan.

## Abstrak

SmartEV adalah prototipe desktop Java Swing untuk pengelolaan pengguna, kendaraan listrik, charger, tarif, reservasi pengisian, rekomendasi charger, dan laporan. Sistem memakai MySQL/MariaDB melalui JDBC serta Apache POI untuk pertukaran Excel. Fokus objek bisnis berada pada hierarki `Charger`: charger standard dan fast memberi estimasi durasi yang berbeda. Fitur rekomendasi membandingkan First Available dan Multi-Criteria Scoring ketika fast charger penuh tetapi standard charger tersedia. Seluruh nominal memakai `BigDecimal` dan pembulatan `HALF_UP` ke rupiah.

Pengujian menghasilkan sepuluh pemeriksaan mandiri dan enam pemeriksaan database yang lulus. Dua pemeriksaan belum memenuhi ekspektasi: skenario konfigurasi kosong tidak terisolasi dari konfigurasi lokal, sedangkan test reservasi memakai slot yang telah bentrok. Keduanya dicatat sebagai gagal atau blocked, bukan diklaim lulus.

**Kata kunci:** kendaraan listrik, reservasi, Java Swing, JDBC, rekomendasi, Excel.

## 1. Pendahuluan

Pertumbuhan kendaraan listrik memunculkan kebutuhan informasi charger, kompatibilitas konektor, estimasi waktu, biaya, dan slot pengisian. Pemilihan charger hanya berdasarkan lokasi dapat membuat pengguna menunggu lama atau memilih charger yang tidak sesuai anggaran. SmartEV menyajikan prototipe edukasi untuk memodelkan masalah tersebut.

Tujuan proyek:

- Mengelola master pengguna, EV, charger, dan tarif melalui database relasional.
- Memproses reservasi dengan validasi konektor, energi, jadwal, dan transaksi atomik.
- Memberikan perbandingan rekomendasi yang dapat diuji manual.
- Menghasilkan laporan dan pertukaran data `.xlsx` tanpa membekukan UI.

Batasan proyek: data adalah dummy; aplikasi tidak tersambung ke charger fisik, pembayaran nyata, maupun layanan peta. Password demo tidak ditulis dalam SQL; database berisi hash SHA-256 bersalt untuk kebutuhan pembelajaran.

## 2. Analisis Kebutuhan

Pengguna ADMIN dapat mengelola master dan OPERATOR hanya mendapat akses sesuai peran. Setiap EV memiliki pemilik, kapasitas baterai, dan tipe konektor. Charger memiliki lokasi, tipe, konektor, daya maksimum, dan status. Tarif dipisah dari charger agar perubahan harga tidak menduplikasi data charger. Reservasi menyimpan slot waktu, energi, biaya, dan status sesi.

Kebutuhan fungsional meliputi login, dashboard, CRUD master, reservasi, rekomendasi, laporan, impor, dan ekspor. Kebutuhan nonfungsional meliputi prepared statement, validasi sebelum query, try-with-resources, antarmuka konsisten, serta `SwingWorker` untuk kerja I/O atau query yang berat.

## 3. Arsitektur dan Teknologi

Root package `com.smartev` memisahkan tanggung jawab berikut.

| Package | Tanggung jawab |
| --- | --- |
| `model` | Entitas, request/result, hierarki charger, nilai laporan |
| `dao` | SQL terparameter dan pemetaan record |
| `service` | Autentikasi, aturan master, reservasi, rekomendasi, Excel, laporan |
| `view` / panel Swing | Interaksi pengguna dan pemanggilan service |
| `config` | Pembacaan konfigurasi JDBC lokal |
| `util`/kelas bersama | Tema, dialog, session |

Dependensi Maven: FlatLaf 3.8, MySQL Connector/J 9.5.0, dan Apache POI OOXML 5.5.1. Target compiler adalah Java release 21. Antarmuka Swing dikelola melalui pasangan `.java` dan `.form` NetBeans. `Theme.java` memusatkan warna utama `#8ACFF8`, komponen rounded, dan grafik custom.

## 4. Desain Database

Skema `database/database.sql` membuat tabel `users`, `evs`, `chargers`, `tariffs`, dan `charging_transactions`. Relasi `evs.user_id` mengarah ke user. Transaksi mengarah ke user, EV, charger, dan tarif. Pemisahan ini menjaga 3NF: data pengguna tidak diulang dalam kendaraan, atribut charger tidak masuk transaksi, dan harga tarif tidak melekat pada setiap charger.

Primary key menggunakan ID bisnis seperti `USR-001`, `EV-001`, dan `CHG-001`. Index tersedia untuk pencarian lokasi/status charger dan rentang waktu transaksi. Check constraint menjaga kapasitas, daya, waktu akhir, energi, dan total tidak bernilai negatif.

Seed menyediakan 5 user, 8 EV, 8 charger, 4 tarif, dan 30 transaksi. Total master adalah 25 record. Semua record hanya dummy untuk demo dan pengujian.

## 5. Penerapan OOP

`Charger` adalah abstract superclass yang mengimplementasikan interface `ChargingCalculator`. `StandardCharger` dan `FastCharger` memanggil `super` saat inisialisasi serta meng-override estimasi durasi. Referensi bertipe `Charger` dipakai saat service memilih perilaku runtime, sehingga polymorphism bukan sekadar pewarisan komponen Swing.

`Charger` memakai atribut private dan getter/setter tervalidasi. Parameter energi serta tarif memakai `BigDecimal`. Durasi menggunakan kapasitas daya; standard menambahkan komponen antrean, fast menambahkan lima menit persiapan konektor. Nominal biaya dibulatkan `HALF_UP` ke nol digit desimal. Koleksi kandidat memakai `ArrayList`; validasi memakai percabangan dan perulangan pada service.

Contoh simulasi: energi 20 kWh pada tarif Rp2.500/kWh menghasilkan Rp50.000. Pada charger standard 22 kW, estimasi dasar adalah sekitar 55 menit; fast charger dapat selesai jauh lebih cepat namun dapat memiliki waktu tunggu. `DomainModelCheck` dan `RecommendationServiceCheck` memverifikasi hitungan model tersebut.

## 6. Implementasi Fitur

### 6.1 Autentikasi dan otorisasi

`AuthenticationService` mengambil user melalui DAO dan memverifikasi hash bersalt. `Session` menyimpan role login. Service master memeriksa role ADMIN sebelum perubahan data. Test live membuktikan admin dan operator dapat login dengan role benar dan operator tidak dapat menghapus charger.

### 6.2 Data master

Data panel mendukung daftar, pencarian, pengurutan tabel, tambah, ubah, hapus, impor, dan dialog detail. DAO memakai `PreparedStatement`; duplicate primary key dan foreign key dipetakan menjadi pesan yang dapat dipahami. Test live menambah empat master sementara, mengubah charger, menolak duplikasi, lalu membersihkan data test.

### 6.3 Reservasi

`ReservationService` menghitung durasi serta biaya, lalu `TransactionDao` menjalankan pemeriksaan dan INSERT memakai koneksi yang sama. Operasi multi-langkah memakai `setAutoCommit(false)`, `commit()`, `rollback()`, dan pemulihan auto-commit. Sistem menolak konektor tidak cocok, energi melebihi baterai, charger tidak tersedia, serta slot waktu yang tumpang tindih.

### 6.4 Rekomendasi

Input rekomendasi berisi konektor, lokasi, energi, anggaran, dan waktu kedatangan. Kandidat harus kompatibel dan memiliki estimasi biaya sesuai batas anggaran. First Available memilih kandidat dengan waktu tunggu paling rendah. Multi-Criteria Scoring mengurutkan kandidat berdasarkan biaya, durasi, waktu tunggu, dan kecocokan jenis charger sesuai bobot yang diimplementasikan service.

Eksperimen memakai seed Jakarta Pusat pada 16 Desember 2026 18:30. CHG-002 fast CCS2 sedang ditempati hingga 20:00, sedangkan CHG-001 standard CCS2 tersedia. First Available memilih CHG-001 karena wait 0 menit. Multi-Criteria Scoring memilih CHG-002; service check memverifikasi skor 67.34. Perbedaan itu menunjukkan algoritma menimbang kualitas fast charger walau pengguna perlu menunggu.

### 6.5 Dashboard, laporan, dan Excel

Dashboard dan laporan mengambil KPI agregasi database. Filter mendukung rentang tanggal, lokasi, dan status. `ReportingLiveCheck` memverifikasi 24 sesi selesai, 892.50 kWh, 30 sesi total, tiga lokasi, dan tujuh sesi selesai Bandung pada seed. Ekspor memakai Apache POI untuk `.xlsx`; impor memvalidasi header dan nilai lalu menyimpan batch dengan rollback jika satu baris gagal. Proses impor dan ekspor dipanggil dari `SwingWorker` agar EDT tidak tertahan.

## 7. Pengujian

Artefak lengkap ada di `05_DataPengujian/Hasil_Pengujian.md`. Pengujian menjalankan assertion dengan `-ea` setelah build Maven. TC-01 sampai TC-07, TC-10 sampai TC-12 memiliki bukti lulus aktual. TC-08 gagal karena request awal test berbenturan dengan data lokal; TC-09 blocked karena bergantung pada request tersebut. Test kegagalan konfigurasi juga gagal karena file konfigurasi lokal tetap terbaca. Status ini harus diperbaiki dan diuji ulang sebelum pengumpulan akhir.

## 8. Perancangan Sistem

### 8.1 Aktor dan hak akses

Sistem memakai dua role. ADMIN mengelola data master pengguna, EV, charger, dan tarif; OPERATOR menjalankan pekerjaan operasional tanpa hak mengubah master. Kedua role dapat melihat dashboard, memproses alur transaksi sesuai validasi, menjalankan rekomendasi, serta melihat laporan. Pembatasan ini diperiksa pada service sebelum operasi tulis diteruskan ke DAO.

### 8.2 Diagram use case UML

```mermaid
flowchart LR
    admin([ADMIN])
    operator([OPERATOR])
    app[SmartEV]

    login([Login])
    dashboard([Lihat Dashboard])
    master([Kelola Data Master])
    reserve([Buat Reservasi Pengisian])
    recommendation([Jalankan Rekomendasi Charger])
    report([Filter Laporan dan Ekspor XLSX])
    import([Impor Master XLSX])

    admin --> login
    operator --> login
    login --> app
    admin --> dashboard
    operator --> dashboard
    admin --> master
    admin --> import
    admin --> reserve
    operator --> reserve
    admin --> recommendation
    operator --> recommendation
    admin --> report
    operator --> report
```

### 8.3 Activity diagram reservasi

Diagram berikut menggambarkan jalur utama dan jalur penolakan. Semua pemeriksaan terjadi sebelum transaksi ditulis. DAO menggunakan satu koneksi untuk membaca sumber data, mengecek slot, dan menyimpan transaksi agar hasil commit atau rollback konsisten.

```mermaid
flowchart TD
    start([Mulai]) --> input[Operator mengisi user, EV, charger, tarif, energi, dan waktu]
    input --> valid{Input lengkap dan energi > 0?}
    valid -- Tidak --> errorInput[Pesan validasi]
    errorInput --> input
    valid -- Ya --> source[ReservationService membaca data sumber]
    source --> compatible{Konektor EV, charger, tarif cocok?}
    compatible -- Tidak --> errorConnector[Reject: konektor tidak cocok]
    compatible -- Ya --> available{Charger ONLINE dan tarif aktif?}
    available -- Tidak --> errorAvailability[Reject: charger atau tarif tidak tersedia]
    available -- Ya --> capacity{Energi <= kapasitas baterai?}
    capacity -- Tidak --> errorCapacity[Reject: energi melebihi baterai]
    capacity -- Ya --> calculate[Hitung durasi dan biaya]
    calculate --> conflict{Slot waktu bentrok?}
    conflict -- Ya --> rollback[Rollback transaksi]
    rollback --> errorConflict[Reject: jadwal charger bentrok]
    conflict -- Tidak --> save[INSERT transaksi]
    save --> commit[Commit transaksi]
    commit --> result[ReservationResult ditampilkan]
    result --> finish([Selesai])
    errorConnector --> finish
    errorAvailability --> finish
    errorCapacity --> finish
    errorConflict --> finish
```

### 8.4 ERD database

`charging_transactions` menjadi fakta transaksi. Tabel master disimpan terpisah agar atribut pengguna, kendaraan, charger, dan tarif tidak berulang pada setiap transaksi. Bentuk ini mendukung normalisasi hingga 3NF dan memudahkan agregasi dashboard atau laporan.

```mermaid
erDiagram
    USERS ||--o{ EVS : memiliki
    USERS ||--o{ CHARGING_TRANSACTIONS : membuat
    EVS ||--o{ CHARGING_TRANSACTIONS : digunakan
    CHARGERS ||--o{ CHARGING_TRANSACTIONS : melayani
    TARIFFS ||--o{ CHARGING_TRANSACTIONS : menetapkan

    USERS {
        varchar user_id PK
        varchar username
        varchar password_hash
        varchar password_salt
        varchar role
    }
    EVS {
        varchar ev_id PK
        varchar user_id FK
        varchar connector_type
        decimal battery_capacity_kwh
    }
    CHARGERS {
        varchar charger_id PK
        varchar location
        varchar charger_type
        varchar connector_type
        decimal max_power_kw
        varchar status
    }
    TARIFFS {
        varchar tariff_id PK
        varchar connector_type
        decimal price_per_kwh
        boolean active
    }
    CHARGING_TRANSACTIONS {
        varchar transaction_id PK
        varchar user_id FK
        varchar ev_id FK
        varchar charger_id FK
        varchar tariff_id FK
        datetime start_time
        datetime end_time
        decimal energy_kwh
        decimal total_cost
        varchar status
    }
```

### 8.5 Class diagram

Class diagram memusatkan bagian OOP yang dinilai: abstract class, interface, pewarisan, overriding, enkapsulasi, serta aliran view-service-DAO. Atribut pada model ditampilkan sebagai private. `Charger` dipakai melalui referensi superclass; objek nyata dapat berupa `StandardCharger` atau `FastCharger` pada runtime.

```mermaid
classDiagram
    class ChargingCalculator {
        <<interface>>
        +estimateDurationMinutes(energyKwh BigDecimal) int
        +estimateCost(energyKwh BigDecimal, tariff Tariff) BigDecimal
    }

    class Charger {
        <<abstract>>
        -chargerId String
        -connectorType String
        -maxPowerKw BigDecimal
        -queueMinutes Integer
        +estimateDurationMinutes(energyKwh BigDecimal) int*
        +estimateCost(energyKwh BigDecimal, tariff Tariff) BigDecimal
        #chargeMinutes(energyKwh BigDecimal) int
    }

    class StandardCharger {
        +estimateDurationMinutes(energyKwh BigDecimal) int
    }
    class FastCharger {
        +estimateDurationMinutes(energyKwh BigDecimal) int
    }
    class Tariff {
        -tariffId String
        -pricePerKwh BigDecimal
    }
    class ReservationRequest {
        +userId String
        +evId String
        +chargerId String
        +tariffId String
        +energyKwh BigDecimal
        +startTime LocalDateTime
    }
    class ReservationService {
        -transactions TransactionDao
        +reserve(request ReservationRequest) ReservationResult
    }
    class TransactionDao {
        +source(connection Connection, request ReservationRequest) Map
        +reserve(request ReservationRequest, duration int, cost BigDecimal) ReservationResult
    }
    class RecommendationService {
        -repository RecommendationRepository
        +candidates(request RecommendationRequest) List
        +firstAvailable(candidates List) RecommendationCandidate
        +bestScore(candidates List) RecommendationCandidate
    }
    class AuthenticationService {
        +login(username String, password char[]) User
    }
    class MasterDataService {
        +create(type String, values Map) void
        +update(type String, values Map) void
        +delete(type String, id String) void
    }

    ChargingCalculator <|.. Charger
    Charger <|-- StandardCharger
    Charger <|-- FastCharger
    Charger --> Tariff : menghitung biaya
    ReservationService --> ReservationRequest
    ReservationService --> TransactionDao
    ReservationService ..> Charger : polymorphism
    RecommendationService --> RecommendationRepository
    AuthenticationService --> UserDao
    MasterDataService --> MasterDataDao
```

### 8.6 Alur arsitektur aplikasi

Tampilan Swing tidak membuat SQL langsung. `LoginFrame`, panel dashboard, data, transaksi, rekomendasi, dan laporan mengumpulkan input lalu memanggil service. Service memuat validasi, role, rumus, dan batas domain. DAO melakukan SQL dengan `PreparedStatement` serta memetakan `ResultSet` ke model atau record. `DatabaseConfig` membuat koneksi JDBC dari konfigurasi lokal yang tidak disimpan sebagai kredensial di Git.

```mermaid
flowchart LR
    ui[Java Swing View dan Dialog] --> service[Service Layer]
    service --> model[Model dan aturan OOP]
    service --> dao[DAO Layer]
    dao --> jdbc[JDBC PreparedStatement]
    jdbc --> db[(MySQL atau MariaDB)]
    service --> excel[Apache POI XLSX]
    ui --> worker[SwingWorker]
    worker --> service
```

## 9. Rincian Algoritma dan Aturan Bisnis

### 9.1 Perhitungan durasi dan biaya

Energi yang diminta harus lebih besar dari nol. Waktu pengisian dasar dihitung dengan rumus berikut, kemudian dibulatkan ke atas agar slot tidak kurang dari kebutuhan energi.

```text
chargeMinutes = ceil((energyKwh x 60) / maxPowerKw)
```

`StandardCharger` menghasilkan `queueMinutes + chargeMinutes`. `FastCharger` menghasilkan `queueMinutes + 5 + chargeMinutes`; lima menit merupakan persiapan konektor. Biaya dihitung sebagai `energyKwh x pricePerKwh`, lalu `HALF_UP` ke nol digit desimal. `BigDecimal` dipakai supaya perhitungan rupiah tidak terkena galat floating point.

Sebelum reservasi dibuat, sistem menolak konektor yang tidak sama, charger selain `ONLINE`, tarif nonaktif, energi melebihi kapasitas baterai EV, dan slot waktu yang tumpang tindih. Jika tahap penyimpanan gagal, transaksi database di-rollback sehingga tidak ada transaksi parsial.

### 9.2 First Available dan Multi-Criteria Scoring

`First Available` memprioritaskan kandidat dengan waktu tunggu paling kecil. Jika sama, kandidat diurutkan menurut durasi dan ID charger. Cara ini mudah dijelaskan kepada operator dan cocok untuk tujuan segera mulai mengisi.

`Multi-Criteria Scoring` menyaring kandidat tidak kompatibel atau melebihi anggaran, lalu menghitung skor dari tiga komponen dan bonus fast charger. Nilai tinggi lebih baik.

```text
priceScore    = 35 x biayaMinimum / biayaKandidat
durationScore = 30 x durasiMinimum / durasiKandidat
waitScore     = 25 x (waitMaximum - waitKandidat) / waitMaximum
score         = priceScore + durationScore + waitScore + bonusFast
bonusFast     = 10 untuk FAST, 0 untuk STANDARD
```

Setiap pembagian menggunakan skala delapan digit dan `HALF_UP`; skor akhir dibulatkan dua digit. Pada simulasi Jakarta Pusat, CHG-001 standard tersedia tanpa tunggu, sedangkan CHG-002 fast masih memiliki waktu tunggu. First Available memilih CHG-001. Multi-Criteria Scoring dapat memilih CHG-002 karena durasi lebih singkat dan memperoleh bonus fast; bukti pengujian mencatat skor 67.34 untuk skenario seed tersebut.

### 9.3 Impor dan ekspor Excel

Ekspor membuat workbook `.xlsx` dari rekap laporan menggunakan Apache POI. Impor membaca header dan setiap baris, memvalidasi tipe master serta nilai wajib, kemudian meneruskan batch ke service. Bila satu baris tidak valid atau operasi database gagal, batch ditolak sehingga data tidak tersimpan sebagian. Proses yang berpotensi lama dijalankan lewat `SwingWorker`, sedangkan pembaruan komponen Swing kembali ke Event Dispatch Thread.

## 10. Keamanan, Validasi, dan Penanganan Kesalahan

Password tidak disimpan sebagai plaintext. `PasswordHasher` membandingkan hash bersalt dengan input login. SQL dinamis tidak disusun dari input pengguna; DAO memakai `PreparedStatement` dan parameter terikat. Validasi dilakukan pada model dan service untuk mencegah data kosong, angka negatif, konektor tidak sesuai, tarif tidak aktif, dan pelanggaran role.

Koneksi, statement, dan result set ditutup memakai try-with-resources. Pesan database dipetakan menjadi pesan yang lebih mudah dipahami, terutama untuk duplikasi primary key dan pelanggaran foreign key. Konfigurasi lokal JDBC dipisahkan agar kredensial tidak ikut masuk repository.

## 11. Hasil Pengujian dan Keterbatasan

Pengujian bukan hanya build Maven. Check domain memeriksa polymorphism dan pembulatan; check service memeriksa rekomendasi; check live memakai data MySQL lokal untuk login, CRUD, laporan, impor, serta ekspor. Tabel lengkap, input, expected result, actual result, dan bukti command ada pada `05_DataPengujian/Hasil_Pengujian.md`.

Hasil yang belum lulus tidak disembunyikan. TC-08 memakai slot yang telah terisi oleh seed sehingga reservasi normal tertolak sebagai bentrok. TC-09 bergantung pada TC-08 dan karenanya blocked. Check konfigurasi kosong juga belum mengisolasi `database.local.properties`. Sebelum submit, kelompok perlu memakai waktu reservasi deterministik dan sumber konfigurasi test terpisah, lalu menjalankan ulang skenario tersebut.

## 12. Kesimpulan dan Rencana Perbaikan

SmartEV telah menyediakan struktur OOP, database relasional, GUI Swing, master data, rekomendasi, laporan, dan Excel sesuai ruang lingkup prototipe edukasi. Bukti test mendukung fitur login, CRUD, impor, ekspor, laporan, dan algoritma rekomendasi. Dua kelemahan test teridentifikasi secara jujur: isolasi konfigurasi dan determinisme waktu reservasi.

Perbaikan berikutnya adalah membuat test konfigurasi memakai sumber konfigurasi terisolasi dan memakai slot waktu test yang unik/terkontrol. Setelah itu jalankan ulang TC-08, TC-09, serta test kegagalan koneksi. Isi identitas kelompok sebelum konversi laporan Markdown ini ke format pengumpulan yang diminta dosen.

## Daftar Pustaka

1. Oracle. *Java Platform, Standard Edition Documentation*.
2. Apache Software Foundation. *Apache POI Documentation*.
3. MySQL. *Connector/J Developer Guide*.
4. FormDev. *FlatLaf Documentation*.
5. Dokumen `spesifikasi_proyek_uas_pbo_2026.md`, 2026.
