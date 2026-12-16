# Rekomendasi SmartEV

Input: konektor wajib, energi `0 < kWh <= 200`, anggaran `>= 0`, lokasi opsional, waktu pengisian wajib. Kandidat harus `ONLINE`, konektor sama, lokasi sama bila dipilih, dan biaya tidak melebihi anggaran.

- Biaya: `kWh x tarif`, dibulatkan Rupiah dengan `HALF_UP`.
- Durasi: `ceil(kWh / daya kW x 60)` menit.
- First Available: antrean paling kecil, lalu ID charger menaik.
- Multi-Criteria: harga 35%, durasi 30%, antrean 25%, bonus Fast 10%; tiap nilai dinormalisasi terhadap kandidat terburuk, skor dibulatkan 2 desimal `HALF_UP`.

Simulasi TC-12: Jakarta Pusat, CCS2, 20 kWh, Rp200.000, 16 Desember 2026 18:30. `CHG-002` Fast sedang terisi oleh `TRX-029` hingga 20:00, sedangkan `CHG-001` Standard tersedia. Standard: 55 menit, Rp50.000, tunggu 0, skor 65.45. Fast: 10 menit, Rp64.000, tunggu 90, skor 67.34. First Available memilih Standard; Multi-Criteria Scoring memilih Fast karena durasi dan bonus Fast melebihi penalti antrean.
