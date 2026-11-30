package com.keburudiangkatsaber.campushub.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.keburudiangkatsaber.campushub.MainActivity
import com.keburudiangkatsaber.campushub.R
import com.keburudiangkatsaber.campushub.databinding.FragmentFilterBinding
import com.keburudiangkatsaber.campushub.model.EventFilter

class FilterFragment : Fragment() {

    private var _binding: FragmentFilterBinding? = null
    private val binding get() = _binding!!
    private var filter = EventFilter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            filter = BundleCompat.getParcelable(it, ARG_FILTER, EventFilter::class.java) ?: EventFilter()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val daftarKategori = resources.getStringArray(R.array.kategori_array)
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            daftarKategori
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerKategori.adapter = spinnerAdapter

        binding.etKataKunci.setText(filter.kataKunci)
        val posKategori = spinnerAdapter.getPosition(filter.kategori)
        if (posKategori >= 0) binding.spinnerKategori.setSelection(posKategori)
        when (filter.tipe) {
            "Online"  -> binding.radioOnline.isChecked = true
            "Offline" -> binding.radioOffline.isChecked = true
            else      -> binding.radioSemua.isChecked = true
        }
        binding.checkGratis.isChecked = filter.gratis
        binding.checkSertifikat.isChecked = filter.sertifikat

        binding.btnTerapkan.setOnClickListener { terapkanFilter() }
        binding.btnReset.setOnClickListener { resetFilter() }
    }

    private fun terapkanFilter() {
        val tipe = when (binding.radioGroupTipe.checkedRadioButtonId) {
            R.id.radioOnline  -> "Online"
            R.id.radioOffline -> "Offline"
            else              -> "Semua"
        }
        val kriteria = EventFilter(
            kataKunci = binding.etKataKunci.text.toString().trim(),
            kategori = binding.spinnerKategori.selectedItem?.toString() ?: "Semua",
            tipe = tipe,
            gratis = binding.checkGratis.isChecked,
            sertifikat = binding.checkSertifikat.isChecked
        )
        (requireActivity() as? MainActivity)?.terapkanFilter(kriteria)
    }

    private fun resetFilter() {
        binding.etKataKunci.text?.clear()
        binding.spinnerKategori.setSelection(0)
        binding.radioSemua.isChecked = true
        binding.checkGratis.isChecked = false
        binding.checkSertifikat.isChecked = false
        (requireActivity() as? MainActivity)?.terapkanFilter(EventFilter())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_FILTER = "arg_filter"

        fun newInstance(filter: EventFilter): FilterFragment {
            val fragment = FilterFragment()
            fragment.arguments = Bundle().apply { putParcelable(ARG_FILTER, filter) }
            return fragment
        }
    }
}
