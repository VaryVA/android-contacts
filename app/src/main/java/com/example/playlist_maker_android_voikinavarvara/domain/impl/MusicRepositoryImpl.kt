package com.example.playlist_maker_android_voikinavarvara.domain.impl

import com.example.playlist_maker_android_voikinavarvara.data.datasource.LocalDataSource
import com.example.playlist_maker_android_voikinavarvara.data.datasource.RemoteDataSource
import com.example.playlist_maker_android_voikinavarvara.domain.api.MusicRepository

class MusicRepositoryImpl(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource
) : MusicRepository {
}
