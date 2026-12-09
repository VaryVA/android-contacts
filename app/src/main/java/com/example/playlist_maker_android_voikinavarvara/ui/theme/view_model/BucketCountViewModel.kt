package com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model

import kotlinx.coroutines.flow.MutableStateFlow

class BucketCountViewModel() {
    val count = MutableStateFlow(0)
    fun addProduct() {
        count.value = count.value + 1
    }

    fun deleteProduct() {
        if (count.value > 0) {
            count.value = count.value - 1
        }
    }
}