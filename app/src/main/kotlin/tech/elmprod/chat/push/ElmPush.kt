package tech.elmprod.chat.push

import android.os.Build
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import tech.elmprod.chat.Brand

/**
 * Небольшой «мост», который вызываем ПОСЛЕ успешного логина,
 * когда есть активная Matrix-сессия/клиент.
 *
 * 'client' здесь — адаптируй под реальный тип из Element X (Session/MatrixClient).
 * У него должен быть сервис пушеров с методом регистрации HTTP pusher.
 */
interface HasPushersService {
    suspend fun registerHttpPusher(
        pushKey: String,
        appId: String,
        appDisplayName: String,
        deviceDisplayName: String,
        lang: String,
        url: String,
        append: Boolean,
        format: String
    )
}

fun CoroutineScope.registerElmprodHttpPusher(client: HasPushersService) = launch {
    val token = FirebaseMessaging.getInstance().token.await()
    client.registerHttpPusher(
        pushKey = token,
        appId = Brand.APP_ID,
        appDisplayName = "Rirt Chat",
        deviceDisplayName = Build.MODEL ?: "Android",
        lang = "ru",
        url = Brand.SYGNAL_GATEWAY,
        append = false,
        format = "event_id_only"
    )
}
