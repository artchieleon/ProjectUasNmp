package com.keburudiangkatsaber.campushub.model

import android.content.Context
import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import com.keburudiangkatsaber.campushub.R
import kotlinx.parcelize.Parcelize

@Parcelize
data class Event(
    @SerializedName("id") val id: Int,
    @SerializedName("judul") val judul: String?,
    @SerializedName("kategori") val kategori: String?,
    @SerializedName("tipe") val tipe: String?,
    @SerializedName("tanggal") val tanggal: String?,
    @SerializedName("lokasi") val lokasi: String?,
    @SerializedName("latitude") val latitude: Double?,
    @SerializedName("longitude") val longitude: Double?,
    @SerializedName("biaya") val biaya: Int?,
    @SerializedName("sertifikat") val sertifikat: Int?,
    @SerializedName("pembicara") val pembicara: String?,
    @SerializedName("deskripsi") val deskripsi: String?,
    @SerializedName("kontak_panitia") val kontakPanitia: String?,
    @SerializedName("flyer_url") val flyerUrl: String?
) : Parcelable {

    fun teksBiaya(context: Context): String {
        return if ((biaya ?: 0) == 0) {
            context.getString(R.string.label_gratis_text)
        } else {
            context.getString(R.string.fmt_rupiah, biaya)
        }
    }

    fun teksBiayaLengkap(context: Context): String {
        val biayaText = teksBiaya(context)
        return if ((sertifikat ?: 0) == 1) {
            context.getString(R.string.fmt_biaya_sertifikat, biayaText, context.getString(R.string.label_info_sertifikat))
        } else {
            biayaText
        }
    }
}
