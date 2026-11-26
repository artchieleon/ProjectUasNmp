package com.keburudiangkatsaber.campushub.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Event(
    val id: Int,
    val judul: String?,
    val kategori: String?,
    val tipe: String?,
    val tanggal: String?,
    val lokasi: String?,
    val latitude: Double?,
    val longitude: Double?,
    val biaya: Int?,         // nullable: bisa 0 (gratis) atau null dari DB
    val sertifikat: Int?,    // nullable: 1=ada sertifikat, 0/null=tidak
    val pembicara: String?,
    val deskripsi: String?,
    @SerializedName("kontak_panitia") val kontakPanitia: String?,
    @SerializedName("flyer_url") val flyerUrl: String?
) : Parcelable
