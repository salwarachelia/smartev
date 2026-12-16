# Design

## Context

Ekspor sekarang CSV synchronous di Theme; POI belum menjadi dependensi.

## Goals / Non-Goals

**Goals:** workbook `.xlsx`, template impor, validasi row, transaksi penyimpanan, SwingWorker.

**Non-Goals:** sinkronisasi cloud atau format spreadsheet selain XLSX.

## Decisions

- Service Excel memisahkan mapping POI dari DAO dan view.
- Impor memvalidasi seluruh row sebelum commit untuk mencegah data parsial.
- Export mengikuti filter aktif dan memakai nama kolom stabil.

## Risks / Trade-offs

- [Workbook besar] → proses di SwingWorker dan laporkan progres/kesalahan ringkas.
