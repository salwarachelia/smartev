# Proposal

## Why

Halaman Data hanya menampilkan inventaris charger demo. SmartEV membutuhkan master pengguna, EV, charger, dan tarif yang dapat dikelola dengan validasi database.

## What Changes

- Menambah CRUD penuh untuk empat master data dengan pencarian dan sorting.
- Menambah validasi form, penanganan duplikasi primary key, serta pesan foreign key.
- Menghubungkan view GUI Builder ke DAO/service tanpa memindahkan logika bisnis ke event handler.

## Capabilities

### New Capabilities

- `master-data-management`: Pengelolaan master pengguna, kendaraan listrik, charger, dan tarif yang konsisten dengan basis data.

### Modified Capabilities

Tidak ada.

## Impact

- Menambah DAO/service dan form dialog CRUD; memperluas DataPanel tanpa mengganti lima menu utama.
