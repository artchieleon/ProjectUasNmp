package com.keburudiangkatsaber.campushub.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.keburudiangkatsaber.campushub.R
import com.keburudiangkatsaber.campushub.databinding.ItemEventBinding
import com.keburudiangkatsaber.campushub.model.Event
import com.squareup.picasso.Picasso

class EventAdapter(
    private val list: MutableList<Event> = mutableListOf(),
    private val onHapus: ((Event) -> Unit)? = null,
    private val onClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemEventBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(event: Event) {
            val context = binding.root.context

            binding.tvJudul.text = event.judul ?: "-"
            binding.tvKategoriTipe.text =
                context.getString(R.string.fmt_kategori_tipe, event.kategori ?: "-", event.tipe ?: "-")
            binding.tvTanggal.text =
                context.getString(R.string.fmt_tanggal, event.tanggal ?: "-")
            binding.tvBiaya.text =
                context.getString(R.string.fmt_biaya, event.teksBiayaLengkap(context))

            if (event.flyerUrl.isNullOrEmpty()) {
                binding.imgFlyer.setImageDrawable(null)
            } else {
                Picasso.get().load(event.flyerUrl).into(binding.imgFlyer)
            }

            if (onHapus == null) {
                binding.btnHapus.visibility = View.GONE
            } else {
                binding.btnHapus.visibility = View.VISIBLE
                binding.btnHapus.setOnClickListener { onHapus.invoke(event) }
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
