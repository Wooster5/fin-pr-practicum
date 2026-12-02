package com.example.sprint3

import android.app.Application
import com.example.sprint3.data.TracksRepositoryImpl
import com.example.sprint3.data.network.LocalNetworkClient
import com.example.sprint3.domain.api.TracksRepository

class MyApplication : Application() {
    val tracksRepository: TracksRepository by lazy {
        TracksRepositoryImpl(LocalNetworkClient())
    }
}
