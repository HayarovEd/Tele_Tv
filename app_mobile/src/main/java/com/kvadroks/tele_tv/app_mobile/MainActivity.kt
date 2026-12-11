package com.kvadroks.tele_tv.app_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kvadroks.base_module.navigation.NavController
import com.kvadroks.tele_tv.domain.utils.DOWNLOAD_TV_URL
import com.kvadroks.tele_tv.resources.model.NavigationRoute
import com.kvadroks.tele_tv.resources.model.TypeFactory
import com.kvadroks.tele_tv.resources.theme.Tele_TvTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            setContent {
                Tele_TvTheme {
                    NavController(
                        isTv = true,
                        startDestination = NavigationRoute.Splash(true),
                        downloadUrl = DOWNLOAD_TV_URL,
                        typeFactory = TypeFactory.TELE
                    )
                }
            }
        }
    }
}