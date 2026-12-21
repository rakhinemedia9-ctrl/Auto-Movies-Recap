package com.tuntunlin.automoviesrecap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.compose.runtime.*
import com.tuntunlin.automoviesrecap.ui.AppNav
import com.tuntunlin.automoviesrecap.ui.GoldTheme
import com.tuntunlin.automoviesrecap.ui.LocalBurmese

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bar = SystemBarStyle.dark(android.graphics.Color.BLACK)
        enableEdgeToEdge(statusBarStyle = bar, navigationBarStyle = bar)
        val prefs = getSharedPreferences("settings", MODE_PRIVATE)
        setContent {
            var burmese by remember { mutableStateOf(prefs.getBoolean("burmese", true)) }
            CompositionLocalProvider(LocalBurmese provides burmese) {
                GoldTheme {
                    AppNav(onLanguage = {
                        burmese = it
                        prefs.edit().putBoolean("burmese", it).apply()
                    })
                }
            }
        }
    }
}
