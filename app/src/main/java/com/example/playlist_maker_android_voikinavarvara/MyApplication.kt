package com.example.playlist_maker_android_voikinavarvara

import android.app.Application
import com.example.playlist_maker_android_voikinavarvara.data.di.dataModule
import com.example.playlist_maker_android_voikinavarvara.data.di.repositoryModule
import com.example.playlist_maker_android_voikinavarvara.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_voikinavarvara.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_voikinavarvara.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_voikinavarvara.domain.api.TracksRepository
import com.example.playlist_maker_android_voikinavarvara.domain.impl.TrackSearchInteractorImpl
import com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model.MusicViewModel
import com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model.SearchViewModel
import org.koin.android.ext.android.getKoin
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)

            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get())
                }

                viewModel { (trackId: Int) ->
                    MusicViewModel(trackId, get())
                }
            }

            modules(repositoryModule, dataModule, viewModelModule)
        }
    }

    fun getTracksRepository(): TracksRepository {
        return getKoin().get()
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return getKoin().get()
    }
}