-- CADANGAN: hanya tabel alat beserta 10 data contoh.
-- Pakai berkas resmi sipalab.sql dari e-learning bila sudah tersedia
-- (berkas resmi memuat lima tabel). Skrip ini cukup untuk Job Sheet 8.
CREATE DATABASE IF NOT EXISTS sipalab
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
USE sipalab;

CREATE TABLE IF NOT EXISTS alat (
    kode_alat VARCHAR(10) NOT NULL PRIMARY KEY,
    nama VARCHAR(80) NOT NULL,
    jenis VARCHAR(20) NOT NULL,
    tahun_perolehan INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'TERSEDIA',
    -- kolom berikut hanya terisi bagi jenis tertentu
    ram_gb INT NULL,
    charger_lengkap BOOLEAN NULL,
    lumen INT NULL,
    jam_pakai_lampu INT NULL,
    satuan VARCHAR(20) NULL,
    kalibrasi_terakhir DATE NULL,
    jumlah_stok INT NULL,
    jumlah_minimum INT NULL,
    nomor_seri VARCHAR(40) NULL,
    lokasi_terakhir VARCHAR(60) NULL
);

INSERT INTO alat (kode_alat, nama, jenis, tahun_perolehan, status, ram_gb, charger_lengkap, lumen, jam_pakai_lampu, satuan, kalibrasi_terakhir, jumlah_stok, jumlah_minimum, nomor_seri, lokasi_terakhir) VALUES
('LP-001', 'Lenovo ThinkPad T14',       'Laptop',    2023, 'TERSEDIA', 16, TRUE,  NULL, NULL, NULL,    NULL,         NULL, NULL, 'SN-LP001-1102', 'Lab Pemrograman 1'),
('LP-002', 'Asus VivoBook 14',          'Laptop',    2024, 'TERSEDIA', 8,  FALSE, NULL, NULL, NULL,    NULL,         NULL, NULL, 'SN-LP002-8841', 'Lab Pemrograman 2'),
('LP-003', 'HP ProBook 450',            'Laptop',    2022, 'TERSEDIA', 16, TRUE,  NULL, NULL, NULL,    NULL,         NULL, NULL, 'SN-LP003-3307', 'Lab Pemrograman 1'),
('PJ-001', 'Epson EB-X51',              'Proyektor', 2022, 'TERSEDIA', NULL, NULL, 3300, 2450, NULL,   NULL,         NULL, NULL, 'SN-PJ001-5520', 'Ruang Kelas B3'),
('PJ-002', 'BenQ MS550',                'Proyektor', 2023, 'TERSEDIA', NULL, NULL, 3600, 1200, NULL,   NULL,         NULL, NULL, 'SN-PJ002-7733', 'Ruang Kelas B1'),
('AU-001', 'Multimeter Fluke 117',      'Alat Ukur', 2020, 'TERSEDIA', NULL, NULL, NULL, NULL, 'volt', '2024-03-10', NULL, NULL, NULL, NULL),
('AU-002', 'Osiloskop Rigol DS1054Z',   'Alat Ukur', 2021, 'TERSEDIA', NULL, NULL, NULL, NULL, 'hertz','2026-09-15', NULL, NULL, NULL, NULL),
('KM-001', 'Kabel HDMI 2 meter',        'Komponen',  2021, 'TERSEDIA', NULL, NULL, NULL, NULL, NULL,   NULL,         12,   5,    NULL, NULL),
('KM-002', 'Adaptor USB-C ke HDMI',     'Komponen',  2022, 'TERSEDIA', NULL, NULL, NULL, NULL, NULL,   NULL,         3,    5,    NULL, NULL),
('KM-003', 'Kabel LAN Cat6 3 meter',    'Komponen',  2023, 'TERSEDIA', NULL, NULL, NULL, NULL, NULL,   NULL,         8,    3,    NULL, NULL);
