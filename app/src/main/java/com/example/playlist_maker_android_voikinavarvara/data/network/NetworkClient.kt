package com.example.playlist_maker_android_voikinavarvara.data.network

import com.example.playlist_maker_android_voikinavarvara.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}