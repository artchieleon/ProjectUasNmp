package com.keburudiangkatsaber.campushub

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.keburudiangkatsaber.campushub.databinding.ActivityMainBinding
import com.keburudiangkatsaber.campushub.fragment.BookmarkFragment
import com.keburudiangkatsaber.campushub.fragment.EventFragment
import com.keburudiangkatsaber.campushub.fragment.FilterFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // State filter — dibaca oleh EventFragment saat memuat data
    var filterKategori: String = "Semua"
    var filterTipe: String = "Semua"
    var filterGratis: Boolean = false
    var filterSertifikat: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            tampilkanFragment(EventFragment.newInstance())
        }

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_event    -> { tampilkanFragment(EventFragment.newInstance()); true }
                R.id.menu_filter   -> { tampilkanFragment(FilterFragment.newInstance()); true }
                R.id.menu_bookmark -> { tampilkanFragment(BookmarkFragment.newInstance()); true }
                else               -> false
            }
        }
    }

    /**
     * Dipanggil oleh FilterFragment saat user menekan "Terapkan Filter".
     * Menyimpan kriteria lalu beralih ke tab Event agar list di-reload.
     */
    fun terapkanFilter(
        kategori: String,
        tipe: String,
        gratis: Boolean,
        sertifikat: Boolean
    ) {
        filterKategori = kategori
        filterTipe = tipe
        filterGratis = gratis
        filterSertifikat = sertifikat
        // Pindah ke tab Event dan reload
        binding.bottomNav.selectedItemId = R.id.menu_event
        tampilkanFragment(EventFragment.newInstance())
    }

    private fun tampilkanFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
