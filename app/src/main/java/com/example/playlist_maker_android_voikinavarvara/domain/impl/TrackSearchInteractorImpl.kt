package com.example.playlist_maker_android_voikinavarvara.domain.impl
import com.example.playlist_maker_android_voikinavarvara.domain.model.Track

import com.example.playlist_maker_android_voikinavarvara.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_voikinavarvara.domain.api.TracksRepository

class TrackSearchInteractorImpl(private val repository: TracksRepository) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }

    suspend fun loadSomeData(): List<Track> {
        return repository.loadSomeData()
    }

}