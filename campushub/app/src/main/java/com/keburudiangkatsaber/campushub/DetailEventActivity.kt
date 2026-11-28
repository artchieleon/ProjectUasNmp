package com.keburudiangkatsaber.campushub

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.google.android.material.snackbar.Snackbar
import com.keburudiangkatsaber.campushub.databinding.ActivityDetailEventBinding
import com.keburudiangkatsaber.campushub.model.Event
import com.keburudiangkatsaber.campushub.model.teksBiayaLengkap
import com.keburudiangkatsaber.campushub.network.ApiConfig
import com.keburudiangkatsaber.campushub.network.VolleySingleton
import com.keburudiangkatsaber.campushub.util.parcelableExtraCompat
import org.json.JSONException
import org.json.JSONObject

class

DetailEventActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailEventBinding
    private lateinit var event: Event

    private val daftarLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val pesan = result.data?.getStringExtra(DaftarEventActivity.EXTRA_PESAN)
                ?: getString(R.string.msg_daftar_sukses)
            Snackbar.make(binding.root, pesan, Snackbar.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailEventBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val data = intent.parcelableExtraCompat<Event>(EXTRA_EVENT)
        if (data == null) { finish(); return }
        event = data

        tampilkanData()

        binding.btnDaftar.setOnClickListener {
            val i = Intent(this, DaftarEventActivity::class.java)
            i.putExtra(DaftarEventActivity.EXTRA_EVENT_ID, event.id)
            i.putExtra(DaftarEventActivity.EXTRA_EVENT_JUDUL, event.judul)
            daftarLauncher.launch(i)
        }
        binding.btnBookmark.setOnClickListener { tambahBookmark() }
        binding.btnLokasi.setOnClickListener { bukaLokasi() }
        binding.btnHubungi.setOnClickListener { hubungiPanitia() }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            R.id.action_share -> {
                bagikanEvent()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun tampilkanData() {
        binding.tvJudul.text = event.judul ?: "-"
        binding.tvInfo.text = getString(R.string.fmt_kategori_tipe, event.kategori ?: "-", event.tipe ?: "-")
        binding.tvTanggal.text = getString(R.string.fmt_tanggal, event.tanggal ?: "-")
        binding.tvLokasi.text = getString(R.string.fmt_lokasi, event.lokasi ?: "-")
        binding.tvBiaya.text = getString(R.string.fmt_biaya, event.teksBiayaLengkap(this))
        binding.tvPembicara.text = getString(R.string.fmt_pembicara, event.pembicara ?: "-")
        binding.tvDeskripsi.text = event.deskripsi ?: ""

        VolleySingleton.getInstance(this)
            .loadImage(binding.imgFlyer, event.flyerUrl, TAG_IMAGE, 1080, 720)
    }

    private fun bukaLokasi() {
        val lokasi = Uri.encode(event.lokasi ?: "")
        val uri = if (event.latitude != null && event.longitude != null) {
            Uri.parse("geo:${event.latitude},${event.longitude}?q=$lokasi")
        } else {
            Uri.parse("geo:0,0?q=$lokasi")
        }
        try {
            startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (e: ActivityNotFoundException) {
            Snackbar.make(binding.root, getString(R.string.error_peta), Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun hubungiPanitia() {
        val nomor = event.kontakPanitia
        if (nomor.isNullOrEmpty()) {
            Snackbar.make(binding.root, getString(R.string.error_kontak), Snackbar.LENGTH_SHORT).show()
            return
        }
        try {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$nomor")))
        } catch (e: ActivityNotFoundException) {
            Snackbar.make(binding.root, getString(R.string.error_telepon), Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun bagikanEvent() {
        val teks = getString(
            R.string.fmt_share,
            event.judul ?: "-", event.tanggal ?: "-", event.lokasi ?: "-"
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, event.judul)
            putExtra(Intent.EXTRA_TEXT, teks)
        }
        try {
            startActivity(Intent.createChooser(intent, getString(R.string.share_chooser)))
        } catch (e: ActivityNotFoundException) {
            Snackbar.make(binding.root, getString(R.string.error_bagikan), Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun tambahBookmark() {
        val url = ApiConfig.BASE_URL + "tambah_bookmark.php"
        val request = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener { response ->
                try {
                    val json = JSONObject(response)
                    val sukses = json.optBoolean("sukses", false)
                    val pesan = json.optString(
                        "pesan",
                        getString(if (sukses) R.string.msg_bookmark_sukses else R.string.msg_bookmark_gagal)
                    )
                    Snackbar.make(binding.root, pesan, Snackbar.LENGTH_SHORT).show()
                } catch (e: JSONException) {
                    Snackbar.make(binding.root, getString(R.string.error_parse), Snackbar.LENGTH_SHORT).show()
                }
            },
            Response.ErrorListener {
                Snackbar.make(binding.root, getString(R.string.msg_bookmark_gagal), Snackbar.LENGTH_SHORT).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> =
                hashMapOf("event_id" to event.id.toString())
        }
        request.tag = TAG_BOOKMARK
        VolleySingleton.getInstance(this).requestQueue.add(request)
    }

    override fun onStop() {
        super.onStop()
        VolleySingleton.getInstance(this).requestQueue.cancelAll(TAG_BOOKMARK)
    }

    override fun onDestroy() {
        VolleySingleton.getInstance(this).requestQueue.cancelAll(TAG_IMAGE)
        super.onDestroy()
    }

    companion object {
        const val EXTRA_EVENT = "event"
        private const val TAG_BOOKMARK = "bookmark"
        private const val TAG_IMAGE = "detail_image"
    }
}
