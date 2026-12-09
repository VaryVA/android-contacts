package com.example.playlist_maker_android_voikinavarvara.ui.theme.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model.MusicViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

class MusicActivity : AppCompatActivity() {

    private var trackId: Int = -1

    private val viewModel: MusicViewModel by viewModel {
        parametersOf(trackId)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        trackId = intent.getIntExtra(EXTRA_TRACK_ID, -1)
    }

    companion object {
        const val EXTRA_TRACK_ID = "track_id"
    }
}