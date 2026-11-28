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
import com.keburudiangkatsaber.campushub.databinding.FragmentBookmarkBinding
import com.keburudiangkatsaber.campushub.model.Event
import com.keburudiangkatsaber.campushub.network.ApiConfig
import com.keburudiangkatsaber.campushub.network.VolleySingleton

class BookmarkFragment : Fragment() {

    private var _binding: FragmentBookmarkBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: EventAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookmarkBinding.inflate(inflater, container, false)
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

        ambilBookmark()
    }

    private fun ambilBookmark() {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        val url = ApiConfig.BASE_URL + "bookmark.php"
        val request = StringRequest(
            Request.Method.GET, url,
            { response ->
                val b = _binding ?: return@StringRequest
                b.progressBar.visibility = View.GONE
                try {
                    val list: List<Event> =
                        ApiConfig.gson.fromJson(response, ApiConfig.eventListType) ?: emptyList()
                    adapter.updateData(list)
                    b.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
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
            .setAction(R.string.action_coba_lagi) { ambilBookmark() }
            .show()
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
        private const val TAG = "bookmark_list"
        private const val IMAGE_TAG = "bookmark_list_image"

        fun newInstance() = BookmarkFragment()
    }
}
