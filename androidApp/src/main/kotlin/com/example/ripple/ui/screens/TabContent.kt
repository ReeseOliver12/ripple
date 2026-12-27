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

internal val people = listOf("Pajji" to "Nearby · 12m away", "Son" to "2 hops away", "Mina Park" to "Last seen 10 min ago")

@Composable
fun TabContent(tab: Tab, go: (Route) -> Unit) = Column(Modifier.fillMaxSize()) {
    when (tab) {
        Tab.Chats -> ChatsScreen(when (LocalPreview.current) {
            UiState.Loading -> ChatsState.Loading
            UiState.Content -> ChatsState.Content(sampleChats)
            UiState.Empty -> ChatsState.Content(emptyList())
            else -> ChatsState.Error("Chats could not be loaded")
        }) { go(Route.Chat) }
        Tab.Nearby -> NearbyScreen(go)
        Tab.Groups -> GroupsScreen(go)
        Tab.Ai -> { TopBar("AI+")
            var web by rememberSaveable { mutableStateOf(false) }
            FilterChip(web, { web = !web }, { Text("Web search") }, Modifier.padding(horizontal = 16.dp))
            Conversation(emptyList(), {}) }
        Tab.Profile -> { TopBar("Profile")
            StateBox(UiState.Content, "") {
                items(listOf("My QR code" to Route.MyQr, "Contacts" to Route.Contacts, "Settings" to Route.Settings)) {
                    ListRow(it.first, "Open") { go(it.second) } } } }
    }
}

@Composable
fun GroupsScreen(go: (Route) -> Unit) = StateBox(LocalPreview.current, "No groups yet") {
    item { RippleHeader() }
    item { PageTitle("03 / TOGETHER", "Groups", "Make plans with the people around you.") }
    item { AppButton("+  Create group") { go(Route.CreateGroup) } }
    item { T("YOUR GROUPS", 10, LocalRipple.current.accent, FontWeight.Bold) }
    item { ListRow("Weekend Crew", "4 members · Mina: See you outside!") { go(Route.GroupChat) } }
}
