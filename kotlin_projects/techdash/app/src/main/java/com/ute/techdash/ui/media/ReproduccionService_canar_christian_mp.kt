package com.ute.techdash.ui.media

import android.content.ComponentName
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaController
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.MoreExecutors

class ReproduccionServiceCanar : MediaSessionService() {

    private var mediaSession: MediaSession? = null
    private lateinit var reproductor: ExoPlayer

    override fun onCreate() {
        super.onCreate()

        val atributosAudio = AudioAttributes.Builder()
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .setUsage(C.USAGE_MEDIA)
            .build()

        reproductor = ExoPlayer.Builder(this)
            .setAudioAttributes(atributosAudio, /* handleAudioFocus= */ true)
            .setHandleAudioBecomingNoisy(true)
            .build()

        mediaSession = MediaSession.Builder(this, reproductor)
            .build()
    }

    override fun onGetSession(
        controllerInfo: MediaSession.ControllerInfo
    ): MediaSession? = mediaSession

    override fun onDestroy() {
        mediaSession?.run {
            reproductor.release()
            release()
            mediaSession = null
        }
        super.onDestroy()
    }
} // <-- Aquí cierra la clase ReproduccionService

// Función de nivel superior (fuera de la clase) para usarla en tus pantallas
@Composable
fun rememberMediaControllerCanar(): MediaController? {
    val context = LocalContext.current
    var controlador by remember { mutableStateOf<MediaController?>(null) }

    DisposableEffect(context) {
        val token = SessionToken(
            context,
            ComponentName(context, ReproduccionServiceCanar::class.java)
        )

        val futuro = MediaController.Builder(context, token)
            .buildAsync()

        futuro.addListener(
            { controlador = futuro.get() },
            MoreExecutors.directExecutor()
        )

        onDispose {
            futuro.cancel(true)
            controlador?.release()
            controlador = null
        }
    }

    return controlador
}