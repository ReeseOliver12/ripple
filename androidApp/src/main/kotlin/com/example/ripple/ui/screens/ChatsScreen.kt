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
fun ChatsScreen(state: ChatsState, onOpenChat: (String) -> Unit) {
    val r = LocalRipple.current
    var query by rememberSaveable { mutableStateOf("") }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp)) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                RippleHeader()
                PageTitle("01 / INBOX", "Chats", "Pick up where you left off.")
                BasicTextField(query, { query = it }, singleLine = true,
                    textStyle = TextStyle(color = r.ink, fontSize = 14.sp),
                    cursorBrush = SolidColor(r.accent),
                    modifier = Modifier.fillMaxWidth().panel(r, 17.dp).padding(16.dp),
                    decorationBox = { field ->
                        Box { if (query.isEmpty()) T("Search chats", 14, r.muted); field() }
                    })
            }
        }
        when (state) {
            ChatsState.Loading -> item { CircularProgressIndicator() }
            is ChatsState.Error -> item { T(state.message, 14) }
            is ChatsState.Content -> {
                val shown = state.chats.filter { it.name.contains(query, ignoreCase = true) }
                if (shown.isEmpty()) item {
                    T(if (query.isEmpty()) "No chats yet" else "No matching chats", 14, r.muted)
                }
                items(shown, key = { it.id }) { ConversationRow(it) { onOpenChat(it.id) } }
            }
        }
    }
}
