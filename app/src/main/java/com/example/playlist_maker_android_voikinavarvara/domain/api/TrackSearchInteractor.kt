package com.example.playlist_maker_android_voikinavarvara.domain.api

import com.example.playlist_maker_android_voikinavarvara.domain.model.Track


interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
}