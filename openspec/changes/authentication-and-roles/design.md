# Design

## Context

LoginFrame membuka Main tanpa akun. Database change menyediakan tabel pengguna dan konfigurasi JDBC.

## Goals / Non-Goals

**Goals:** hash password, DAO autentikasi, Session, role admin/operator, dan login UI terverifikasi.

**Non-Goals:** registrasi publik, reset password, atau akun nyata.

## Decisions

- Gunakan hash bersalt yang didukung dependensi minimal; seed menyimpan hash, bukan plaintext.
- Session hanya hidup dalam memori aplikasi desktop.
- Role diperiksa service sebelum view menampilkan atau menjalankan aksi terbatas.

## Risks / Trade-offs

- [Data seed hash tidak cocok] → verifikasi login valid/tidak valid pada database aktual.
