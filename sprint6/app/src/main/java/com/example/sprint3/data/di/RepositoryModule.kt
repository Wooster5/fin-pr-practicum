package com.example.sprint3.data.di

import com.example.sprint3.data.NetworkClient
import com.example.sprint3.data.TracksRepositoryImpl
import com.example.sprint3.data.network.LocalNetworkClient
import com.example.sprint3.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory<NetworkClient> { LocalNetworkClient() }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
