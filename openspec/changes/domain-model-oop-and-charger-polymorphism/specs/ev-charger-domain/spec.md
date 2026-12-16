# Spec Delta

## Purpose

Menyediakan model charger EV yang aman dihitung dan membedakan perilaku Standard serta Fast Charger saat runtime.

## ADDED Requirements

### Requirement: Model domain tervalidasi
Sistem SHALL menyimpan atribut domain charger, kendaraan, tarif, dan pengguna secara tervalidasi sebelum dipakai aturan bisnis.

#### Scenario: Nilai domain tidak valid
- **WHEN** energi, daya, atau tarif bernilai negatif
- **THEN** sistem menolak objek atau operasi tersebut dengan pesan validasi

### Requirement: Perilaku charger polymorphic
Sistem SHALL menghitung durasi dan biaya melalui referensi Charger sehingga StandardCharger dan FastCharger dapat menghasilkan perilaku berbeda.

#### Scenario: Charger berbeda dihitung
- **WHEN** kebutuhan energi sama dihitung pada StandardCharger dan FastCharger
- **THEN** hasil durasi mengikuti daya dan aturan masing-masing subclass

### Requirement: Nilai uang presisi
Sistem SHALL menghitung tarif dan biaya memakai BigDecimal dengan aturan pembulatan yang terdokumentasi.

#### Scenario: Biaya pecahan dihitung
- **WHEN** energi atau tarif menghasilkan nominal pecahan
- **THEN** biaya akhir dibulatkan konsisten sesuai aturan domain
