# Proposal

## Why

Login sekarang langsung membuka demo tanpa verifikasi akun. UAS mensyaratkan autentikasi database, password hash, dan pembatasan akses berdasarkan role.

## What Changes

- Menambah autentikasi terhadap pengguna database dengan hash password bersalt.
- Menetapkan role admin dan operator serta pembatasan menu/aksi yang terlihat.
- Mengubah LoginFrame dari pintu demo menjadi alur login tervalidasi dengan pesan aman.

## Capabilities

### New Capabilities

- `user-authentication`: Login SmartEV, sesi pengguna, dan otorisasi role untuk fitur aplikasi.

### Modified Capabilities

Tidak ada.

## Impact

- Memerlukan skema database, DAO pengguna, service autentikasi, dan perubahan perilaku LoginFrame/Main.
- Data akun dummy dan hash dibuat tanpa kredensial nyata.
