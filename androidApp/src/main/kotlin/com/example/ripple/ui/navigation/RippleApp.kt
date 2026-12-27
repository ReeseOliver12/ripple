package com.example.ripple.ui.navigation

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

enum class Route { SignIn, Name, Permissions, Home, Chat, MessageInfo, Person, MyQr, Scanner,
    Contacts, CreateGroup, GroupChat, GroupInfo, Settings }

/** backHandler: on Android pass { on, back -> BackHandler(on, back) }. */
@Composable
fun RippleApp(backHandler: @Composable (Boolean, () -> Unit) -> Unit = { _, _ -> }) = RippleTheme {
    var stack by rememberSaveable { mutableStateOf(listOf(Route.SignIn.name)) }
    var tab by rememberSaveable { mutableStateOf(Tab.Chats) }
    val go: (Route) -> Unit = { if (stack.last() != it.name) stack = stack + it.name }
    val back: () -> Unit = { if (stack.size > 1) stack = stack.dropLast(1) }
    backHandler(stack.size > 1, back)
    val r = LocalRipple.current
    var preview by rememberSaveable { mutableStateOf(UiState.Content) }
    CompositionLocalProvider(LocalPreview provides preview, LocalSetPreview provides { preview = it }) {
    Surface(Modifier.fillMaxSize(), color = r.base) {
        when (val route = Route.valueOf(stack.last())) {
            Route.Home -> RippleHome(tab, { tab = it }, go)
            else -> Column(Modifier.safeDrawingPadding()) { Screen(route, go, back) { stack = listOf(Route.Home.name) } }
        }
    }
    }
}
