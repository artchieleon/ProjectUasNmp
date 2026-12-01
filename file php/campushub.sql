CREATE DATABASE IF NOT EXISTS campushub
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE campushub;

DROP TABLE IF EXISTS pendaftaran;
DROP TABLE IF EXISTS bookmark;
DROP TABLE IF EXISTS events;

CREATE TABLE events (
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

CREATE TABLE bookmark (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    event_id    INT NOT NULL,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE,
    UNIQUE KEY uq_event_bookmark (event_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE pendaftaran (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    event_id    INT          NOT NULL,
    nama        VARCHAR(255) NOT NULL,
    nrp         VARCHAR(50)  NOT NULL,
    created_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO events (judul, kategori, tipe, tanggal, lokasi, latitude, longitude, biaya, sertifikat, pembicara, deskripsi, kontak_panitia, flyer_url) VALUES
('Seminar AI & Machine Learning 2026', 'Teknologi', 'Offline', '2026-12-15', 'Gedung B Lantai 3, Universitas Surabaya', -7.2991, 112.7508, 0, 1, 'Dr. Budi Santoso, M.Kom', 'Seminar membahas perkembangan terkini kecerdasan buatan dan machine learning, termasuk implementasi di industri dan penelitian akademik.', '081234567890', 'https://picsum.photos/seed/campushub-seminar-ai/800/500'),
('Workshop UI/UX Design Modern', 'Teknologi', 'Online', '2026-12-20', 'Zoom Meeting (link dikirim via email)', NULL, NULL, 50000, 1, 'Sarah Wijaya, S.Ds', 'Workshop intensif desain antarmuka pengguna menggunakan Figma. Peserta akan membuat prototype aplikasi mobile dari awal hingga siap presentasi.', '082345678901', 'https://picsum.photos/seed/campushub-workshop-uiux/800/500'),
('Turnamen Basket Antar UKM', 'Olahraga', 'Offline', '2026-12-10', 'Lapangan Basket Indoor, Ubaya', -7.3002, 112.752, 25000, 0, NULL, 'Turnamen basket tahunan antar UKM se-Universitas Surabaya. Daftarkan tim kamu sekarang! Minimal 5 pemain per tim.', '083456789012', 'https://picsum.photos/seed/campushub-turnamen-basket/800/500'),
('Konser Musik Akhir Tahun CampusHub Fest', 'Seni', 'Offline', '2026-12-28', 'Auditorium Universitas Surabaya', -7.2985, 112.7495, 75000, 0, NULL, 'Konser musik akhir tahun yang menampilkan band dan solois terbaik dari UKM Musik Ubaya. Jangan sampai terlewat!', '084567890123', 'https://picsum.photos/seed/campushub-konser-musik/800/500'),
('Pelatihan Public Speaking Efektif', 'Akademik', 'Offline', '2026-12-05', 'Ruang Seminar FBE, Gedung A Lt.2', -7.2988, 112.751, 0, 1, 'Prof. Dr. Hendra Kusuma, M.Si', 'Pelatihan berbicara efektif di depan publik untuk meningkatkan rasa percaya diri mahasiswa dalam presentasi dan diskusi akademik.', '085678901234', 'https://picsum.photos/seed/campushub-public-speaking/800/500'),
('Hackathon CampusCode 2026', 'Teknologi', 'Offline', '2026-12-22', 'Lab Komputer FT Ubaya, Gedung C Lt.1', -7.2995, 112.7515, 0, 1, NULL, 'Kompetisi coding 24 jam untuk mahasiswa. Tema: Smart Campus Solution. Total hadiah Rp 10.000.000. Daftar tim 2-4 orang.', '086789012345', 'https://picsum.photos/seed/campushub-hackathon/800/500'),
('Lomba Fotografi "Kampus Kita"', 'Seni', 'Offline', '2026-12-12', 'Seluruh area kampus Ubaya', NULL, NULL, 15000, 1, NULL, 'Abadikan momen indah kehidupan kampus melalui lensa kameramu. Kategori: portrait, landscape, dan street photography.', '087890123456', 'https://picsum.photos/seed/campushub-lomba-foto/800/500'),
('Webinar Kewirausahaan Mahasiswa', 'Akademik', 'Online', '2026-12-18', 'Google Meet (link dikirim H-1)', NULL, NULL, 0, 1, 'Reza Pratama, CEO StartupHub ID', 'Webinar tentang memulai bisnis sebagai mahasiswa: dari ide, validasi pasar, hingga mencari pendanaan. Sesi tanya jawab interaktif.', '088901234567', 'https://picsum.photos/seed/campushub-webinar-wirausaha/800/500'),
('Bakti Sosial & Donor Darah', 'Sosial', 'Offline', '2026-12-08', 'Aula Gedung Serbaguna, Ubaya', -7.299, 112.7502, 0, 1, NULL, 'Kegiatan donor darah dan pembagian paket sembako untuk warga sekitar kampus. Relawan tambahan sangat dibutuhkan.', '089012345678', 'https://picsum.photos/seed/campushub-bakti-sosial/800/500'),
('Pelatihan Relawan Pengajar Anak', 'Sosial', 'Offline', '2026-12-17', 'Ruang Seminar Gedung D Lt.1', -7.2993, 112.7512, 0, 1, 'Dewi Anggraini, M.Pd', 'Pelatihan dasar mengajar dan mengelola kelas bagi relawan yang ingin membantu anak-anak di komunitas belajar sekitar kampus.', '081122334455', 'https://picsum.photos/seed/campushub-relawan-pengajar/800/500'),
('Fun Run 5K Ubaya', 'Olahraga', 'Offline', '2027-01-10', 'Halaman Utama Kampus Ubaya', -7.2997, 112.7505, 35000, 0, NULL, 'Lari santai 5 kilometer mengelilingi area kampus. Peserta mendapat kaos dan medali finisher.', '082233445566', 'https://picsum.photos/seed/campushub-fun-run/800/500'),
('Kelas Yoga Online Anti Stres', 'Olahraga', 'Online', '2026-12-09', 'Google Meet (link dikirim via WhatsApp)', NULL, NULL, 0, 0, 'Maya Lestari, S.Pd', 'Sesi yoga ringan menjelang ujian untuk membantu mahasiswa mengelola stres. Cukup siapkan matras di rumah.', '083344556677', 'https://picsum.photos/seed/campushub-yoga-online/800/500'),
('Pameran Seni Rupa Mahasiswa', 'Seni', 'Offline', '2026-12-14', 'Galeri Seni Gedung A Lt.1', -7.2989, 112.7498, 0, 0, NULL, 'Pameran lukisan, patung, dan karya digital mahasiswa dari berbagai program studi. Terbuka untuk umum.', '084455667788', 'https://picsum.photos/seed/campushub-pameran-seni/800/500'),
('Workshop Keamanan Siber untuk Pemula', 'Teknologi', 'Online', '2026-12-23', 'Zoom Meeting (link dikirim via email)', NULL, NULL, 30000, 1, 'Andre Wijaya, M.T.', 'Mengenal ancaman siber yang sering menyerang mahasiswa serta cara mengamankan akun dan data pribadi.', '085566778899', 'https://picsum.photos/seed/campushub-keamanan-siber/800/500'),
('Klinik Penulisan Skripsi', 'Akademik', 'Online', '2027-01-05', 'Zoom Meeting (link dikirim H-1)', NULL, NULL, 0, 1, 'Dr. Sari Wulandari, M.Hum', 'Tips menyusun proposal, memilih topik, dan mengelola referensi agar penulisan skripsi lebih terarah.', '086677889900', 'https://picsum.photos/seed/campushub-klinik-skripsi/800/500');
