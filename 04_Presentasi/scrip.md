# Script Presentasi SmartEV

Durasi target: 10 menit. Ganti identitas kelompok pada Slide 1 sebelum presentasi.

## Slide 1 - SmartEV dan Masalah (0:00-0:50)

"Selamat [pagi/siang]. Kami dari Kelompok [nomor kelompok] akan mempresentasikan SmartEV, aplikasi desktop untuk reservasi dan manajemen pengisian kendaraan listrik.

Masalah yang kami angkat adalah pengguna EV perlu menemukan charger yang kompatibel, tersedia, cukup cepat, dan sesuai anggaran. Di sisi operator, dibutuhkan pengelolaan data charger, tarif, transaksi, serta laporan.

SmartEV menjadi prototipe edukasi yang menyatukan kebutuhan tersebut. Fokus utama proyek ini adalah penerapan pemrograman berorientasi objek, database JDBC, transaksi yang aman, dan fitur rekomendasi charger. Seluruh data yang ditampilkan adalah data dummy."

Transisi: "Berikut arsitektur dan teknologi yang kami gunakan."

## Slide 2 - Teknologi dan Arsitektur (0:50-1:35)

"Aplikasi dibuat dengan Java 21 dan Java Swing. Antarmuka disusun melalui NetBeans GUI Builder dengan FlatLaf untuk tampilan konsisten.

Kami memisahkan aplikasi menjadi beberapa lapisan. Form Swing menangani input dan output pengguna. Service menangani validasi serta aturan bisnis. DAO menangani akses JDBC. Database MySQL atau MariaDB menyimpan data aplikasi.

Pemisahan ini penting karena query SQL tidak diletakkan di GUI. Input juga diproses melalui PreparedStatement agar parameter query aman dan kode lebih mudah dirawat. Untuk impor dan ekspor Excel, kami memakai Apache POI."

Transisi: "Data aplikasi disimpan dalam lima tabel utama."

## Slide 3 - Database Dummy 3NF (1:35-2:15)

"Struktur database memiliki tabel users, evs, chargers, tariffs, dan charging_transactions.

Tabel users menyimpan akun, hash password, salt, dan role. Tabel evs menyimpan kendaraan serta konektor milik pengguna. Tabel chargers menyimpan lokasi, tipe, konektor, daya, dan status charger. Tabel tariffs menyimpan harga per kWh berdasarkan periode. Terakhir, charging_transactions menyimpan reservasi maupun riwayat pengisian.

Setiap tabel menggunakan primary key dan relasi foreign key. Seed database memuat 25 data master serta 30 transaksi dummy. Kami juga memakai join serta agregasi COUNT, SUM, dan AVG pada dashboard dan laporan."

Transisi: "Selanjutnya, penerapan konsep PBO pada model charger."

## Slide 4 - Penerapan OOP (2:15-3:05)

"Penerapan OOP utama berada pada Charger sebagai abstract class dan ChargingCalculator sebagai interface.

Charger memiliki dua turunan, yaitu StandardCharger dan FastCharger. Keduanya menghitung biaya dengan BigDecimal dan pembulatan HALF_UP, sehingga nilai uang tidak bergantung pada floating point.

Perbedaan ada pada perilaku durasi. StandardCharger menghitung antrean dan waktu pengisian. FastCharger menambahkan lima menit persiapan, lalu waktu pengisian yang lebih singkat.

Saat data charger dibaca dari database, aplikasi memilih objek StandardCharger atau FastCharger melalui referensi superclass Charger. Ini menunjukkan polymorphism runtime, bukan hanya pewarisan komponen Swing."

Transisi: "Berikut fitur login dan pengelolaan data utama."

## Slide 5 - Login dan Master Data (3:05-4:05)

"Login memeriksa password yang sudah di-hash SHA-256 dengan salt, bukan password plaintext. Role ADMIN dan OPERATOR disimpan dalam session untuk membatasi akses.

Pada menu Data, pengguna dapat mengelola user, kendaraan EV, charger, dan tarif. Fitur tersedia mencakup tambah, ubah, hapus, pencarian, sorting, serta validasi input sebelum database diakses.

Sebagai demo, kami login sebagai admin, membuka menu Data, lalu mencoba menambah charger. Jika ID charger sudah digunakan, aplikasi menampilkan pesan duplicate key yang mudah dipahami. Hal ini membuktikan validasi di aplikasi serta penanganan constraint database."

Demo: Login admin, buka Data, tambah data charger valid atau tampilkan data yang sudah ada, lalu coba ID duplikat.

Transisi: "Setelah data master tersedia, pengguna dapat membuat reservasi."

## Slide 6 - Reservasi Atomik (4:05-5:10)

"Alur reservasi dimulai dari validasi input. Sistem lalu memeriksa EV, charger, tarif, kecocokan konektor, batas energi, status charger, dan bentrok jadwal.

Contohnya, reservasi ditolak bila konektor EV berbeda dengan konektor charger, energi melebihi batas kendaraan, charger tidak ONLINE, atau waktu reservasi bertumpang tindih.

Jika semua aturan lolos, aplikasi membuat transaksi dengan setAutoCommit false. Semua penulisan data dilakukan pada koneksi yang sama. Jika seluruh proses berhasil, sistem menjalankan commit. Jika terjadi error, sistem menjalankan rollback agar tidak ada data parsial.

Pada demo, kami membuat reservasi valid, lalu mencoba waktu yang sama untuk charger tersebut agar sistem menolak bentrok jadwal."

Demo: Buat transaksi atau tampilkan transaksi valid, lalu coba slot charger dan waktu yang sama.

Transisi: "Selain reservasi biasa, SmartEV menyediakan dua metode rekomendasi."

## Slide 7 - Smart Feature (5:10-6:05)

"SmartEV membandingkan First Available dengan Multi-Criteria Scoring saat Fast Charger penuh dan Standard Charger tersedia.

First Available memilih kandidat dengan waktu tunggu paling kecil. Jika sama, sistem menggunakan ID charger paling kecil sebagai tie-breaker.

Multi-Criteria Scoring memakai empat komponen. Harga berbobot 35 persen, durasi 30 persen, waktu tunggu 25 persen, dan bonus Fast Charger 10 persen. Rumus akhirnya adalah skor harga ditambah skor durasi, skor antrean, serta bonus fast.

Kandidat yang melewati anggaran atau tidak kompatibel sudah disaring sebelum perhitungan skor. Dengan cara ini, rekomendasi tetap sesuai kebutuhan pengguna, bukan hanya charger yang paling cepat atau paling murah."

Transisi: "Ini simulasi manual untuk membuktikan perbedaan hasil kedua algoritma."

## Slide 8 - Simulasi Rekomendasi (6:05-7:15)

"Input simulasi adalah lokasi Jakarta Pusat, konektor CCS2, kebutuhan 20 kWh, anggaran 200 ribu rupiah, pada 16 Desember 2026 pukul 18:30.

CHG-001 adalah Standard Charger dengan waktu tunggu nol menit, durasi 55 menit, biaya 50 ribu rupiah, dan skor 65,45.

CHG-002 adalah Fast Charger. Charger ini masih penuh oleh transaksi TRX-029 hingga pukul 20:00, sehingga waktu tunggunya 90 menit. Namun durasi pengisiannya hanya 10 menit, biaya 64 ribu rupiah, dan skornya 67,34.

First Available memilih CHG-001 karena bisa dipakai sekarang. Multi-Criteria Scoring memilih CHG-002 karena kompensasi dari durasi singkat dan bonus Fast Charger menghasilkan skor tertinggi.

Hasil ini menunjukkan kedua metode mempunyai tujuan berbeda. First Available cocok jika pengguna ingin mulai secepat mungkin. Multi-Criteria Scoring cocok jika pengguna mempertimbangkan beberapa faktor sekaligus."

Transisi: "Setelah transaksi terjadi, data tersedia pada dashboard dan laporan."

## Slide 9 - Dashboard, Laporan, dan Excel (7:15-8:20)

"Dashboard menampilkan KPI charger, lokasi, status, transaksi terbaru, serta grafik transaksi tujuh hari dari data database.

Pada menu Laporan, pengguna dapat memfilter periode, lokasi, dan status transaksi. Sistem menampilkan rekap dengan COUNT, SUM, dan AVG.

Data laporan dapat diekspor ke XLSX. File memiliki header, freeze pane, dan lebar kolom otomatis. Sebaliknya, impor XLSX memvalidasi header, nilai angka, dan tanggal sebelum menyimpan batch ke database.

Pekerjaan berat seperti impor, ekspor, dan query laporan dijalankan dengan SwingWorker. Karena itu, antarmuka tetap responsif dan pembaruan komponen Swing tetap terjadi di EDT."

Demo: Buka Dashboard, pilih filter Laporan, lalu ekspor XLSX bila waktu cukup.

Transisi: "Terakhir, hasil pengujian dan kesimpulan."

## Slide 10 - Pengujian dan Penutup (8:20-10:00)

"Maven build berhasil dijalankan. Hasil black-box testing menunjukkan TC-01 sampai TC-07 serta TC-10 sampai TC-12 lulus.

TC-08 gagal karena slot uji sudah bentrok, bukan karena proses reservasi diterima secara keliru. Karena TC-09 bergantung pada data dari TC-08, statusnya blocked. Pengujian konfigurasi database kosong juga belum representatif karena file database.local.properties masih dapat dibaca.

Temuan tersebut dicatat apa adanya dalam Hasil_Pengujian.md. Prioritas perbaikan berikutnya adalah menyiapkan slot reservasi deterministik untuk test dan mengisolasi konfigurasi koneksi database.

Kesimpulannya, SmartEV menerapkan OOP, JDBC, transaksi commit dan rollback, Excel, GUI desktop, serta rekomendasi charger berbasis dua algoritma. Seluruh data bersifat dummy, dan bantuan AI telah dideklarasikan dalam laporan.

Terima kasih. Kami siap menerima pertanyaan."

## Cadangan Jawaban Tanya Jawab

### Mengapa memakai BigDecimal?

"Biaya adalah nilai uang. BigDecimal menghindari error presisi floating point. Pembulatan kami tetapkan HALF_UP agar hasil konsisten."

### Mengapa First Available dan scoring dapat memberi hasil berbeda?

"First Available hanya memprioritaskan waktu tunggu. Scoring membandingkan harga, durasi, antrean, dan tipe Fast Charger sesuai bobot."

### Bagaimana mencegah reservasi bentrok?

"Sistem memeriksa bentrok pada transaksi database yang sama sebelum INSERT. Jika proses gagal, rollback membatalkan perubahan parsial."

### Apakah sistem memakai data nyata?

"Belum. SmartEV adalah prototipe edukasi; seluruh data database dan simulasi adalah data dummy."
