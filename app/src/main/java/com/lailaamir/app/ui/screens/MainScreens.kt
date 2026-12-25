package com.lailaamir.app.ui.screens

import com.lailaamir.app.ui.theme.*

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.lailaamir.app.model.AppState
import com.lailaamir.app.model.ChatMessage
import com.lailaamir.app.model.FeatureItem
import com.lailaamir.app.ui.theme.AppColors
import com.lailaamir.app.ui.theme.Persona

@Composable
fun LailaAmirRootScreen(
    state: AppState,
    onSelectPersona: (Persona) -> Unit,
    onSelectRoute: (String) -> Unit,
    onSendMessage: (String) -> Unit,
    onToggleFeature: (Int) -> Unit,
    onToggleVpn: () -> Unit,
    onToggleVoice: () -> Unit
) {
    val accent = if (state.activePersona == Persona.LAILA) AppColors.LailaPrimary else AppColors.AmirPrimary
    val glow = if (state.activePersona == Persona.LAILA) AppColors.LailaGlow else AppColors.AmirGlow
    val personaName = if (state.activePersona == Persona.LAILA) "ليلى" else "أمير"
    val personaTag = if (state.activePersona == Persona.LAILA) "الأسود والأحمر • أناقة وحضور" else "الأسود والأزرق • دقة وتحليل"

    Scaffold(
        containerColor = AppColors.ObsidianBlack,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(accent.copy(alpha = 0.28f), AppColors.ObsidianBlack)
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(accent.copy(alpha = 0.22f))
                                .border(1.5.dp, glow, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (state.activePersona == Persona.LAILA) Icons.Rounded.Favorite else Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = glow
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Laila & Amir • $personaName",
                                style = MaterialTheme.typography.titleMedium,
                                color = AppColors.TextPrimary
                            )
                            Text(
                                text = personaTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = AppColors.TextSecondary
                            )
                        }
                    }
                    PersonaSwitchPill(
                        activePersona = state.activePersona,
                        onSelectPersona = onSelectPersona
                    )
                }
            }
        },
        bottomBar = {
            NavigationBar(containerColor = AppColors.CardDark) {
                val tabs = listOf(
                    Triple("home", "الرئيسية", Icons.Rounded.Home),
                    Triple("chat", "المحادثة", Icons.Rounded.ChatBubble),
                    Triple("features", "الـ 32 بند", Icons.Rounded.GridView),
                    Triple("tools", "الأدوات", Icons.Rounded.Tune)
                )
                tabs.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = state.currentRoute == route,
                        onClick = { onSelectRoute(route) },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = accent,
                            selectedTextColor = accent,
                            indicatorColor = accent.copy(alpha = 0.16f),
                            unselectedIconColor = AppColors.TextSecondary,
                            unselectedTextColor = AppColors.TextSecondary
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            when (state.currentRoute) {
                "chat" -> ChatTab(state.messages, accent, personaName, onSendMessage)
                "features" -> FeaturesTab(state.features, accent, onToggleFeature)
                "tools" -> ToolsTab(state, accent, onToggleVpn, onToggleVoice)
                else -> HomeTab(state, accent, glow, onSelectRoute, onToggleVpn)
            }
        }
    }
}

@Composable
private fun PersonaSwitchPill(
    activePersona: Persona,
    onSelectPersona: (Persona) -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(AppColors.ElevatedDark)
            .border(1.dp, AppColors.BorderSubtle, RoundedCornerShape(50))
            .padding(3.dp)
    ) {
        listOf(Persona.LAILA to "ليلى", Persona.AMIR to "أمير").forEach { (persona, title) ->
            val selected = activePersona == persona
            val bg = if (selected) {
                if (persona == Persona.LAILA) AppColors.LailaPrimary else AppColors.AmirPrimary
            } else Color.Transparent
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(bg)
                    .clickable { onSelectPersona(persona) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = title,
                    color = if (selected) Color.White else AppColors.TextSecondary,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun HomeTab(
    state: AppState,
    accent: Color,
    glow: Color,
    onSelectRoute: (String) -> Unit,
    onToggleVpn: () -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.CardDark),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "النواة الموحدة • 32/32 جاهزة",
                        color = glow,
                        style = MaterialTheme.typography.labelSmall
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "تحكم كامل بالمحادثة، الذاكرة، الصوت، الكاميرا، الملفات، البحث، الأتمتة، VPN، وبناء APK.",
                        color = AppColors.TextPrimary,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { onSelectRoute("chat") },
                            colors = ButtonDefaults.buttonColors(containerColor = accent)
                        ) {
                            Text("ابدأ المحادثة")
                        }
                        OutlinedButton(onClick = { onSelectRoute("features") }) {
                            Text("استعرض الـ 32", color = AppColors.TextPrimary)
                        }
                    }
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard("التحسين الذاتي", "${state.selfImproveScore}%", accent, Modifier.weight(1f))
                StatCard("VPN", if (state.vpnConnected) "متصل" else "متوقف", glow, Modifier.weight(1f))
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.CardDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("حماية الشبكة و VPN", color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
                        Text("تبديل سريع لحالة الاتصال", color = AppColors.TextSecondary, style = MaterialTheme.typography.labelSmall)
                    }
                    Switch(
                        checked = state.vpnConnected,
                        onCheckedChange = { onToggleVpn() },
                        colors = SwitchDefaults.colors(checkedTrackColor = accent)
                    )
                }
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.CardDark),
        modifier = modifier.border(1.dp, AppColors.BorderSubtle, RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(title, color = AppColors.TextSecondary, style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, color = color, style = MaterialTheme.typography.headlineMedium)
        }
    }
}

@Composable
private fun ChatTab(
    messages: List<ChatMessage>,
    accent: Color,
    personaName: String,
    onSendMessage: (String) -> Unit
) {
    var input by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    Text(
                        text = "أهلاً بك مع $personaName. اكتب رسالتك أو اطلب أي مهمة من الـ 32 بند.",
                        color = AppColors.TextSecondary
                    )
                }
            }
            items(messages, key = { it.id }) { msg ->
                val bg = if (msg.isUser) accent.copy(alpha = 0.25f) else AppColors.CardDark
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(bg)
                            .border(1.dp, AppColors.BorderSubtle, RoundedCornerShape(14.dp))
                            .padding(12.dp)
                            .widthIn(max = 310.dp)
                    ) {
                        Text(msg.sender, style = MaterialTheme.typography.labelSmall, color = accent)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(msg.text, color = AppColors.TextPrimary)
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("اكتب هنا...") },
                shape = RoundedCornerShape(14.dp)
            )
            IconButton(
                onClick = {
                    if (input.isNotBlank()) {
                        onSendMessage(input.trim())
                        input = ""
                    }
                },
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(accent)
            ) {
                Icon(Icons.Rounded.Send, contentDescription = "إرسال", tint = Color.White)
            }
        }
    }
}

@Composable
private fun FeaturesTab(
    features: List<FeatureItem>,
    accent: Color,
    onToggleFeature: (Int) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 12.dp)
    ) {
        items(features, key = { it.number }) { item ->
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.CardDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${item.number}. ${item.title}", color = AppColors.TextPrimary, fontWeight = FontWeight.Medium)
                        Text(item.category, color = AppColors.TextSecondary, style = MaterialTheme.typography.labelSmall)
                    }
                    Switch(
                        checked = item.enabled,
                        onCheckedChange = { onToggleFeature(item.number) },
                        colors = SwitchDefaults.colors(checkedTrackColor = accent)
                    )
                }
            }
        }
    }
}

@Composable
private fun ToolsTab(
    state: AppState,
    accent: Color,
    onToggleVpn: () -> Unit,
    onToggleVoice: () -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(vertical = 12.dp)
    ) {
        item {
            ToolSwitchRow("الصوت والقراءة الذكية", state.voiceEnabled, accent, onToggleVoice)
        }
        item {
            ToolSwitchRow("اتصال VPN وحماية الشبكة", state.vpnConnected, accent, onToggleVpn)
        }
        item {
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.CardDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("الذاكرة والملاحظات المحفوظة", color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(6.dp))
                    state.memoryNotes.forEach { note ->
                        Text("• $note", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun ToolSwitchRow(
    title: String,
    checked: Boolean,
    accent: Color,
    onToggle: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.CardDark),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title, color = AppColors.TextPrimary)
            Switch(
                checked = checked,
                onCheckedChange = { onToggle() },
                colors = SwitchDefaults.colors(checkedTrackColor = accent)
            )
        }
    }
}
