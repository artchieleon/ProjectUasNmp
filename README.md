# CampusHub — Event & UKM Kampus
Aplikasi Android untuk melihat, mendaftar, dan menyimpan event dan kegiatan UKM kampus.

## Kelompok - Keburu Diangkat Saber - KP B
1. 160424132 - Artchie Leonheart Constantianus
2. 160424018 - Ignatius Michaelnandus Rongkang
3. 160424095 - Aston Christianto

## Fitur Utama
1. Melihat daftar event kampus dan kegiatan UKM kampus
2. Filter event seperti kata kunci , kategori , tipe online/offline , gratis dan sertifikat
3. Detail event: flyer, lokasi, pembicara, biaya, deskripsi, dan kontak panitia
4. Form pendaftaran event
5. Simpan, lihat, dan hapus bookmark event favorit
6. Buka lokasi event di Google Maps
7. Hubungi panitia langsung ke direct ke contact panitia
8. Bagikan info event ke aplikasi lain seperti whatsapp, instagram dll

## Pemenuhan Spesifikasi Tugas

1. Multi-Activity & Fragment
Implementasi :
4 Activity (SplashActivity, MainActivity, DetailEventActivity, DaftarEventActivity). MainActivity memakai BottomNavigationView untuk berpindah antara EventFragment, FilterFragment, dan BookmarkFragment

2. RecyclerView
Implementasi :
EventAdapter dengan layout item_event.xml (CardView), dipakai di daftar event dan daftar bookmark

3. Komponen UI
Implementasi :
FilterFragment: EditText, Spinner, RadioButton, CheckBox, Button. DaftarEventActivity: EditText, Button

4. Web Service & JSON
Implementasi :
Volley (StringRequest) ke web service PHP + MySQL buatan sendiri; respons JSON diparsing menjadi objek Event

5. Implicit Intent
Implementasi :
Google Maps (geo:), Dial (tel:), Share (ACTION_SEND)

6. Material Design
Implementasi :
Theme.Material3.DayNight.NoActionBar, MaterialToolbar, TextInputLayout, MaterialButton, Snackbar, mendukung tema gelap

## Cara Menjalankan
1. Siapkan Web Service
Server lokal (XAMPP di laptop)
Install XAMPP, lalu jalankan Apache dan MySQL dari XAMPP Control Panel.
Buka http://localhost/phpmyadmin, pilih Import, lalu unggah campushub.sql (database campushub dan data contoh dibuat otomatis).
Salin isi folder file php/ ke C:/xampp/htdocs/campushub/.
Hubungkan laptop dan HP ke WiFi yang sama (atau sambungkan laptop ke hotspot HP). Cek IP laptop dengan ipconfig (IPv4 Address). APK ini dibangun dengan alamat server http://[IP_LAPTOP]/campushub/, jadi IP laptop harus sama dengan alamat tersebut.
Uji dari browser HP: buka http://[IP_LAPTOP]/campushub/events.php. Data JSON harus tampil. Jika tidak, izinkan Apache di Windows
Firewall (jaringan Private).

2. Install dan Jalankan APK
Di HP Android
Buka file APK di HP. Jika diminta, izinkan Install dari sumber tidak dikenal.
Ketuk Install, lalu buka aplikasi CampusHub.
Ketuk Mulai. Jika muncul izin jaringan lokal, pilih Izinkan.

3. Cara Menggunakan Aplikasi
Tab Event: lihat daftar event, ketuk kartu untuk melihat detail.
Tab Filter: atur kata kunci, kategori, tipe, gratis, dan sertifikat, lalu ketuk Terapkan Filter (atau Reset Filter).
Halaman Detail: Daftar Event (isi nama dan NRP, lalu Kirim Pendaftaran), Simpan ke Bookmark, Buka Lokasi Gedung, Hubungi Panitia, dan ikon bagikan di toolbar.
Tab Bookmark: lihat event favorit, hapus dengan Hapus dari Bookmark.

## Backend (PHP)
1. Install XAMPP (Apache + MySQL)
2. Buat database: `CREATE DATABASE campushub;`
3. Import skema: `campushub.sql` via phpMyAdmin atau terminal
4. Salin folder `file php/` ke `C:/xampp/htdocs/campushub/`
5. Jalankan Apache & MySQL dari XAMPP Control Panel

## Web Service (PHP)
1. events
2. bookmark
3. daftar_event
4. hapus_bookmark
5. koneksi
6. tambah_bookmark

## URL Base API

Emulator : http://10.0.2.2/campushub/
Device fisik: http://IP_LAPTOP/campushub/
Ubah ApiConfig.BASE_URL di network/ApiConfig.kt jika menggunakan device fisik.

## Struktur Package
com.keburudiangkatsaber.campushub/
adapter/EventAdapter
fragment/EventFragment, FilterFragment, BookmarkFragment
model/Event, EventFilter
network/ApiConfig, VolleySingleton
SplashActivity
MainActivity
DetailEventActivity
DaftarEventActivity

## Deklarasi Penggunaan AI
> [Isi sesuai ketentuan dosen — misal: "Sebagian kode dibantu oleh AI (GitHub Copilot / ChatGPT) untuk mempercepat boilerplate. Semua logika bisnis, arsitektur, dan integrasi API dikembangkan secara mandiri."]
