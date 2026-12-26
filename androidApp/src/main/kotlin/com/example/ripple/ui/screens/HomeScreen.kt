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

enum class Tab(val label: String, val icon: String) {
    Ai("AI+", "✦"), Groups("Groups", "◎"), Chats("Chats", "▣"), Nearby("Nearby", "≋"), Profile("Profile", "○")
}

@Composable
fun RippleHome(tab: Tab, onTab: (Tab) -> Unit, onOpen: (Route) -> Unit) {
    val r = LocalRipple.current
    // Flat approximation of the Figma aurora
    val background = Brush.verticalGradient(
        colors = if (r == DarkRipple) listOf(Color(0xFF0A0F24), r.bg, Color(0xFF25204F)) else listOf(r.wash, r.bg, r.bg)
    )
    Column(Modifier.fillMaxSize().background(background).safeDrawingPadding()) {
        Box(Modifier.weight(1f).fillMaxWidth(), Alignment.Center) {
            TabContent(tab, onOpen)
        }
        Row(Modifier.padding(12.dp).fillMaxWidth().panel(r, 29.dp).padding(vertical = 8.dp)) {
            Tab.entries.forEach { item ->
                val selected = item == tab
                Column(Modifier.weight(1f).clickable { onTab(item) },
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(width = 52.dp, height = 36.dp)
                        .background(if (selected) r.blue else Color.Transparent, RoundedCornerShape(17.dp)),
                        Alignment.Center) { T(item.icon, 18, if (selected) Color.White else r.muted) }
                    T(item.label, 10, if (selected) r.accent else r.muted, FontWeight.SemiBold)
                }
            }
        }
    }
}
