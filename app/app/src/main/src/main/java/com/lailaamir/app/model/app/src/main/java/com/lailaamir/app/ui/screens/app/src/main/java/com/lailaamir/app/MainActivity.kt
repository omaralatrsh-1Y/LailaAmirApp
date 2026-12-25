package com.lailaamir.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.lailaamir.app.model.AppState
import com.lailaamir.app.model.ChatMessage
import com.lailaamir.app.ui.screens.LailaAmirRootScreen
import com.lailaamir.app.ui.theme.LailaAmirTheme
import com.lailaamir.app.ui.theme.Persona
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var state by remember { mutableStateOf(AppState()) }

            LailaAmirTheme(persona = state.activePersona) {
                LailaAmirRootScreen(
                    state = state,
                    onSelectPersona = { persona ->
                        state = state.copy(activePersona = persona)
                    },
                    onSelectRoute = { route ->
                        state = state.copy(currentRoute = route)
                    },
                    onSendMessage = { text ->
                        val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                        val userMsg = ChatMessage(
                            id = "u_${System.currentTimeMillis()}",
                            sender = "أنت",
                            text = text,
                            isUser = true,
                            timestamp = time
                        )
                        val personaName = if (state.activePersona == Persona.LAILA) "ليلى" else "أمير"
                        val reply = ChatMessage(
                            id = "a_${System.currentTimeMillis() + 1}",
                            sender = personaName,
                            text = "تم استلام طلبك ($text) ضمن النواة الموحدة لـ 32 بنداً.",
                            isUser = false,
                            timestamp = time
                        )
                        state = state.copy(messages = state.messages + userMsg + reply)
                    },
                    onToggleFeature = { num ->
                        val updated = state.features.map {
                            if (it.number == num) it.copy(enabled = !it.enabled) else it
                        }
                        state = state.copy(features = updated)
                    },
                    onToggleVpn = {
                        state = state.copy(vpnConnected = !state.vpnConnected)
                    },
                    onToggleVoice = {
                        state = state.copy(voiceEnabled = !state.voiceEnabled)
                    }
                )
            }
        }
    }
}
