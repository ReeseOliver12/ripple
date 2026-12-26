package com.example.ripple.ui.components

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

internal val sampleMessages = listOf(Message(0, "Meet at the east entrance?", "09:34", false)) +
    Status.entries.mapIndexed { i, s -> Message(i + 1, "Sample: ${s.label.lowercase()}", "09:${35 + i}", true, s) }

@Composable
fun ColumnScope.Conversation(initial: List<Message>, onInfo: () -> Unit, state: UiState = UiState.Content) {
    var messages by remember { mutableStateOf(initial) }
    var draft by rememberSaveable { mutableStateOf("") }
    Box(Modifier.weight(1f)) {
        StateBox(if (messages.isEmpty() && state == UiState.Content) UiState.Empty else state, "No messages yet. Say hello.") {
            items(messages, key = { it.id }) { m ->
                ChatBubble(m, onInfo) { messages = messages.map { if (it.id == m.id) it.copy(status = Status.Waiting) else it } }
            }
        }
    }
    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(draft, { draft = it }, Modifier.weight(1f), placeholder = { Text("Message") }, maxLines = 4)
        Button({
            messages = messages + Message(messages.size, draft.trim(), "Now", true, Status.Waiting); draft = ""
        }, Modifier.padding(start = 8.dp), enabled = draft.isNotBlank()) { Text("↑") }
    }
}
