package com.example.ripple.ui.components

import com.example.ripple.ui.model.ChatItem
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import com.example.ripple.ui.components.*
import com.example.ripple.ui.theme.LocalRipple
import com.example.ripple.ui.theme.RippleColors


@Composable
internal fun T(text: String, size: Int, color: Color = LocalRipple.current.ink,
              weight: FontWeight = FontWeight.Medium, modifier: Modifier = Modifier) =
    Text(text, modifier, color = color, fontSize = size.sp, fontWeight = weight,
        maxLines = 1, overflow = TextOverflow.Ellipsis)

internal fun Modifier.panel(r: RippleColors, radius: Dp) = this
    .background(r.panel, RoundedCornerShape(radius))
    .border(1.dp, r.line, RoundedCornerShape(radius))

@Composable
fun ConversationRow(chat: ChatItem, onClick: () -> Unit) {
    val r = LocalRipple.current
    Row(Modifier.fillMaxWidth().panel(r, 21.dp).clickable(onClick = onClick).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(46.dp).background(r.wash, RoundedCornerShape(16.dp)), Alignment.Center) {
            T(chat.name.take(1), 18, r.accent, FontWeight.Bold)
        }
        Column(Modifier.weight(1f).padding(horizontal = 11.dp), Arrangement.spacedBy(5.dp)) {
            T(chat.name, 15, weight = FontWeight.Bold)
            T(chat.preview, 12, r.muted)
        }
        Column(horizontalAlignment = Alignment.End) {
            T(chat.time, 10, r.muted)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                T(chat.status.mark, 11, r.accent, modifier = Modifier.padding(end = 8.dp)
                    .semantics { contentDescription = chat.status.label })
                Box(Modifier.width(68.dp).background(r.wash, RoundedCornerShape(10.dp))
                    .padding(vertical = 4.dp), Alignment.Center) {
                    T(chat.distance, 9, r.accent, FontWeight.SemiBold)
                }
            }
        }
    }
}
