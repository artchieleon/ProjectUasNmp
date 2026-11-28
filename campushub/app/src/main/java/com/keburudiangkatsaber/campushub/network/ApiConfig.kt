package com.keburudiangkatsaber.campushub.network

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.keburudiangkatsaber.campushub.model.Event
import java.lang.reflect.Type

object ApiConfig {
    const val BASE_URL = "http://10.0.2.2/campushub/"

    val gson: Gson by lazy { Gson() }

    val eventListType: Type = object : TypeToken<List<Event>>() {}.type
}
