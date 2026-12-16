# Design

## Context

Domain saat ini berada di array UI. Model baru menjadi sumber aturan bisnis sebelum DAO dan view memakai data yang sama.

## Goals / Non-Goals

**Goals:** model typed, encapsulated, BigDecimal, inheritance, interface, dan service polymorphic.

**Non-Goals:** CRUD database atau perubahan layout form.

## Decisions

- `Charger` menjadi abstract class; Standard dan Fast override estimasi durasi/perilaku biaya.
- Interface kalkulasi dipakai service agar referensi interface/superclass membuktikan polymorphism runtime.
- Model menyimpan field private dan validasi constructor/setter; ArrayList dipakai service.

## Risks / Trade-offs

- [Model berubah sebelum UI terhubung] → pertahankan adapter demo sementara dan uji aturan domain mandiri.
