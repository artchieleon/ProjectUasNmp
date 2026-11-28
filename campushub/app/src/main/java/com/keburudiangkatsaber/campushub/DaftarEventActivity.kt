package com.keburudiangkatsaber.campushub

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.google.android.material.snackbar.Snackbar
import com.keburudiangkatsaber.campushub.databinding.ActivityDaftarEventBinding
import com.keburudiangkatsaber.campushub.network.ApiConfig
import com.keburudiangkatsaber.campushub.network.VolleySingleton
import org.json.JSONException
import org.json.JSONObject

class DaftarEventActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDaftarEventBinding
    private var eventId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDaftarEventBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        eventId = intent.getIntExtra(EXTRA_EVENT_ID, 0)
        binding.tvJudulEvent.text = intent.getStringExtra(EXTRA_EVENT_JUDUL)

        binding.btnKirim.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val nrp  = binding.etNrp.text.toString().trim()

            when {
                nama.isEmpty() -> tampilkanPesan(getString(R.string.msg_nama_wajib))
                nrp.isEmpty()  -> tampilkanPesan(getString(R.string.msg_nrp_wajib))
                nrp.length < 9 -> tampilkanPesan(getString(R.string.msg_nrp_tidak_valid))
                else           -> kirimPendaftaran(nama, nrp)
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun tampilkanPesan(pesan: String) {
        Snackbar.make(binding.root, pesan, Snackbar.LENGTH_SHORT).show()
    }

    private fun kirimPendaftaran(nama: String, nrp: String) {
        binding.btnKirim.isEnabled = false
        binding.progressBar.visibility = View.VISIBLE

        val url = ApiConfig.BASE_URL + "daftar_event.php"
        val request = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener { response ->
                binding.btnKirim.isEnabled = true
                binding.progressBar.visibility = View.GONE
                try {
                    val json = JSONObject(response)
                    val sukses = json.optBoolean("sukses", false)
                    val pesan = json.optString(
                        "pesan",
                        getString(if (sukses) R.string.msg_daftar_sukses else R.string.msg_daftar_gagal)
                    )
                    if (sukses) {
                        val hasil = Intent().apply { putExtra(EXTRA_PESAN, pesan) }
                        setResult(RESULT_OK, hasil)
                        finish()
                    } else {
                        tampilkanPesan(pesan)
                    }
                } catch (e: JSONException) {
                    tampilkanPesan(getString(R.string.error_parse))
                }
            },
            Response.ErrorListener {
                binding.btnKirim.isEnabled = true
                binding.progressBar.visibility = View.GONE
                tampilkanPesan(getString(R.string.msg_daftar_gagal))
            }
        ) {
            override fun getParams(): MutableMap<String, String> = hashMapOf(
                "event_id" to eventId.toString(),
                "nama"     to nama,
                "nrp"      to nrp
            )
        }
        request.tag = TAG
        VolleySingleton.getInstance(this).requestQueue.add(request)
    }

    override fun onStop() {
        super.onStop()
        VolleySingleton.getInstance(this).requestQueue.cancelAll(TAG)
        binding.btnKirim.isEnabled = true
        binding.progressBar.visibility = View.GONE
    }

    companion object {
        private const val TAG = "daftar_event"
        const val EXTRA_EVENT_ID = "event_id"
        const val EXTRA_EVENT_JUDUL = "event_judul"
        const val EXTRA_PESAN = "pesan"
    }
}
