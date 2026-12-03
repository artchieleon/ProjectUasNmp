package com.keburudiangkatsaber.campushub.network

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.keburudiangkatsaber.campushub.model.Event
import java.lang.reflect.Type

object ApiConfig {
    // Emulator Android: 10.0.2.2 = localhost komputer.
    // HP asli: ganti dengan IP laptop di WiFi yang sama, contoh "http://192.168.1.10/campushub/"
    const val BASE_URL = "http://192.168.1.4/campushub/"

    val gson = Gson()

    val eventListType: Type = object : TypeToken<List<Event>>() {}.type
}
