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

@Composable
internal fun ColumnScope.Screen(route: Route, go: (Route) -> Unit, back: () -> Unit, home: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var wipe by remember { mutableStateOf(false) }
    fun form(title: String, note: String, button: String, field: String? = null, next: () -> Unit): @Composable () -> Unit = {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), Arrangement.spacedBy(16.dp)) {
            T(title, 30, weight = FontWeight.Bold)
            Text(note)
            if (field != null) OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text(field) }, singleLine = true)
            AppButton(button, field == null || name.isNotBlank(), next)
        }
    }
    when (route) {
        Route.SignIn -> form("Ripple", "Message people nearby.", "Continue with Google") { go(Route.Name) }()
        Route.Name -> form("Your name", "People nearby will see this.", "Continue", "Display name") { go(Route.Permissions) }()
        Route.Permissions -> form("Permissions", "Bluetooth and nearby devices find people. Notifications tell you about new messages.", "Allow and continue", next = home)()
        Route.Chat -> { TopBar("Pajji", back); Conversation(sampleMessages, { go(Route.MessageInfo) }) }
        Route.GroupChat -> { TopBar("Weekend Crew", back, "Info") { go(Route.GroupInfo) }
            Conversation(listOf(Message(0, "Son: Who is coming?", "10:02", false)), { go(Route.MessageInfo) }) }
        Route.MessageInfo -> { TopBar("Message info", back)
            StateBox(UiState.Content, "") { items(listOf("Sent" to "09:35", "Delivered" to "09:35", "Read" to "09:36")) { ListRow(it.first, it.second) } } }
        Route.Person -> { TopBar("Pajji", back); ListRow("Nearby · 12m away", "Not verified")
            AppButton("Message") { go(Route.Chat) }; AppButton("Verify with QR") { go(Route.Scanner) } }
        Route.MyQr -> { TopBar("My QR code", back); StateBox(UiState.Empty, "Your QR code appears here once Identity is connected.") {} }
        Route.Scanner -> { TopBar("Scan QR", back); StateBox(UiState.Unavailable, "", back) {} }
        Route.Contacts -> { TopBar("Contacts", back); ContactsList(go) }
        Route.CreateGroup -> form("New group", "Sample members: Pajji, Son.", "Create group", "Group name") { back(); go(Route.GroupChat) }()
        Route.GroupInfo -> { TopBar("Weekend Crew", back)
            StateBox(UiState.Content, "") {
                items(listOf("You" to "Admin", "Pajji" to "Member", "Son" to "Member")) { ListRow(it.first, it.second) }
                item { AppButton("Leave group", onClick = home) } } }
        Route.Settings -> { TopBar("Settings", back)
            var receipts by rememberSaveable { mutableStateOf(true) }
            var hide by rememberSaveable { mutableStateOf(false) }
            Row(Modifier.padding(20.dp)) { Text("Read receipts", Modifier.weight(1f)); Switch(receipts, { receipts = it }) }
            Row(Modifier.padding(20.dp)) { Text("Hide notification text", Modifier.weight(1f)); Switch(hide, { hide = it }) }
            val preview = LocalPreview.current; val setPreview = LocalSetPreview.current
            TextButton({ setPreview(UiState.entries[(preview.ordinal + 1) % UiState.entries.size]) }) {
                Text("Developer: list state = ${preview.name}") }
            TextButton({ wipe = true }) { Text("Wipe all data") }
            if (wipe) AlertDialog({ wipe = false }, { TextButton({ wipe = false }) { Text("Wipe (sample only)") } },
                dismissButton = { TextButton({ wipe = false }) { Text("Cancel") } }, title = { Text("Wipe all data?") }) }
        Route.Home -> Unit
    }
}
