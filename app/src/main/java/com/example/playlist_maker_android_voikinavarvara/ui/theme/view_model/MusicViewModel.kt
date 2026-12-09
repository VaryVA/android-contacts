package com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model

import androidx.lifecycle.ViewModel
import com.example.playlist_maker_android_voikinavarvara.domain.api.MusicRepository

class MusicViewModel(
    private val currentTrackId: Int,
    private val repository: MusicRepository
) : ViewModel() {
}