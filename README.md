# CampusHub — Event & UKM Kampus

Aplikasi Android untuk melihat, mendaftar, dan menyimpan event serta kegiatan UKM kampus.

## Fitur Utama
- 📋 Melihat daftar event kampus (RecyclerView + MaterialCardView)
- 🔍 Filter event berdasarkan kategori (Spinner), tipe online/offline (RadioButton), gratis, dan sertifikat (CheckBox)
- 📄 Detail event: flyer, lokasi, kontak panitia, deskripsi
- 📝 Form pendaftaran event (EditText + validasi)
- 🔖 Simpan & lihat bookmark event favorit
- 📍 Buka lokasi event di Google Maps (Implicit Intent `ACTION_VIEW geo:`)
- 📞 Hubungi panitia via dial (Implicit Intent `ACTION_DIAL tel:`)

## Stack Teknologi
- **Bahasa**: Kotlin
- **UI**: XML + ViewBinding (bukan Jetpack Compose)
- **Network**: Volley (Singleton pattern)
- **Parsing**: Gson + TypeToken
- **Gambar**: Picasso
- **Data model**: @Parcelize
- **Backend**: PHP + MySQL (web service buatan sendiri)
- **Material Design**: Theme.Material3.DayNight.NoActionBar

## Cara Menjalankan

### Backend (PHP)
1. Install XAMPP (Apache + MySQL)
2. Buat database: `CREATE DATABASE campushub;`
3. Import skema: `campushub.sql` via phpMyAdmin atau terminal
4. Salin folder `file php/` ke `C:/xampp/htdocs/campushub/`
5. Jalankan Apache & MySQL dari XAMPP Control Panel

### Aplikasi Android
1. Buka project di Android Studio (Hedgehog atau lebih baru)
2. Pastikan emulator berjalan (API 24+)
3. Jalankan app — XAMPP harus sudah berjalan
4. URL API otomatis mengarah ke `10.0.2.2` (emulator ke localhost)

## URL Base API
```
Emulator : http://10.0.2.2/campushub/
Device fisik: http://<IP_LAPTOP_DI_JARINGAN_YANG_SAMA>/campushub/
```
> Ubah `ApiConfig.BASE_URL` di `network/ApiConfig.kt` jika menggunakan device fisik.

## Endpoint API
| Endpoint | Method | Deskripsi |
|---|---|---|
| `events.php` | GET | Ambil semua event |
| `bookmark.php` | GET | Ambil semua bookmark |
| `tambah_bookmark.php` | POST | Tambah bookmark (`event_id`) |
| `hapus_bookmark.php` | POST | Hapus bookmark (`event_id`) |
| `daftar_event.php` | POST | Daftar event (`event_id`, `nama`, `nrp`) |

## Struktur Package
```
com.keburudiangkatsaber.campushub/
├── adapter/        EventAdapter
├── fragment/       EventFragment, FilterFragment, BookmarkFragment
├── model/          Event
├── network/        ApiConfig, VolleySingleton
├── DaftarEventActivity
├── DetailEventActivity
├── MainActivity
└── SplashActivity
```

## Deklarasi Penggunaan AI
> [Isi sesuai ketentuan dosen — misal: "Sebagian kode dibantu oleh AI (GitHub Copilot / ChatGPT) untuk mempercepat boilerplate. Semua logika bisnis, arsitektur, dan integrasi API dikembangkan secara mandiri."]
