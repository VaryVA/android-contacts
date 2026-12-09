package com.example.playlist_maker_android_voikinavarvara.ui.theme.activity

import android.app.Application
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow

class BucketCountActivity : AppCompatActivity() {

    private lateinit var bucketCountViewModel: BucketCountViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bucketCountViewModel = (applicationContext as MyApp).bucketCountViewModel
        setContent {
            val products by bucketCountViewModel.count.collectAsState()
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Button(onClick = { bucketCountViewModel.addProduct() }) {
                    Text("Добавить товар")
                }
                Spacer(Modifier.size(16.dp))
                Button(onClick = { bucketCountViewModel.deleteProduct() }) {
                    Text("Удалить товар")
                }
                Spacer(Modifier.size(16.dp))
                Text("Товаров в корзине $products ")
            }
        }
    }
}

class MyApp : Application() {
    val bucketCountViewModel = BucketCountViewModel()
}

class BucketCountViewModel() {
    var count = MutableStateFlow(0)
    fun addProduct() {
        count.value = count.value + 1
    }

    fun deleteProduct() {
        if (count.value > 0) {
            count.value = count.value - 1
        }
    }
}