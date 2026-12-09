package com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model

import com.example.playlist_maker_android_voikinavarvara.domain.model.Track

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val list: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}