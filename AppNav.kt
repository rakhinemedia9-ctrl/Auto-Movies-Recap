@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.tuntunlin.automoviesrecap.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*

@Composable
fun AppNav(onLanguage: (Boolean) -> Unit) {
    val nav = rememberNavController()
    val route = nav.currentBackStackEntryAsState().value?.destination?.route ?: "home"
    val tabs = listOf(
        Triple("home", Icons.Filled.Home, tr("Home", "ပင်မ")),
        Triple("library", Icons.AutoMirrored.Filled.List, tr("Projects", "ပရောဂျက်")),
        Triple("settings", Icons.Filled.Settings, tr("Settings", "ဆက်တင်"))
    )
    fun go(to: String) = nav.navigate(to) { launchSingleTop = true }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Auto Movies Recap", color = Gold) },
                navigationIcon = {
                    if (route != "home") IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, tr("Back", "နောက်သို့"))
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                tabs.forEach { (id, icon, label) ->
                    NavigationBarItem(
                        selected = route == id,
                        onClick = {
                            if (id == "home") nav.popBackStack("home", false) else go(id)
                        },
                        icon = { Icon(icon, null) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { pad ->
        NavHost(nav, startDestination = "home", modifier = Modifier.padding(pad)) {
            composable("home") { HomeScreen(::go) }
            composable("import") { ImportScreen(::go) }
            composable("recap") { RecapSettingsScreen(::go) }
            composable("processing") { ProcessingScreen(::go) }
            composable("preview") { PreviewScreen(::go) }
            composable("export") { ExportScreen() }
            composable("library") { LibraryScreen() }
            composable("settings") { SettingsScreen(onLanguage) }
        }
    }
}
