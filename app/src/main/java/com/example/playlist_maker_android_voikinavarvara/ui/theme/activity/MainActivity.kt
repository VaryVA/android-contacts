package com.example.playlist_maker_android_voikinavarvara.ui.theme.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.playlist_maker_android_voikinavarvara.R
import com.example.playlist_maker_android_voikinavarvara.SearchScreen
import com.example.playlist_maker_android_voikinavarvara.SettingsScreen
import com.example.playlist_maker_android_voikinavarvara.ui.theme.view_model.SearchViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

private val Blue = Color(0xFF3772E7)
private val TextBlack = Color(0xFF1A1B22)
private val ArrowGray = Color(0xFFAEAFB4)


class MainActivity : ComponentActivity() {
    // SearchViewModel создаёт Koin
    private val searchViewModel: SearchViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            PlaylistHost(navController, searchViewModel)
        }
    }
}

@Composable
fun MainScreen(
    onSearchClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Blue)
            .statusBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Playlist Maker",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color.White,
                    RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                )
                .padding(top = 8.dp, start = 16.dp, end = 16.dp)
        ) {
            MenuItem(R.drawable.ic_search, "Поиск", onSearchClick)
            MenuItem(R.drawable.ic_library, "Медиатека") { /* экрана пока нет */ }
            MenuItem(R.drawable.ic_favorite, "Избранное") { /* экрана пока нет */ }
            MenuItem(R.drawable.ic_settings, "Настройки", onSettingsClick)
        }
    }
}

@Composable
fun MenuItem(
    @DrawableRes icon: Int,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(66.dp)
            .clickable { onClick() }
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = TextBlack,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = title,
            color = TextBlack,
            fontSize = 16.sp,
            modifier = Modifier
                .padding(start = 16.dp)
                .weight(1f)
        )
        Icon(
            painter = painterResource(R.drawable.ic_arrow_forward),
            contentDescription = null,
            tint = ArrowGray,
            modifier = Modifier.size(24.dp)
        )
    }
}



@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun MainScreenPreview() {
    MainScreen(onSearchClick = {}, onSettingsClick = {})
}

@Composable
fun PlaylistHost(
    navController: NavHostController,
    searchViewModel: SearchViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable("main") {
            MainScreen(
                onSearchClick = { navController.navigate("search") },
                onSettingsClick = { navController.navigate("settings") }
            )
        }

        composable("search") {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { },
                navigateBack = { navController.popBackStack() }
            )
        }

        composable("settings") {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}