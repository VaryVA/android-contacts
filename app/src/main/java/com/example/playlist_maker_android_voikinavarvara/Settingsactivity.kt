package com.example.playlist_maker_android_voikinavarvara

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF3772E7)
private val TextBlack = Color(0xFF1A1B22)
private val IconGray = Color(0xFFAEAFB4)

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SettingsScreen(onBackClick = { finish() })
        }
    }
}

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current

    val shareTitle = stringResource(R.string.share_app)
    val shareMessage = stringResource(R.string.share_message)
    val supportEmail = stringResource(R.string.support_email)
    val supportSubject = stringResource(R.string.support_subject)
    val supportText = stringResource(R.string.support_text)
    val agreementUrl = stringResource(R.string.agreement_url)

    var darkTheme by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        ScreenHeader(
            title = stringResource(R.string.settings),
            onBackClick = onBackClick
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(61.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.dark_theme),
                color = TextBlack,
                fontSize = 16.sp,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = darkTheme,
                onCheckedChange = { darkTheme = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Blue,
                    checkedTrackColor = Blue.copy(alpha = 0.4f)
                )
            )
        }

        SettingsItem(
            title = shareTitle,
            icon = {
                Icon(Icons.Default.Share, null, tint = IconGray, modifier = Modifier.size(24.dp))
            }
        ) {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareMessage)
            }
            context.startSafely(Intent.createChooser(intent, shareTitle))
        }

        SettingsItem(
            title = stringResource(R.string.write_to_support),
            icon = {
                Icon(Icons.Default.Email, null, tint = IconGray, modifier = Modifier.size(24.dp))
            }
        ) {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(supportEmail))
                putExtra(Intent.EXTRA_SUBJECT, supportSubject)
                putExtra(Intent.EXTRA_TEXT, supportText)
            }
            context.startSafely(intent)
        }

        SettingsItem(
            title = stringResource(R.string.user_agreement),
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_forward),
                    contentDescription = null,
                    tint = IconGray,
                    modifier = Modifier.size(24.dp)
                )
            }
        ) {
            context.startSafely(Intent(Intent.ACTION_VIEW, Uri.parse(agreementUrl)))
        }
    }
}

@Composable
private fun SettingsItem(
    title: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(61.dp)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = TextBlack,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )
        icon()
    }
}

private fun Context.startSafely(intent: Intent) {
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun SettingsScreenPreview() {
    SettingsScreen(onBackClick = {})
}