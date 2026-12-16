# Design

## Context

DashboardPanel dan LaporanPanel menghitung array demo serta Chart memakai nilai tetap.

## Goals / Non-Goals

**Goals:** query agregasi DAO, filter, refresh aman, chart dari hasil query.

**Non-Goals:** server analytics atau library grafik baru bila Chart existing cukup.

## Decisions

- Service laporan menghasilkan DTO KPI/seri chart; view hanya merender hasil.
- Query berat berjalan via SwingWorker lalu memperbarui Swing di EDT.
- Filter date/location/status divalidasi sebelum query parameterized.

## Risks / Trade-offs

- [Dataset kosong] → view memiliki empty state dan nilai nol.
