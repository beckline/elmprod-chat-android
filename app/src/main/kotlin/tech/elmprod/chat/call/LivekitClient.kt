package tech.elmprod.chat.call

import android.content.Context
import io.livekit.android.LiveKit
import io.livekit.android.room.Room

class LivekitClient(private val context: Context) {
    private var lk: LiveKit? = null
    private var room: Room? = null

    suspend fun connect(url: String, token: String): Room {
        val instance = LiveKit.create(context)
        lk = instance
        val r = instance.connect(url, token) // suspend
        room = r
        // включим медиа по умолчанию
        r.localParticipant.setMicrophoneEnabled(true)
        r.localParticipant.setCameraEnabled(true)
        return r
    }

    fun disconnect() {
        try { room?.disconnect() } catch (_: Throwable) {}
        try { lk?.release() } catch (_: Throwable) {}
        room = null
        lk = null
    }
}
