package com.kvadroks.impuls.ptk

import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kvadroks.base_module.navigation.NavController
import com.kvadroks.impuls.tele_tv.domain.utils.DOWNLOAD_PTK_URL
import com.kvadroks.impuls.tele_tv.domain.utils.IS_SCREEN_ON
import com.kvadroks.impuls.tele_tv.resources.model.NavigationRoute
import com.kvadroks.impuls.tele_tv.resources.model.TypeFactory
import com.kvadroks.impuls.tele_tv.resources.theme.Tele_TvTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val screenStateFilter = IntentFilter()
        screenStateFilter.addAction(Intent.ACTION_USER_PRESENT)
        screenStateFilter.addAction(Intent.ACTION_SCREEN_ON)
        registerReceiver(UnlockReceiver(), screenStateFilter)
        val isScreenOn = intent.getBooleanExtra(IS_SCREEN_ON, false)
        enableEdgeToEdge()
        setContent {
            Tele_TvTheme {
                NavController(
                    isTv = false,
                    startDestination = if (isScreenOn) NavigationRoute.Channels(DOWNLOAD_PTK_URL) else NavigationRoute.Splash(false),
                    downloadUrl = DOWNLOAD_PTK_URL,
                    typeFactory = TypeFactory.PTK
                )
            }
        }
    }
}