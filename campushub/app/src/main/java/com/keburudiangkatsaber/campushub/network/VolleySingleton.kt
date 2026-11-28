package com.keburudiangkatsaber.campushub.network

import android.content.Context
import android.graphics.Bitmap
import android.widget.ImageView
import com.android.volley.RequestQueue
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.Volley

class VolleySingleton private constructor(context: Context) {

    val requestQueue: RequestQueue by lazy {
        Volley.newRequestQueue(context.applicationContext)
    }

    fun loadImage(
        imageView: ImageView,
        url: String?,
        tag: String,
        maxWidth: Int = 800,
        maxHeight: Int = 600
    ) {
        imageView.tag = url
        imageView.setImageDrawable(null)
        if (url.isNullOrEmpty()) return

        val request = ImageRequest(
            url,
            { bitmap ->
                if (imageView.tag == url) imageView.setImageBitmap(bitmap)
            },
            maxWidth, maxHeight,
            ImageView.ScaleType.CENTER_CROP,
            Bitmap.Config.RGB_565,
            { }
        )
        request.tag = tag
        requestQueue.add(request)
    }

    companion object {
        @Volatile
        private var INSTANCE: VolleySingleton? = null

        fun getInstance(context: Context): VolleySingleton =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: VolleySingleton(context).also { INSTANCE = it }
            }
    }
}
