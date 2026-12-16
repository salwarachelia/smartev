# Proposal

## Why

KPI, grafik, dan laporan masih dihitung dari array demo serta ilustrasi statis. UAS meminta ringkasan dan visualisasi yang berasal dari data aplikasi/database serta laporan berfilter.

## What Changes

- Mengambil KPI dashboard, status charger, dan grafik dari agregasi database.
- Menambah filter laporan dinamis dan rekap lokasi/periode/status.
- Mengganti grafik ilustrasi dengan data aktual tanpa mengganti gaya FlatLaf yang ada.

## Capabilities

### New Capabilities

- `operational-reporting`: Dashboard dan laporan SmartEV yang menyajikan metrik, grafik, filter, dan rekap dari data tersimpan.

### Modified Capabilities

Tidak ada.

## Impact

- Memerlukan query agregasi DAO/service dan pembaruan DashboardPanel/LaporanPanel.
