package com.keburudiangkatsaber.campushub.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.keburudiangkatsaber.campushub.databinding.ItemEventBinding
import com.keburudiangkatsaber.campushub.model.Event
import com.squareup.picasso.Picasso

class EventAdapter(
    private val list: MutableList<Event> = mutableListOf(),
    private val onClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemEventBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(event: Event) {
            binding.tvJudul.text = event.judul ?: "-"
            binding.tvKategoriTipe.text = "${event.kategori ?: "-"} • ${event.tipe ?: "-"}"
            binding.tvTanggal.text = "📅 ${event.tanggal ?: "-"}"

            val biayaText = when {
                (event.biaya ?: 0) == 0 -> "🎟 Gratis"
                else -> "🎟 Rp ${event.biaya}"
            }
            val sertifikatText = if ((event.sertifikat ?: 0) == 1) " • 📜 Sertifikat" else ""
            binding.tvBiaya.text = "$biayaText$sertifikatText"

            if (!event.flyerUrl.isNullOrEmpty()) {
                Picasso.get()
                    .load(event.flyerUrl)
                    .into(binding.imgFlyer)
            }

            binding.root.setOnClickListener { onClick(event) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEventBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<Event>) {
        list.clear()
        list.addAll(newList)
        notifyDataSetChanged()
    }
}
