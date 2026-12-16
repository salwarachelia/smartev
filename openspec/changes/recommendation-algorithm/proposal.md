# Proposal

## Why

Rekomendasi sekarang hanya filter lokasi/konektor dari array demo. Spesifikasi meminta rekomendasi berdasarkan kompatibilitas, ketersediaan, antrean, anggaran, dan eksperimen dua algoritma.

## What Changes

- Menambah input kebutuhan energi, lokasi, konektor, anggaran, dan waktu pengguna.
- Menghitung estimasi energi, durasi, biaya, serta skor rekomendasi dari data database.
- Menampilkan First Available dan Multi-Criteria Scoring pada kondisi Fast Charger penuh dan Standard Charger tersedia.
- Mendokumentasikan rumus, bobot, batas input, pembulatan, dan simulasi manual.

## Capabilities

### New Capabilities

- `charger-recommendation`: Rekomendasi charger yang dapat dijelaskan dan perbandingan algoritma untuk kebutuhan pengisian EV.

### Modified Capabilities

Tidak ada.

## Impact

- Memerlukan data charger/transaksi, service rekomendasi, dan perubahan RekomendasiPanel.
