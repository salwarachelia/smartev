# Outline Presentasi UAS SmartEV

Maksimal 10 slide, target demo 10 menit. Ini outline, bukan file PPTX.

1. **SmartEV: Reservasi dan Manajemen Pengisian EV** — anggota kelompok diisi pengguna; masalah dan tujuan.
2. **Teknologi dan arsitektur** — Java 21, Maven, Swing/FlatLaf, JDBC MySQL, Apache POI; package model/dao/service/view/config.
3. **Database dummy 3NF** — users, evs, chargers, tariffs, charging_transactions; 25 master dan 30 transaksi.
4. **OOP inti** — abstract `Charger`, `StandardCharger`, `FastCharger`, `ChargingCalculator`, polymorphism, `BigDecimal`.
5. **Login dan master data** — hash password bersalt, role ADMIN/OPERATOR, CRUD, validasi dan FK.
6. **Transaksi reservasi** — validasi kompatibilitas, energi, jadwal; transaksi JDBC commit/rollback.
7. **Smart Feature** — First Available vs Multi-Criteria Scoring; Fast penuh dan Standard tersedia.
8. **Laporan dan Excel** — KPI dinamis, filter, ekspor/impor XLSX melalui `SwingWorker`.
9. **Pengujian** — TC-01--TC-12; tampilkan TC-08/09 dan konfigurasi sebagai tindak lanjut, bukan lulus.
10. **Demo dan penutup** — login, CRUD, rekomendasi, laporan; data dummy dan deklarasi AI.

## Rundown 10 Menit

| Menit | Demo |
| --- | --- |
| 0:00-1:00 | Slide 1-2, konteks dan arsitektur |
| 1:00-2:00 | Login dan pembatasan role |
| 2:00-4:00 | CRUD master dan validasi |
| 4:00-6:00 | Reservasi dan perhitungan |
| 6:00-8:00 | Rekomendasi dua algoritma |
| 8:00-9:00 | Laporan, grafik, Excel |
| 9:00-10:00 | Hasil test, batasan, penutup |
