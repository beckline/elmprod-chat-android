package tech.elmprod.chat.call

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class CallActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val url = intent.getStringExtra(EXTRA_URL)!!
        val token = intent.getStringExtra(EXTRA_TOKEN)!!
        setContent {
            MaterialTheme {
                CallScreen(TokenResponse(url, token))
            }
        }
    }

    companion object {
        private const val EXTRA_URL = "lk_url"
        private const val EXTRA_TOKEN = "lk_token"

        fun start(ctx: Context, tr: TokenResponse) {
            ctx.startActivity(
                Intent(ctx, CallActivity::class.java)
                    .putExtra(EXTRA_URL, tr.url)
                    .putExtra(EXTRA_TOKEN, tr.token)
            )
        }
    }
}
