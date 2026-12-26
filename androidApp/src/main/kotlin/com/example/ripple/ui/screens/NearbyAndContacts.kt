package com.example.ripple.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import androidx.compose.ui.unit.dp
import com.example.ripple.ui.components.*
import com.example.ripple.ui.model.*
import com.example.ripple.ui.navigation.*
import com.example.ripple.ui.screens.*
import com.example.ripple.ui.theme.*

val LocalPreview = compositionLocalOf { UiState.Content }
val LocalSetPreview = staticCompositionLocalOf<(UiState) -> Unit> { {} }

@Composable
fun RippleHeader() {
    val r = LocalRipple.current
    Row(Modifier.fillMaxWidth().panel(r, 30.dp).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(42.dp).background(r.blue, RoundedCornerShape(14.dp)), Alignment.Center) { T("≋", 22, r.accent) }
        Column(Modifier.weight(1f).padding(start = 11.dp)) {
            T("Ripple", 30, weight = FontWeight.Bold); T("PROXIMITY MESSENGER", 9, r.muted) }
        T("●  Nearby on", 11, r.mint, modifier = Modifier.background(r.mintWash, RoundedCornerShape(14.dp)).padding(9.dp, 6.dp))
    }
}

@Composable
fun PageTitle(eyebrow: String, title: String, sub: String) = Column {
    T(eyebrow, 10, LocalRipple.current.accent, FontWeight.Bold)
    T(title, 36, weight = FontWeight.Bold)
    T(sub, 14, LocalRipple.current.muted)
}

@Composable
internal fun Radar() {
    val r = LocalRipple.current
    Box(Modifier.fillMaxWidth().height(184.dp).panel(r, 21.dp).padding(14.dp)) {
        Canvas(Modifier.fillMaxSize()) {
            listOf(34, 52, 70).forEach { drawCircle(r.line, it.dp.toPx(), style = Stroke(1.dp.toPx())) }
            listOf(Offset(40f, -36f), Offset(-46f, 16f), Offset(51f, 25f)).forEach {
                drawCircle(r.mint, 4.dp.toPx(), center + Offset(it.x.dp.toPx(), it.y.dp.toPx())) }
        }
        T("●  Discovering", 11, r.mint, modifier = Modifier.align(Alignment.TopEnd))
        T("⌁", 22, r.accent, modifier = Modifier.align(Alignment.Center))
        T("3 peers in range", 11, r.muted, modifier = Modifier.align(Alignment.BottomStart))
    }
}

@Composable
fun NearbyScreen(go: (Route) -> Unit) = StateBox(LocalPreview.current, "No one in range") {
    item { RippleHeader() }
    item { PageTitle("02 / DISCOVER", "Nearby", "See who’s within reach.") }
    item { Radar() }
    item { T("PEERS IN RANGE", 10, LocalRipple.current.accent, FontWeight.Bold) }
    items(listOf("Pajji" to "12m away", "Son" to "34m away", "DR DOOM" to "48m away")) { (name, distance) ->
        val r = LocalRipple.current
        Row(Modifier.fillMaxWidth().panel(r, 21.dp).clickable { go(Route.Person) }.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(46.dp).background(r.wash, RoundedCornerShape(16.dp)), Alignment.Center) { T(name.take(1), 18, r.accent) }
            Column(Modifier.weight(1f).padding(start = 9.dp)) {
                T(name, 15, weight = FontWeight.Bold)
                T(distance, 10, r.mint, modifier = Modifier.background(r.mintWash, RoundedCornerShape(10.dp)).padding(14.dp, 3.dp)) }
            FilledTonalButton({ go(Route.Chat) }, shape = RoundedCornerShape(13.dp)) { Text("Message") }
        }
    }
}

@Composable
fun ContactsList(go: (Route) -> Unit) {
    var contacts by remember { mutableStateOf(listOf("Pajji", "Son", "Mina Park")) }
    var blocked by remember { mutableStateOf(setOf<String>()) }
    var editing by remember { mutableStateOf<String?>(null) }
    var newName by remember { mutableStateOf("") }
    StateBox(if (contacts.isEmpty()) UiState.Empty else LocalPreview.current, "No contacts yet") {
        items(contacts) { n ->
            Column {
                ListRow(n, if (n in blocked) "Blocked" else "Contact") { go(Route.Person) }
                Row {
                    TextButton({ editing = n; newName = n }) { Text("Rename") }
                    TextButton({ blocked = if (n in blocked) blocked - n else blocked + n }) { Text(if (n in blocked) "Unblock" else "Block") }
                    TextButton({ contacts = contacts - n }) { Text("Delete") }
                }
            }
        }
    }
    editing?.let { old ->
        AlertDialog({ editing = null },
            { TextButton({ contacts = contacts.map { if (it == old) newName.trim() else it }; editing = null },
                enabled = newName.isNotBlank() && (newName.trim() == old || newName.trim() !in contacts)) { Text("Save") } },
            title = { Text("Rename contact") }, text = { OutlinedTextField(newName, { newName = it }, singleLine = true) })
    }
}
