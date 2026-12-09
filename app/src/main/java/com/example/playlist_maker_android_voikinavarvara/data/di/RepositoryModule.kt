package com.example.playlist_maker_android_voikinavarvara.data.di

import com.example.playlist_maker_android_voikinavarvara.data.network.NetworkClient
import com.example.playlist_maker_android_voikinavarvara.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_voikinavarvara.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_voikinavarvara.domain.api.MusicRepository
import com.example.playlist_maker_android_voikinavarvara.domain.api.TracksRepository
import com.example.playlist_maker_android_voikinavarvara.domain.impl.MusicRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    factory<NetworkClient> {
        RetrofitNetworkClient()
    }
    factory<TracksRepository> {
        TracksRepositoryImpl(get())
    }

    single<MusicRepository> {
        MusicRepositoryImpl(get(), get())
    }
}
