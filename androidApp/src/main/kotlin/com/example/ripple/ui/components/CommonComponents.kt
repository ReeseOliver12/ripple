package com.example.ripple.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ripple.ui.model.Status
import com.example.ripple.ui.theme.DarkRipple
import com.example.ripple.ui.theme.LocalRipple

@Composable
fun TopBar(title: String, onBack: (() -> Unit)? = null, action: String? = null, onAction: () -> Unit = {}) =
    Row(Modifier.fillMaxWidth().padding(10.dp).panel(LocalRipple.current, 30.dp).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        if (onBack != null) TextButton(onBack) { Text("‹ Back") }
        T(title, 20, weight = FontWeight.Bold, modifier = Modifier.weight(1f).padding(start = 8.dp))
        if (action != null) TextButton(onAction) { Text(action) }
    }

@Composable
fun AppButton(label: String, enabled: Boolean = true, onClick: () -> Unit) =
    Button(onClick, Modifier.fillMaxWidth().height(52.dp), enabled, RoundedCornerShape(17.dp)) { Text(label) }

@Composable
fun ListRow(title: String, sub: String, onClick: () -> Unit = {}) =
    Column(Modifier.fillMaxWidth().panel(LocalRipple.current, 21.dp).clickable(onClick = onClick).padding(14.dp),
        Arrangement.spacedBy(5.dp)) {
        T(title, 15, weight = FontWeight.Bold)
        T(sub, 12, LocalRipple.current.muted)
    }

enum class UiState { Content, Loading, Empty, Error, Denied, Unavailable }

@Composable
fun StateBox(state: UiState, empty: String, onRetry: () -> Unit = {}, content: LazyListScope.() -> Unit) {
    if (state == UiState.Content) LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp), content = content)
    else Column(Modifier.fillMaxSize().padding(32.dp), Arrangement.Center, Alignment.CenterHorizontally) {
        if (state == UiState.Loading) CircularProgressIndicator()
        else {
            Text(when (state) {
                UiState.Empty -> empty
                UiState.Error -> "Something went wrong"
                UiState.Denied -> "Permission needed. Allow it in phone settings."
                else -> "Unavailable. Check Bluetooth and your connection."
            }, color = LocalRipple.current.muted)
            if (state != UiState.Empty) TextButton(onRetry) { Text("Try again") }
        }
    }
}

data class Message(val id: Int, val text: String, val time: String, val mine: Boolean, val status: Status? = null)

@Composable
fun ChatBubble(m: Message, onInfo: () -> Unit, onRetry: () -> Unit) {
    val r = LocalRipple.current
    val dark = r == DarkRipple
    val bad = m.status == Status.Failed || m.status == Status.NotSent
    val fill = if (m.status == Status.Failed) Color(if (dark) 0xFF4A2139 else 0xFFFFE1E6) else if (m.mine) r.wash else r.panel
    Box(Modifier.fillMaxWidth(), if (m.mine) Alignment.CenterEnd else Alignment.CenterStart) {
        Column(Modifier.widthIn(max = 278.dp).background(fill, RoundedCornerShape(18.dp))
            .clickable(onClick = onInfo).padding(12.dp), Arrangement.spacedBy(6.dp)) {
            Text(m.text, color = r.ink)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                T(m.time, 10, r.muted)
                m.status?.let { T("${it.mark} ${it.label}", 10, if (bad) Color(if (dark) 0xFFFFB4C0 else 0xFFA3142E) else r.accent) }
            }
            if (bad) TextButton(onRetry) { Text("Retry message") }
        }
    }
}
