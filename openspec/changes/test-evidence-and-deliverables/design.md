# Design

## Context

Smoke test hanya membuktikan UI demo. Spesifikasi mensyaratkan 12 test case dan paket submit.

## Goals / Non-Goals

**Goals:** matriks TC, bukti reproducible, data Excel, laporan, slide, dan struktur archive.

**Non-Goals:** mengarang hasil test atau identitas kelompok.

## Decisions

- Test case dicatat dalam tabel dengan input, expected, actual, status, dan bukti.
- Output submission dibuat dari artefak hasil implementasi, bukan placeholder.
- Dokumentasi AI dan data dummy masuk laporan.

## Risks / Trade-offs

- [Fitur pendukung belum selesai] → evidence menandai test blocked, bukan passed.
