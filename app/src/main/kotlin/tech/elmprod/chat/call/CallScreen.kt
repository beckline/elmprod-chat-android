package tech.elmprod.chat.call

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun CallScreen(token: TokenResponse) {
    val ctx = LocalContext.current
    val client = remember { LivekitClient(ctx) }
    var status by remember { mutableStateOf("Connecting…") }

    LaunchedEffect(token) {
        status = "Connecting…"
        try {
            withContext(Dispatchers.IO) {
                client.connect(token.url, token.token)
            }
            status = "Connected to LiveKit"
        } catch (t: Throwable) {
            status = "Call error: ${t.message ?: "unknown"}"
        }
    }

    DisposableEffect(Unit) {
        onDispose { client.disconnect() }
    }

    Text(status, modifier = Modifier.fillMaxSize())
}
