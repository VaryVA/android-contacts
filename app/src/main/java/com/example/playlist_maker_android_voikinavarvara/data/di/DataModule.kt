package com.example.playlist_maker_android_voikinavarvara.data.di

import com.example.playlist_maker_android_voikinavarvara.data.datasource.LocalDataSource
import com.example.playlist_maker_android_voikinavarvara.data.datasource.RemoteDataSource
import org.koin.dsl.module

val dataModule = module {
    single {
        LocalDataSource()
    }

    single {
        RemoteDataSource()
    }
}