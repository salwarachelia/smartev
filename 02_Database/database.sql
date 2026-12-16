-- SmartEV dummy database for MySQL 8+ or MariaDB 10.5+.
-- WARNING: this script drops and recreates only the local `smartev` schema.

DROP DATABASE IF EXISTS smartev;
CREATE DATABASE smartev CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE smartev;

CREATE TABLE users (
    user_id VARCHAR(10) PRIMARY KEY,
    username VARCHAR(40) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash CHAR(64) NOT NULL,
    password_salt VARCHAR(64) NOT NULL,
    role ENUM('ADMIN', 'OPERATOR') NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE evs (
    ev_id VARCHAR(10) PRIMARY KEY,
    user_id VARCHAR(10) NOT NULL,
    plate_number VARCHAR(16) NOT NULL UNIQUE,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    connector_type ENUM('CCS2', 'TYPE2', 'CHADEMO') NOT NULL,
    battery_capacity_kwh DECIMAL(8,2) NOT NULL,
    CONSTRAINT chk_evs_battery CHECK (battery_capacity_kwh > 0),
    CONSTRAINT fk_evs_user FOREIGN KEY (user_id) REFERENCES users(user_id)
) ENGINE=InnoDB;

CREATE TABLE chargers (
    charger_id VARCHAR(10) PRIMARY KEY,
    charger_name VARCHAR(80) NOT NULL,
    location VARCHAR(100) NOT NULL,
    charger_type ENUM('STANDARD', 'FAST') NOT NULL,
    connector_type ENUM('CCS2', 'TYPE2', 'CHADEMO') NOT NULL,
    max_power_kw DECIMAL(8,2) NOT NULL,
    status ENUM('ONLINE', 'OFFLINE', 'MAINTENANCE', 'BUSY') NOT NULL,
    CONSTRAINT chk_chargers_power CHECK (max_power_kw > 0),
    INDEX idx_chargers_location_status (location, status),
    INDEX idx_chargers_connector_status (connector_type, status)
) ENGINE=InnoDB;

CREATE TABLE tariffs (
    tariff_id VARCHAR(10) PRIMARY KEY,
    tariff_name VARCHAR(80) NOT NULL,
    connector_type ENUM('CCS2', 'TYPE2', 'CHADEMO') NOT NULL,
    price_per_kwh DECIMAL(12,2) NOT NULL,
    active_from DATE NOT NULL,
    active_until DATE NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_tariffs_price CHECK (price_per_kwh >= 0),
    CONSTRAINT chk_tariffs_period CHECK (active_until IS NULL OR active_until >= active_from),
    INDEX idx_tariffs_connector_active (connector_type, is_active)
) ENGINE=InnoDB;

CREATE TABLE charging_transactions (
    transaction_id VARCHAR(12) PRIMARY KEY,
    user_id VARCHAR(10) NOT NULL,
    ev_id VARCHAR(10) NOT NULL,
    charger_id VARCHAR(10) NOT NULL,
    tariff_id VARCHAR(10) NOT NULL,
    reserved_start DATETIME NOT NULL,
    reserved_end DATETIME NOT NULL,
    session_started_at DATETIME NULL,
    session_ended_at DATETIME NULL,
    energy_kwh DECIMAL(8,2) NOT NULL DEFAULT 0.00,
    total_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    status ENUM('RESERVED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED') NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_transactions_time CHECK (reserved_end > reserved_start),
    CONSTRAINT chk_transactions_energy CHECK (energy_kwh >= 0),
    CONSTRAINT chk_transactions_amount CHECK (total_amount >= 0),
    CONSTRAINT fk_transactions_user FOREIGN KEY (user_id) REFERENCES users(user_id),
    CONSTRAINT fk_transactions_ev FOREIGN KEY (ev_id) REFERENCES evs(ev_id),
    CONSTRAINT fk_transactions_charger FOREIGN KEY (charger_id) REFERENCES chargers(charger_id),
    CONSTRAINT fk_transactions_tariff FOREIGN KEY (tariff_id) REFERENCES tariffs(tariff_id),
    INDEX idx_transactions_charger_window (charger_id, reserved_start, reserved_end, status),
    INDEX idx_transactions_user_created (user_id, created_at),
    INDEX idx_transactions_status (status)
) ENGINE=InnoDB;

-- Hash values are dummy-only salted SHA-256 outputs. Plaintext credentials are
-- documented in README for demo login, never stored in this SQL file.
INSERT INTO users (user_id, username, full_name, email, password_hash, password_salt, role) VALUES
('USR-001', 'admin.smartev', 'Admin SmartEV', 'admin@smartev.test', 'f9d890e6c5647a1927bca408cef79d118a06453a813f4e6aa83ab36937bdfac8', 'demo-admin-v1', 'ADMIN'),
('USR-002', 'rina.putri', 'Rina Putri', 'rina@smartev.test', 'b1dedc763961d2d0be04243e7edb29bcef46a811cea38ad064c786ed1f3bdc2c', 'demo-rina-v1', 'OPERATOR'),
('USR-003', 'budi.santoso', 'Budi Santoso', 'budi@smartev.test', '8c2a552548502fcb30704dee47eda83b500e9b555f45f3f3597c662d7c592157', 'demo-budi-v1', 'OPERATOR'),
('USR-004', 'siti.aminah', 'Siti Aminah', 'siti@smartev.test', '9824272ebc5ce26f92802ca32630a1074ac04c84e8866e65eacb023f78a3cb63', 'demo-siti-v1', 'OPERATOR'),
('USR-005', 'andi.wijaya', 'Andi Wijaya', 'andi@smartev.test', '96589f8e39abcaa8144026257a894a33f2e0afd26b359752a6bf225390087664', 'demo-andi-v1', 'OPERATOR');

INSERT INTO evs (ev_id, user_id, plate_number, brand, model, connector_type, battery_capacity_kwh) VALUES
('EV-001', 'USR-002', 'B 1234 EV', 'Hyundai', 'Ioniq 5', 'CCS2', 72.60),
('EV-002', 'USR-003', 'D 2345 EV', 'Tesla', 'Model 3', 'CCS2', 57.50),
('EV-003', 'USR-004', 'B 3456 EV', 'Nissan', 'Leaf', 'CHADEMO', 40.00),
('EV-004', 'USR-005', 'L 4567 EV', 'Wuling', 'Air EV', 'TYPE2', 26.70),
('EV-005', 'USR-002', 'B 5678 EV', 'BMW', 'iX1', 'CCS2', 64.70),
('EV-006', 'USR-003', 'D 6789 EV', 'Mercedes', 'EQA', 'CCS2', 66.50),
('EV-007', 'USR-004', 'B 7890 EV', 'Toyota', 'bZ4X', 'TYPE2', 71.40),
('EV-008', 'USR-005', 'L 8901 EV', 'MG', '4 EV', 'CCS2', 51.00);

INSERT INTO chargers (charger_id, charger_name, location, charger_type, connector_type, max_power_kw, status) VALUES
('CHG-001', 'Jakarta Standard CCS2', 'Jakarta Pusat', 'STANDARD', 'CCS2', 22.00, 'ONLINE'),
('CHG-002', 'Jakarta Fast CCS2', 'Jakarta Pusat', 'FAST', 'CCS2', 120.00, 'ONLINE'),
('CHG-003', 'Jakarta Type 2', 'Jakarta Pusat', 'STANDARD', 'TYPE2', 22.00, 'ONLINE'),
('CHG-004', 'Bandung Fast CCS2', 'Bandung', 'FAST', 'CCS2', 60.00, 'MAINTENANCE'),
('CHG-005', 'Bandung Standard Type 2', 'Bandung', 'STANDARD', 'TYPE2', 22.00, 'ONLINE'),
('CHG-006', 'Bandung Fast CCS2', 'Bandung', 'FAST', 'CCS2', 100.00, 'ONLINE'),
('CHG-007', 'Surabaya Standard Type 2', 'Surabaya', 'STANDARD', 'TYPE2', 22.00, 'ONLINE'),
('CHG-008', 'Surabaya Fast CHAdeMO', 'Surabaya', 'FAST', 'CHADEMO', 50.00, 'OFFLINE');

INSERT INTO tariffs (tariff_id, tariff_name, connector_type, price_per_kwh, active_from, active_until, is_active) VALUES
('TRF-001', 'CCS2 Standard 2026', 'CCS2', 2500.00, '2026-01-01', NULL, TRUE),
('TRF-002', 'CCS2 Fast 2026', 'CCS2', 3200.00, '2026-01-01', NULL, TRUE),
('TRF-003', 'Type 2 2026', 'TYPE2', 2200.00, '2026-01-01', NULL, TRUE),
('TRF-004', 'CHAdeMO 2026', 'CHADEMO', 2800.00, '2026-01-01', NULL, TRUE);

INSERT INTO charging_transactions
    (transaction_id, user_id, ev_id, charger_id, tariff_id, reserved_start, reserved_end, session_started_at, session_ended_at, energy_kwh, total_amount, status)
VALUES
('TRX-001', 'USR-002', 'EV-001', 'CHG-002', 'TRF-002', '2026-01-03 08:00:00', '2026-01-03 08:45:00', '2026-01-03 08:00:00', '2026-01-03 08:36:00', 42.50, 136000.00, 'COMPLETED'),
('TRX-002', 'USR-003', 'EV-002', 'CHG-006', 'TRF-002', '2026-01-04 09:00:00', '2026-01-04 10:00:00', '2026-01-04 09:00:00', '2026-01-04 09:48:00', 50.00, 160000.00, 'COMPLETED'),
('TRX-003', 'USR-004', 'EV-003', 'CHG-008', 'TRF-004', '2026-01-05 10:00:00', '2026-01-05 11:30:00', '2026-01-05 10:00:00', '2026-01-05 11:10:00', 30.00, 84000.00, 'COMPLETED'),
('TRX-004', 'USR-005', 'EV-004', 'CHG-007', 'TRF-003', '2026-01-06 08:00:00', '2026-01-06 10:00:00', '2026-01-06 08:05:00', '2026-01-06 09:25:00', 24.00, 52800.00, 'COMPLETED'),
('TRX-005', 'USR-002', 'EV-005', 'CHG-001', 'TRF-001', '2026-01-07 13:00:00', '2026-01-07 15:00:00', '2026-01-07 13:00:00', '2026-01-07 14:50:00', 38.00, 95000.00, 'COMPLETED'),
('TRX-006', 'USR-003', 'EV-006', 'CHG-002', 'TRF-002', '2026-01-08 15:00:00', '2026-01-08 16:00:00', '2026-01-08 15:00:00', '2026-01-08 15:40:00', 46.00, 147200.00, 'COMPLETED'),
('TRX-007', 'USR-004', 'EV-007', 'CHG-003', 'TRF-003', '2026-01-09 08:00:00', '2026-01-09 11:30:00', '2026-01-09 08:00:00', '2026-01-09 10:55:00', 36.00, 79200.00, 'COMPLETED'),
('TRX-008', 'USR-005', 'EV-008', 'CHG-006', 'TRF-002', '2026-01-10 16:00:00', '2026-01-10 17:00:00', '2026-01-10 16:00:00', '2026-01-10 16:35:00', 44.00, 140800.00, 'COMPLETED'),
('TRX-009', 'USR-002', 'EV-001', 'CHG-001', 'TRF-001', '2026-01-12 09:00:00', '2026-01-12 11:00:00', '2026-01-12 09:00:00', '2026-01-12 10:40:00', 32.00, 80000.00, 'COMPLETED'),
('TRX-010', 'USR-003', 'EV-002', 'CHG-002', 'TRF-002', '2026-01-13 10:00:00', '2026-01-13 11:00:00', '2026-01-13 10:00:00', '2026-01-13 10:42:00', 48.00, 153600.00, 'COMPLETED'),
('TRX-011', 'USR-004', 'EV-003', 'CHG-008', 'TRF-004', '2026-01-14 11:00:00', '2026-01-14 12:30:00', '2026-01-14 11:00:00', '2026-01-14 12:15:00', 28.00, 78400.00, 'COMPLETED'),
('TRX-012', 'USR-005', 'EV-004', 'CHG-005', 'TRF-003', '2026-01-15 08:00:00', '2026-01-15 10:00:00', '2026-01-15 08:00:00', '2026-01-15 09:45:00', 22.00, 48400.00, 'COMPLETED'),
('TRX-013', 'USR-002', 'EV-005', 'CHG-006', 'TRF-002', '2026-01-16 09:00:00', '2026-01-16 10:00:00', '2026-01-16 09:00:00', '2026-01-16 09:42:00', 41.00, 131200.00, 'COMPLETED'),
('TRX-014', 'USR-003', 'EV-006', 'CHG-001', 'TRF-001', '2026-01-17 13:00:00', '2026-01-17 16:00:00', '2026-01-17 13:00:00', '2026-01-17 15:55:00', 40.00, 100000.00, 'COMPLETED'),
('TRX-015', 'USR-004', 'EV-007', 'CHG-003', 'TRF-003', '2026-01-18 08:00:00', '2026-01-18 11:30:00', '2026-01-18 08:00:00', '2026-01-18 11:20:00', 43.00, 94600.00, 'COMPLETED'),
('TRX-016', 'USR-005', 'EV-008', 'CHG-002', 'TRF-002', '2026-01-19 14:00:00', '2026-01-19 15:00:00', '2026-01-19 14:00:00', '2026-01-19 14:38:00', 39.00, 124800.00, 'COMPLETED'),
('TRX-017', 'USR-002', 'EV-001', 'CHG-001', 'TRF-001', '2026-01-20 09:00:00', '2026-01-20 11:00:00', '2026-01-20 09:00:00', '2026-01-20 10:30:00', 29.00, 72500.00, 'COMPLETED'),
('TRX-018', 'USR-003', 'EV-002', 'CHG-006', 'TRF-002', '2026-01-21 10:00:00', '2026-01-21 11:00:00', '2026-01-21 10:00:00', '2026-01-21 10:45:00', 45.00, 144000.00, 'COMPLETED'),
('TRX-019', 'USR-004', 'EV-003', 'CHG-008', 'TRF-004', '2026-01-22 11:00:00', '2026-01-22 12:30:00', '2026-01-22 11:00:00', '2026-01-22 12:20:00', 25.00, 70000.00, 'COMPLETED'),
('TRX-020', 'USR-005', 'EV-004', 'CHG-007', 'TRF-003', '2026-01-23 08:00:00', '2026-01-23 10:00:00', '2026-01-23 08:00:00', '2026-01-23 09:40:00', 21.00, 46200.00, 'COMPLETED'),
('TRX-021', 'USR-002', 'EV-005', 'CHG-002', 'TRF-002', '2026-01-24 15:00:00', '2026-01-24 16:00:00', '2026-01-24 15:00:00', '2026-01-24 15:44:00', 47.00, 150400.00, 'COMPLETED'),
('TRX-022', 'USR-003', 'EV-006', 'CHG-001', 'TRF-001', '2026-01-25 13:00:00', '2026-01-25 16:00:00', '2026-01-25 13:00:00', '2026-01-25 15:35:00', 35.00, 87500.00, 'COMPLETED'),
('TRX-023', 'USR-004', 'EV-007', 'CHG-005', 'TRF-003', '2026-01-26 08:00:00', '2026-01-26 11:30:00', '2026-01-26 08:00:00', '2026-01-26 11:15:00', 41.00, 90200.00, 'COMPLETED'),
('TRX-024', 'USR-005', 'EV-008', 'CHG-006', 'TRF-002', '2026-01-27 16:00:00', '2026-01-27 17:00:00', '2026-01-27 16:00:00', '2026-01-27 16:43:00', 46.00, 147200.00, 'COMPLETED'),
('TRX-025', 'USR-002', 'EV-001', 'CHG-002', 'TRF-002', '2026-12-16 14:00:00', '2026-12-16 15:00:00', NULL, NULL, 0.00, 0.00, 'RESERVED'),
('TRX-026', 'USR-003', 'EV-002', 'CHG-006', 'TRF-002', '2026-12-16 15:00:00', '2026-12-16 16:00:00', NULL, NULL, 0.00, 0.00, 'CANCELLED'),
('TRX-027', 'USR-004', 'EV-007', 'CHG-005', 'TRF-003', '2026-12-16 16:00:00', '2026-12-16 18:00:00', NULL, NULL, 0.00, 0.00, 'RESERVED'),
('TRX-028', 'USR-005', 'EV-004', 'CHG-007', 'TRF-003', '2026-12-16 17:00:00', '2026-12-16 19:00:00', NULL, NULL, 0.00, 0.00, 'CANCELLED'),
-- Recommendation experiment: CHG-002 Fast CCS2 is occupied, while CHG-001 Standard CCS2 is online and free.
('TRX-029', 'USR-002', 'EV-005', 'CHG-002', 'TRF-002', '2026-12-16 18:00:00', '2026-12-16 20:00:00', '2026-12-16 18:00:00', NULL, 18.00, 57600.00, 'IN_PROGRESS'),
('TRX-030', 'USR-003', 'EV-006', 'CHG-001', 'TRF-001', '2026-12-17 08:00:00', '2026-12-17 10:00:00', NULL, NULL, 0.00, 0.00, 'RESERVED');

-- Verification queries for manual execution after this script.
SELECT 'master_records' AS metric,
       (SELECT COUNT(*) FROM users) + (SELECT COUNT(*) FROM evs) +
       (SELECT COUNT(*) FROM chargers) + (SELECT COUNT(*) FROM tariffs) AS total;
SELECT 'transactions' AS metric, COUNT(*) AS total FROM charging_transactions;
SELECT charger_id, charger_type, connector_type, status
FROM chargers
WHERE location = 'Jakarta Pusat' AND connector_type = 'CCS2' AND status = 'ONLINE';
