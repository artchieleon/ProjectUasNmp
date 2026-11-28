package com.keburudiangkatsaber.campushub.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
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
) : Parcelable
