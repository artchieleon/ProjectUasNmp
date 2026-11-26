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
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import com.keburudiangkatsaber.campushub.DetailEventActivity
import com.keburudiangkatsaber.campushub.adapter.EventAdapter
import com.keburudiangkatsaber.campushub.databinding.FragmentBookmarkBinding
import com.keburudiangkatsaber.campushub.model.Event
import com.keburudiangkatsaber.campushub.network.ApiConfig
import com.keburudiangkatsaber.campushub.network.VolleySingleton

class BookmarkFragment : Fragment() {

    private var _binding: FragmentBookmarkBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: EventAdapter
    private val gson = Gson()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookmarkBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = EventAdapter { event ->
            val intent = Intent(requireContext(), DetailEventActivity::class.java)
            intent.putExtra("event", event)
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
                binding.progressBar.visibility = View.GONE
                try {
                    val tipe = object : TypeToken<List<Event>>() {}.type
                    val list: List<Event> = gson.fromJson(response, tipe)
                    adapter.updateData(list)
                    binding.tvEmpty.visibility =
                        if (list.isEmpty()) View.VISIBLE else View.GONE
                } catch (e: JsonSyntaxException) {
                    Snackbar.make(binding.root, "Gagal memuat bookmark", Snackbar.LENGTH_SHORT).show()
                }
            },
            { error ->
                binding.progressBar.visibility = View.GONE
                Snackbar.make(binding.root, "Error: ${error.message}", Snackbar.LENGTH_SHORT).show()
            }
        )
        request.tag = TAG
        VolleySingleton.getInstance(requireContext()).requestQueue.add(request)
    }

    override fun onStop() {
        super.onStop()
        VolleySingleton.getInstance(requireContext()).requestQueue.cancelAll(TAG)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "bookmark_list"

        fun newInstance() = BookmarkFragment()
    }
}
