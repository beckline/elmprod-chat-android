package tech.elmprod.chat.onboarding

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import tech.elmprod.chat.Brand

/**
 * Чистый UI. Логику логина пробрасываем лямбдой onSignIn().
 * Это позволяет вызвать их штатный usecase из того места, где уже есть VM/DI.
 */
@Composable
fun RirtLoginScreen(
    onSignIn: suspend (serverUrl: String, username: String, password: String) -> Unit,
    onSuccess: () -> Unit,
) {
    var login by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Rirt Chat", style = MaterialTheme.typography.headlineMedium)
        Text("Вход", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = login, onValueChange = { login = it.trim() },
            label = { Text("Логин или @user:elmprod.tech") },
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = pass, onValueChange = { pass = it },
            label = { Text("Пароль") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )

        Button(
            enabled = login.isNotBlank() && pass.isNotBlank() && !loading,
            onClick = {
                scope.launch {
                    loading = true; error = null
                    try {
                        onSignIn(Brand.MATRIX_HOMESERVER, login, pass)
                        onSuccess()
                    } catch (t: Throwable) {
                        error = t.message ?: "Ошибка входа"
                    } finally {
                        loading = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (loading) "Входим…" else "Войти")
        }

        if (error != null) Text(error!!, color = MaterialTheme.colorScheme.error)

        Spacer(Modifier.weight(1f))
        Text("Сервер: ${Brand.MATRIX_HOMESERVER}", style = MaterialTheme.typography.bodySmall)
    }
}
