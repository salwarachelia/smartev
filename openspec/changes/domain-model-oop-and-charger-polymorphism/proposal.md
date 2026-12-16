# Proposal

## Why

SmartEV belum memiliki model bisnis; data charger masih berupa `Object[][]` di panel UI. Persyaratan UAS meminta model OOP yang terenkapsulasi, hierarki bisnis, abstraksi, dan polymorphism runtime.

## What Changes

- Menambah model domain EV, pengguna, tarif, dan charger pada package `model`.
- Menetapkan `Charger` abstrak dengan `StandardCharger` dan `FastCharger` sebagai implementasi perilaku pengisian berbeda.
- Menambah interface bisnis dan layanan domain yang memakai koleksi typed, `BigDecimal`, validasi, constructor, serta polymorphism.

## Capabilities

### New Capabilities

- `ev-charger-domain`: Model bisnis charger dan pengisian EV yang tervalidasi serta dapat menghitung perilaku charger secara polymorphic.

### Modified Capabilities

Tidak ada.

## Impact

- Menambah package `com.smartev.model` dan `com.smartev.service`.
- Panel UI tetap dipertahankan sampai change CRUD dan transaksi menghubungkannya ke model.
