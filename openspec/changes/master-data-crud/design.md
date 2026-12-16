# Design

## Context

DataPanel read-only dan database/model belum dihubungkan.

## Goals / Non-Goals

**Goals:** DAO PreparedStatement, service validasi, form CRUD GUI Builder, refresh tabel.

**Non-Goals:** transaksi reservasi atau import Excel.

## Decisions

- Pisahkan DAO SQL, service aturan, dan event handler view.
- Validasi form dilakukan sebelum DAO; error SQL duplikat/FK dipetakan ke pesan pengguna.
- Dialog CRUD tetap memakai `.form` dan komponen tema existing.

## Risks / Trade-offs

- [Perubahan skema] → gunakan model/DAO per entitas dan uji CRUD setiap master.
