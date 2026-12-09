package com.example.playlist_maker_android_voikinavarvara

import com.example.playlist_maker_android_voikinavarvara.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_voikinavarvara.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_voikinavarvara.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_voikinavarvara.domain.api.TracksRepository
import com.example.playlist_maker_android_voikinavarvara.domain.impl.TrackSearchInteractorImpl

object Creator {
    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTracksInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}