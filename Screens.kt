@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.tuntunlin.automoviesrecap.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
private fun Page(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, color = Gold)
        content()
        Text("Developer: TunTunLin", style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
private fun Note(text: String) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Text(text, Modifier.padding(16.dp))
    }
}

@Composable
private fun Action(text: String, enabled: Boolean = true, onClick: () -> Unit) {
    Button(onClick, Modifier.fillMaxWidth(), enabled = enabled) { Text(text) }
}

@Composable
fun HomeScreen(go: (String) -> Unit) {
    val items = listOf(
        Triple("import", Icons.Filled.Add, tr("Import movie", "ရုပ်ရှင်ထည့်ရန်")),
        Triple("recap", Icons.Filled.Build, tr("Recap settings", "Recap ပြင်ဆင်ရန်")),
        Triple("library", Icons.AutoMirrored.Filled.List, tr("Project library", "ပရောဂျက်များ")),
        Triple("settings", Icons.Filled.Settings, tr("Settings", "ဆက်တင်"))
    )
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                tr("Your offline recap studio", "အင်တာနက်မလိုသော Recap စတူဒီယို"),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold, color = Gold
            )
        }
        items(items) { (route, icon, label) ->
            Card(onClick = { go(route) }, shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Icon(icon, null, Modifier.size(36.dp), tint = Gold)
                    Spacer(Modifier.height(12.dp))
                    Text(label)
                }
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) { Text("Developer: TunTunLin") }
    }
}

@Composable
fun ImportScreen(go: (String) -> Unit) = Page(tr("Import movie", "ရုပ်ရှင်ထည့်ရန်")) {
    Note(tr("File selection arrives in Stage 2.", "ဖိုင်ရွေးခြင်းကို Stage 2 တွင် ထည့်ပါမည်။"))
    Action(tr("Choose video", "ဗီဒီယိုရွေးရန်"), enabled = false) {}
    Action(tr("Next screen", "နောက်စာမျက်နှာ")) { go("recap") }
}

@Composable
private fun Choice(label: String, options: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    Text(label)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEachIndexed { i, name ->
            FilterChip(selected == i, onClick = { onSelect(i) }, label = { Text(name) })
        }
    }
}

@Composable
fun RecapSettingsScreen(go: (String) -> Unit) = Page(tr("Recap settings", "Recap ပြင်ဆင်ရန်")) {
    var narration by rememberSaveable { mutableIntStateOf(0) }
    var subtitles by rememberSaveable { mutableIntStateOf(0) }
    var speed by rememberSaveable { mutableFloatStateOf(1f) }
    val languages = listOf("မြန်မာ", "English")
    Choice(tr("Narration", "ဇာတ်ကြောင်းပြောသံ"), languages, narration) { narration = it }
    Choice(tr("Subtitles", "စာတန်းထိုး"), languages, subtitles) { subtitles = it }
    Text(tr("Voice speed", "အသံအမြန်နှုန်း") + ": %.1fx".format(speed))
    Slider(speed, { speed = it }, valueRange = 0.5f..2f)
    Note(tr("These choices are not saved to a project yet.", "ဤရွေးချယ်မှုများကို ပရောဂျက်ထဲ မသိမ်းသေးပါ။"))
    Action(tr("Next screen", "နောက်စာမျက်နှာ")) { go("processing") }
}

@Composable
fun ProcessingScreen(go: (String) -> Unit) = Page(tr("Processing", "လုပ်ဆောင်ခြင်း")) {
    Note(tr(
        "Nothing is being processed. Scene detection, speech and story analysis come in Stages 3–5.",
        "ယခု ဘာမှ မလုပ်ဆောင်သေးပါ။ Scene ခွဲခြင်း၊ အသံနားလည်ခြင်းနှင့် ဇာတ်လမ်းခွဲခြမ်းခြင်းကို Stage 3–5 တွင် ထည့်ပါမည်။"
    ))
    Action(tr("Next screen", "နောက်စာမျက်နှာ")) { go("preview") }
}

@Composable
fun PreviewScreen(go: (String) -> Unit) = Page(tr("Video preview", "ဗီဒီယိုကြည့်ရန်")) {
    Note(tr("No video yet. Playback arrives in Stage 2.", "ဗီဒီယို မရှိသေးပါ။ ဖွင့်ကြည့်ခြင်းကို Stage 2 တွင် ထည့်ပါမည်။"))
    Action(tr("Next screen", "နောက်စာမျက်နှာ")) { go("export") }
}

@Composable
fun ExportScreen() = Page(tr("Export", "ထုတ်ယူရန်")) {
    Note(tr("1920×1080 MP4 export arrives in Stage 8.", "1920×1080 MP4 ထုတ်ယူခြင်းကို Stage 8 တွင် ထည့်ပါမည်။"))
    Action(tr("Export MP4", "MP4 ထုတ်ရန်"), enabled = false) {}
}

@Composable
fun LibraryScreen() = Page(tr("Project library", "ပရောဂျက်များ")) {
    Note(tr("No projects yet.", "ပရောဂျက် မရှိသေးပါ။"))
}

@Composable
fun SettingsScreen(onLanguage: (Boolean) -> Unit) = Page(tr("Settings", "ဆက်တင်")) {
    Choice(
        tr("App language", "App ဘာသာစကား"),
        listOf("မြန်မာ", "English"),
        if (LocalBurmese.current) 0 else 1
    ) { onLanguage(it == 0) }
    Note(tr("No account. No internet permission.", "အကောင့်မလိုပါ။ အင်တာနက်ခွင့်ပြုချက် မယူပါ။"))
}
