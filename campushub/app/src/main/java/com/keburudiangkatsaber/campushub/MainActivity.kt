package com.keburudiangkatsaber.campushub

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.keburudiangkatsaber.campushub.databinding.ActivityMainBinding
import com.keburudiangkatsaber.campushub.fragment.BookmarkFragment
import com.keburudiangkatsaber.campushub.fragment.EventFragment
import com.keburudiangkatsaber.campushub.fragment.FilterFragment
import com.keburudiangkatsaber.campushub.model.EventFilter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var filter = EventFilter()
    private var tabAwal = R.id.menu_event

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        savedInstanceState?.let {
            filter = BundleCompat.getParcelable(it, STATE_FILTER, EventFilter::class.java) ?: EventFilter()
            tabAwal = it.getInt(STATE_TAB, R.id.menu_event)
        }

        binding.bottomNav.setOnItemSelectedListener { item -> tampilkanTab(item.itemId) }


        if (Build.VERSION.SDK_INT >= 37 &&
            ContextCompat.checkSelfPermission(this, IZIN_JARINGAN_LOKAL) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this, arrayOf(IZIN_JARINGAN_LOKAL), REQUEST_JARINGAN_LOKAL)
        } else {
            tampilkanTab(tabAwal)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putParcelable(STATE_FILTER, filter)
        outState.putInt(STATE_TAB, binding.bottomNav.selectedItemId)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_JARINGAN_LOKAL) {
            tampilkanTab(tabAwal)
        }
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
        private const val IZIN_JARINGAN_LOKAL = "android.permission.ACCESS_LOCAL_NETWORK"
        private const val REQUEST_JARINGAN_LOKAL = 101
        private const val STATE_FILTER = "state_filter"
        private const val STATE_TAB = "state_tab"
    }
}
