package com.keburudiangkatsaber.campushub

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.keburudiangkatsaber.campushub.databinding.ActivityMainBinding
import com.keburudiangkatsaber.campushub.fragment.BookmarkFragment
import com.keburudiangkatsaber.campushub.fragment.EventFragment
import com.keburudiangkatsaber.campushub.fragment.FilterFragment
import com.keburudiangkatsaber.campushub.model.EventFilter
import com.keburudiangkatsaber.campushub.util.parcelableCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var filter = EventFilter()

    private val izinJaringanLokal = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { tampilkanTab(R.id.menu_event) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        savedInstanceState?.parcelableCompat<EventFilter>(STATE_FILTER)?.let { filter = it }

        binding.bottomNav.setOnItemSelectedListener { item -> tampilkanTab(item.itemId) }

        if (savedInstanceState == null) {
            val izin = "android.permission.ACCESS_LOCAL_NETWORK"
            if (Build.VERSION.SDK_INT >= 37 && checkSelfPermission(izin) != PackageManager.PERMISSION_GRANTED) {
                izinJaringanLokal.launch(izin)
            } else {
                tampilkanTab(R.id.menu_event)
            }
        } else {
            supportActionBar?.setTitle(judulTab(binding.bottomNav.selectedItemId))
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putParcelable(STATE_FILTER, filter)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_refresh -> {
                tampilkanTab(binding.bottomNav.selectedItemId)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    fun terapkanFilter(kriteria: EventFilter) {
        filter = kriteria
        binding.bottomNav.selectedItemId = R.id.menu_event
    }

    private fun judulTab(itemId: Int): Int = when (itemId) {
        R.id.menu_filter   -> R.string.nav_filter
        R.id.menu_bookmark -> R.string.nav_bookmark
        else               -> R.string.nav_event
    }

    private fun tampilkanTab(itemId: Int): Boolean {
        val fragment: Fragment = when (itemId) {
            R.id.menu_event    -> EventFragment.newInstance(filter)
            R.id.menu_filter   -> FilterFragment.newInstance(filter)
            R.id.menu_bookmark -> BookmarkFragment.newInstance()
            else               -> return false
        }
        supportActionBar?.setTitle(judulTab(itemId))
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
        return true
    }

    companion object {
        private const val STATE_FILTER = "state_filter"
    }
}
