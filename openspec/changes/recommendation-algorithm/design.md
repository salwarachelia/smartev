# Design

## Context

Rekomendasi memakai array dan urutan daya statis.

## Goals / Non-Goals

**Goals:** kandidat database, estimasi transparan, dua algoritma, simulasi manual.

**Non-Goals:** data lokasi GPS atau prediksi AI.

## Decisions

- Filter wajib dijalankan sebelum scoring: konektor, status, energi, anggaran, dan waktu tunggu.
- First Available memilih kandidat valid pertama menurut urutan jelas; scoring memakai bobot terdokumentasi.
- Nilai skor, pembulatan, dan alasan tampil bersama hasil.

## Risks / Trade-offs

- [Bobot subjektif] → simpan sebagai konstanta terdokumentasi dan uji simulasi manual.
