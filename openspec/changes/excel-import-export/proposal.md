# Proposal

## Why

SmartEV hanya dapat mengekspor CSV. Spesifikasi mewajibkan ekspor dan impor `.xlsx` tervalidasi melalui Apache POI tanpa membekukan UI.

## What Changes

- Menambah Apache POI dan layanan impor/ekspor Excel.
- Mengekspor data laporan ke workbook `.xlsx` yang dapat dibuka kembali.
- Mengimpor data master dari `.xlsx` dengan validasi baris serta penyimpanan aman menggunakan SwingWorker.

## Capabilities

### New Capabilities

- `excel-data-exchange`: Pertukaran data SmartEV melalui impor dan ekspor Excel tervalidasi.

### Modified Capabilities

Tidak ada.

## Impact

- Mengubah `pom.xml`, service file I/O, serta aksi Laporan/Data; CSV boleh tetap tersedia sebagai tambahan.
