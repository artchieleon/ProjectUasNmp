package com.keburudiangkatsaber.campushub.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class

EventFilter(
    val kataKunci: String = "",
    val kategori: String = "Semua",
    val tipe: String = "Semua",
    val gratis: Boolean = false,
    val sertifikat: Boolean = false
) : Parcelable
