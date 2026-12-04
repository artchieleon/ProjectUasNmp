# CampusHub — Event & UKM Kampus
Aplikasi Android untuk melihat, mendaftar, dan menyimpan event dan kegiatan UKM kampus.

## Kelompok - Keburu Diangkat Saber - KP B
- 160424132 - Artchie Leonheart Constantianus
- 160424018 - Ignatius Michaelnandus Rongkang
- 160424095 - Aston Christianto

## Fitur Utama
- Melihat daftar event kampus dan kegiatan UKM kampus
- Filter event lewat kata kunci , kategori , tipe online/offline , gratis dan sertifikat
- Detail event: flyer, lokasi, pembicara, biaya, deskripsi, dan kontak panitia
- Form pendaftaran event
- Simpan, lihat, dan hapus bookmark event favorit
- Buka lokasi event lewat Google Maps
- Hubungi panitia langsung ke direct ke contact panitia
- Bagikan info event ke aplikasi lain seperti whatsapp, instagram dll

## Pemenuhan Spesifikasi Tugas
- Multi-Activity & Fragment:
4 Activity (SplashActivity, MainActivity, DetailEventActivity, DaftarEventActivity). MainActivity memakai BottomNavigationView untuk berpindah antara EventFragment, FilterFragment, dan BookmarkFragment
- RecyclerView:
EventAdapter dengan layout item_event.xml (CardView), dipakai di daftar event dan daftar bookmark
- Komponen UI:
FilterFragment: EditText, Spinner, RadioButton, CheckBox, Button. DaftarEventActivity: EditText, Button
- Web Service & JSON:
StringRequest (memakai Volley) ke web service PHP + MySQL buatan sendiri, respons JSON diparsing menjadi objek Event
- Implicit Intent:
Google Maps, Dial, Share
- Material Design:
Implementasi :
Theme.Material3.DayNight.NoActionBar, MaterialToolbar, TextInputLayout, MaterialButton, Snackbar, mendukung tema gelap

## Cara Menjalankan
- Siapkan Web Service
Server lokal (XAMPP di laptop)
Install XAMPP, lalu jalankan Apache dan MySQL dari XAMPP Control Panel.
Buka http://localhost/phpmyadmin, pilih Import, lalu masukkan campushub.sql
Salin isi folder file php/ ke C:/xampp/htdocs/campushub/.
Hubungkan laptop dan HP ke WiFi yang sama (atau sambungkan laptop ke hotspot HP juga bisa). Cek IP laptop dengan ipconfig (IPv4 Address). APK ini dibangun dengan alamat server http://[IP_LAPTOP]/campushub/, jadi IP laptop harus sama dengan alamat tersebut.
Uji dari browser HP: buka http://[IP_LAPTOP]/campushub/events.php. Data JSON harus tampil. Jika tidak, izinkan Apache di Firewall.

- Install dan Jalankan APK
Di HP Android
Buka file APK di HP. Jika diminta, izinkan Install dari sumber tidak dikenal.
Ketuk Install, lalu buka aplikasi CampusHub.
Ketuk Mulai. Jika muncul izin jaringan lokal, pilih Izinkan.

- Cara Menggunakan Aplikasi
Tab Event: lihat daftar event, ketuk kartu untuk melihat detail.
Tab Filter: atur kata kunci, kategori, tipe, gratis, dan sertifikat yang dimau, lalu klik Terapkan Filter (atau Reset Filter kalau mau seperti semula).
Halaman Detail: Daftar Event (isi nama dan NRP, lalu Kirim Pendaftaran), Simpan ke Bookmark, Buka Lokasi Gedung, Hubungi Panitia, dan ikon bagikan di toolbar.
Tab Bookmark: lihat event favorit, hapus dengan Hapus dari Bookmark.

## Backend (PHP)
- Install XAMPP (Apache + MySQL)
- Buat database: `CREATE DATABASE campushub;`
- Import schema: `campushub.sql` via phpMyAdmin atau terminal
- Salin folder `file php/` ke `C:/xampp/htdocs/campushub/`
- Jalankan Apache & MySQL dari XAMPP Control Panel

## Web Service (PHP)
- events
- bookmark
- daftar_event
- hapus_bookmark
- koneksi
- tambah_bookmark

## URL Base API
- Emulator : http://10.0.2.2/campushub/
- Device fisik: http://IP_LAPTOP/campushub/
- Ubah ApiConfig.BASE_URL di network/ApiConfig.kt jika menggunakan device asli.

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
Pembuatan README dan beberapa point-point isinya contohnya judul.
