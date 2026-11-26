-- =============================================
-- CampusHub Database Schema
-- =============================================

CREATE DATABASE IF NOT EXISTS campushub
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE campushub;

-- Tabel events
CREATE TABLE IF NOT EXISTS events (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    judul           VARCHAR(255)        NOT NULL,
    kategori        VARCHAR(100)        DEFAULT NULL,
    tipe            ENUM('Online','Offline') DEFAULT 'Offline',
    tanggal         DATE                DEFAULT NULL,
    lokasi          VARCHAR(255)        DEFAULT NULL,
    latitude        DOUBLE              DEFAULT NULL,
    longitude       DOUBLE              DEFAULT NULL,
    biaya           INT                 DEFAULT 0 COMMENT '0 = gratis',
    sertifikat      TINYINT(1)          DEFAULT 0 COMMENT '1 = ada sertifikat',
    pembicara       VARCHAR(255)        DEFAULT NULL,
    deskripsi       TEXT                DEFAULT NULL,
    kontak_panitia  VARCHAR(50)         DEFAULT NULL,
    flyer_url       VARCHAR(500)        DEFAULT NULL,
    created_at      TIMESTAMP           DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel bookmark
CREATE TABLE IF NOT EXISTS bookmark (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    event_id    INT NOT NULL,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE,
    UNIQUE KEY uq_event_bookmark (event_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel pendaftaran
CREATE TABLE IF NOT EXISTS pendaftaran (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    event_id    INT          NOT NULL,
    nama        VARCHAR(255) NOT NULL,
    nrp         VARCHAR(50)  NOT NULL,
    created_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =============================================
-- Data contoh (sample data)
-- =============================================
INSERT INTO events (judul, kategori, tipe, tanggal, lokasi, latitude, longitude, biaya, sertifikat, pembicara, deskripsi, kontak_panitia, flyer_url) VALUES
(
    'Seminar AI & Machine Learning 2026',
    'Teknologi', 'Offline',
    '2026-12-15',
    'Gedung B Lantai 3, Universitas Surabaya',
    -7.2991, 112.7508,
    0, 1,
    'Dr. Budi Santoso, M.Kom',
    'Seminar membahas perkembangan terkini kecerdasan buatan dan machine learning, termasuk implementasi di industri dan penelitian akademik.',
    '081234567890',
    NULL
),
(
    'Workshop UI/UX Design Modern',
    'Teknologi', 'Online',
    '2026-12-20',
    'Zoom Meeting (link dikirim via email)',
    NULL, NULL,
    50000, 1,
    'Sarah Wijaya, S.Ds',
    'Workshop intensif desain antarmuka pengguna menggunakan Figma. Peserta akan membuat prototype aplikasi mobile dari awal hingga siap presentasi.',
    '082345678901',
    NULL
),
(
    'Turnamen Basket Antar UKM',
    'Olahraga', 'Offline',
    '2026-12-10',
    'Lapangan Basket Indoor, Ubaya',
    -7.3002, 112.7520,
    25000, 0,
    NULL,
    'Turnamen basket tahunan antar UKM se-Universitas Surabaya. Daftarkan tim kamu sekarang! Minimal 5 pemain per tim.',
    '083456789012',
    NULL
),
(
    'Konser Musik Akhir Tahun CampusHub Fest',
    'Seni', 'Offline',
    '2026-12-28',
    'Auditorium Universitas Surabaya',
    -7.2985, 112.7495,
    75000, 0,
    NULL,
    'Konser musik akhir tahun yang menampilkan band dan solois terbaik dari UKM Musik Ubaya. Jangan sampai terlewat!',
    '084567890123',
    NULL
),
(
    'Pelatihan Public Speaking Efektif',
    'Akademik', 'Offline',
    '2026-12-05',
    'Ruang Seminar FBE, Gedung A Lt.2',
    -7.2988, 112.7510,
    0, 1,
    'Prof. Dr. Hendra Kusuma, M.Si',
    'Pelatihan berbicara efektif di depan publik untuk meningkatkan rasa percaya diri mahasiswa dalam presentasi dan diskusi akademik.',
    '085678901234',
    NULL
),
(
    'Hackathon CampusCode 2026',
    'Teknologi', 'Offline',
    '2026-12-22',
    'Lab Komputer FT Ubaya, Gedung C Lt.1',
    -7.2995, 112.7515,
    0, 1,
    NULL,
    'Kompetisi coding 24 jam untuk mahasiswa. Tema: Smart Campus Solution. Total hadiah Rp 10.000.000. Daftar tim 2-4 orang.',
    '086789012345',
    NULL
),
(
    'Lomba Fotografi "Kampus Kita"',
    'Seni', 'Offline',
    '2026-12-12',
    'Seluruh area kampus Ubaya',
    NULL, NULL,
    15000, 1,
    NULL,
    'Abadikan momen indah kehidupan kampus melalui lensa kameramu. Kategori: portrait, landscape, dan street photography.',
    '087890123456',
    NULL
),
(
    'Webinar Kewirausahaan Mahasiswa',
    'Akademik', 'Online',
    '2026-12-18',
    'Google Meet (link dikirim H-1)',
    NULL, NULL,
    0, 1,
    'Reza Pratama, CEO StartupHub ID',
    'Webinar tentang memulai bisnis sebagai mahasiswa: dari ide, validasi pasar, hingga mencari pendanaan. Sesi tanya jawab interaktif.',
    '088901234567',
    NULL
);

