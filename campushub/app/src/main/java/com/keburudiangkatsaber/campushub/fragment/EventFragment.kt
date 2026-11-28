package com.keburudiangkatsaber.campushub.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.google.android.material.snackbar.Snackbar
import com.google.gson.JsonSyntaxException
import com.keburudiangkatsaber.campushub.DetailEventActivity
import com.keburudiangkatsaber.campushub.R
import com.keburudiangkatsaber.campushub.adapter.EventAdapter
import com.keburudiangkatsaber.campushub.databinding.FragmentEventBinding
import com.keburudiangkatsaber.campushub.model.Event
import com.keburudiangkatsaber.campushub.model.EventFilter
import com.keburudiangkatsaber.campushub.network.ApiConfig
import com.keburudiangkatsaber.campushub.network.VolleySingleton
import com.keburudiangkatsaber.campushub.util.parcelableCompat

class EventFragment : Fragment() {

    private var _binding: FragmentEventBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: EventAdapter
    private var filter = EventFilter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        filter = arguments?.parcelableCompat<EventFilter>(ARG_FILTER) ?: EventFilter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = EventAdapter(IMAGE_TAG) { event ->
            val intent = Intent(requireContext(), DetailEventActivity::class.java)
            intent.putExtra(DetailEventActivity.EXTRA_EVENT, event)
            startActivity(intent)
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        ambilDataEvent()
    }

    private fun ambilDataEvent() {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        val url = ApiConfig.BASE_URL + "events.php"
        val request = StringRequest(
            Request.Method.GET, url,
            { response ->
                val b = _binding ?: return@StringRequest
                b.progressBar.visibility = View.GONE
                try {
                    val semuaEvent: List<Event> =
                        ApiConfig.gson.fromJson(response, ApiConfig.eventListType) ?: emptyList()
                    val hasil = applyFilter(semuaEvent)
                    adapter.updateData(hasil)
                    b.tvEmpty.visibility = if (hasil.isEmpty()) View.VISIBLE else View.GONE
                } catch (e: JsonSyntaxException) {
                    tampilkanError(getString(R.string.error_parse))
                }
            },
            {
                val b = _binding ?: return@StringRequest
                b.progressBar.visibility = View.GONE
                tampilkanError(getString(R.string.error_load))
            }
        )
        request.tag = TAG
        VolleySingleton.getInstance(requireContext()).requestQueue.add(request)
    }

    private fun tampilkanError(pesan: String) {
        Snackbar.make(binding.root, pesan, Snackbar.LENGTH_LONG)
            .setAction(R.string.action_coba_lagi) { ambilDataEvent() }
            .show()
    }

    private fun applyFilter(allEvents: List<Event>): List<Event> {
        val kata = filter.kataKunci.trim()
        return allEvents.filter { event ->
            val kataOk = kata.isEmpty() ||
                    listOf(event.judul, event.pembicara, event.lokasi, event.deskripsi)
                        .any { it?.contains(kata, ignoreCase = true) == true }
            val kategoriOk = filter.kategori == "Semua" || event.kategori == filter.kategori
            val tipeOk = filter.tipe == "Semua" || event.tipe == filter.tipe
            val gratisOk = !filter.gratis || (event.biaya ?: 0) == 0
            val sertifikatOk = !filter.sertifikat || (event.sertifikat ?: 0) == 1
            kataOk && kategoriOk && tipeOk && gratisOk && sertifikatOk
        }
    }

    override fun onStop() {
        super.onStop()
        VolleySingleton.getInstance(requireContext()).requestQueue.cancelAll(TAG)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        VolleySingleton.getInstance(requireContext()).requestQueue.cancelAll(IMAGE_TAG)
        _binding = null
    }

    companion object {
        private const val TAG = "event_list"
        private const val IMAGE_TAG = "event_list_image"
        private const val ARG_FILTER = "arg_filter"

        fun newInstance(filter: EventFilter): EventFragment {
            val fragment = EventFragment()
            fragment.arguments = Bundle().apply { putParcelable(ARG_FILTER, filter) }
            return fragment
        }
    }
}
