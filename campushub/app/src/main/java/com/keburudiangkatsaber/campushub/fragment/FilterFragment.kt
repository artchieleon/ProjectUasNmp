package com.keburudiangkatsaber.campushub.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.keburudiangkatsaber.campushub.MainActivity
import com.keburudiangkatsaber.campushub.R
import com.keburudiangkatsaber.campushub.databinding.FragmentFilterBinding

class FilterFragment : Fragment() {

    private var _binding: FragmentFilterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Siapkan Spinner kategori dari string-array di strings.xml
        val spinnerAdapter = ArrayAdapter.createFromResource(
            requireContext(),
            R.array.kategori_array,
            android.R.layout.simple_spinner_item
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        binding.spinnerKategori.adapter = spinnerAdapter

        // Restore state dari MainActivity jika user kembali ke halaman ini
        val activity = requireActivity() as? MainActivity
        activity?.let {
            val posKategori = spinnerAdapter.getPosition(it.filterKategori)
            if (posKategori >= 0) binding.spinnerKategori.setSelection(posKategori)

            when (it.filterTipe) {
                "Online"  -> binding.radioOnline.isChecked = true
                "Offline" -> binding.radioOffline.isChecked = true
                else      -> binding.radioSemua.isChecked = true
            }
            binding.checkGratis.isChecked = it.filterGratis
            binding.checkSertifikat.isChecked = it.filterSertifikat
        }

        binding.btnTerapkan.setOnClickListener { terapkanFilter() }
        binding.btnReset.setOnClickListener { resetFilter() }
    }

    private fun terapkanFilter() {
        val kategori = binding.spinnerKategori.selectedItem?.toString() ?: "Semua"
        val tipe = when (binding.radioGroupTipe.checkedRadioButtonId) {
            R.id.radioOnline  -> "Online"
            R.id.radioOffline -> "Offline"
            else              -> "Semua"
        }
        val gratis = binding.checkGratis.isChecked
        val sertifikat = binding.checkSertifikat.isChecked

        (requireActivity() as? MainActivity)
            ?.terapkanFilter(kategori, tipe, gratis, sertifikat)
    }

    private fun resetFilter() {
        binding.spinnerKategori.setSelection(0)
        binding.radioSemua.isChecked = true
        binding.checkGratis.isChecked = false
        binding.checkSertifikat.isChecked = false
        (requireActivity() as? MainActivity)
            ?.terapkanFilter("Semua", "Semua", gratis = false, sertifikat = false)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = FilterFragment()
    }
}
