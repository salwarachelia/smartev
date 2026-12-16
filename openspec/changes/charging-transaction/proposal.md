# Proposal

## Why

Transaksi saat ini hanya riwayat demo statis. Fitur inti SmartEV memerlukan reservasi dan pengisian yang menghitung biaya serta menjaga konsistensi saat kegagalan terjadi.

## What Changes

- Menambah proses reservasi dan sesi pengisian dengan validasi konektor, status charger, energi, waktu, dan tarif.
- Menambah histori transaksi dan pembaruan status charger dalam transaksi database atomik.
- Menyediakan alur GUI untuk input, konfirmasi, hasil perhitungan, serta pesan penolakan.

## Capabilities

### New Capabilities

- `charging-reservation`: Reservasi dan pengisian EV yang tervalidasi, tercatat, serta konsisten saat berhasil atau gagal.

### Modified Capabilities

Tidak ada.

## Impact

- Memerlukan model, DAO, service, dan perubahan TransaksiPanel; bergantung pada database dan master data.
