package com.example.playlist_maker_android_voikinavarvara.data.network

import com.example.playlist_maker_android_voikinavarvara.data.network.NetworkClient
import com.example.playlist_maker_android_voikinavarvara.data.dto.BaseResponse
import com.example.playlist_maker_android_voikinavarvara.data.dto.TrackSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(listOf())
    }
}