package com.keburudiangkatsaber.campushub.model

import android.content.Context
import com.keburudiangkatsaber.campushub.R

fun Event.teksBiaya(context: Context): String =
    if ((biaya ?: 0) == 0) context.getString(R.string.label_gratis_text)
    else context.getString(R.string.fmt_rupiah, biaya)

fun Event.teksBiayaLengkap(context: Context): String {
    val biayaText = teksBiaya(context)
    return if ((sertifikat ?: 0) == 1) {
        context.getString(R.string.fmt_biaya_sertifikat, biayaText, context.getString(R.string.label_info_sertifikat))
    } else {
        biayaText
    }
}
