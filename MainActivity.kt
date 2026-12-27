package com.meuplayer.fase1

import android.Manifest
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture

private const val RADIO_URL = "https://ice5.somafm.com/groovesalad-128-mp3"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF00E5CC),
                    background = Color.Black,
                    surface = Color(0xFF111111),
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Fase1Screen()
                }
            }
        }
    }
}

@Composable
private fun Fase1Screen() {
    val context = LocalContext.current
    var controller by remember { mutableStateOf<MediaController?>(null) }
    var title by remember { mutableStateOf("Meu Player — Fase 1") }
    var subtitle by remember { mutableStateOf("Prova do player: rádio e música local") }
    var stateText by remember { mutableStateOf("Pronto") }
    var isPlaying by remember { mutableStateOf(false) }
    var hasError by remember { mutableStateOf(false) }
    var notificationGranted by remember {
        mutableStateOf(
            Build.VERSION.SDK_INT < 33 ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
        )
    }

    fun refresh(player: Player) {
        isPlaying = player.isPlaying
        val metadata = player.currentMediaItem?.mediaMetadata
        title = metadata?.title?.toString() ?: "Meu Player — Fase 1"
        subtitle = metadata?.artist?.toString() ?: "Prova do player: rádio e música local"
        val error = player.playerError
        hasError = error != null
        stateText = when {
            error != null -> "Erro: " + (error.message ?: "não foi possível reproduzir")
            player.playbackState == Player.STATE_BUFFERING -> "Conectando..."
            player.isPlaying && player.isCurrentMediaItemLive -> "Ao vivo"
            player.isPlaying -> "Tocando"
            player.currentMediaItem != null -> "Pausado"
            else -> "Pronto"
        }
    }

    DisposableEffect(Unit) {
        val token = SessionToken(context, ComponentName(context, PlayerService::class.java))
        val future: ListenableFuture<MediaController> =
            MediaController.Builder(context, token).buildAsync()
        val listener = object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                refresh(player)
            }
        }
        future.addListener(
            {
                val connected = future.get()
                controller = connected
                connected.addListener(listener)
                refresh(connected)
            },
            ContextCompat.getMainExecutor(context)
        )
        onDispose {
            controller?.removeListener(listener)
            MediaController.releaseFuture(future)
            controller = null
        }
    }

    val notificationLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> notificationGranted = granted }

    fun ensureNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33 && !notificationGranted) {
            notificationLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    val openDocumentLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) {
                // Sem permissão persistente, a música ainda toca nesta sessão.
            }
            val name = queryDisplayName(context, uri) ?: "Música do celular"
            val item = MediaItem.Builder()
                .setUri(uri)
                .setMediaId("local:" + uri.toString())
                .setMediaMetadata(
                    MediaMetadata.Builder()
                        .setTitle(name)
                        .setArtist("Do celular")
                        .build()
                )
                .build()
            controller?.apply {
                setMediaItem(item)
                prepare()
                play()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, fontSize = 16.sp, color = Color.LightGray)
        Spacer(Modifier.height(16.dp))
        Text(stateText, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                ensureNotificationPermission()
                val item = MediaItem.Builder()
                    .setUri(RADIO_URL)
                    .setMediaId("radio:groovesalad")
                    .setMediaMetadata(
                        MediaMetadata.Builder()
                            .setTitle("Groove Salad")
                            .setArtist("SomaFM")
                            .setAlbumTitle("Rádio ao vivo")
                            .build()
                    )
                    .build()
                controller?.apply {
                    setMediaItem(item)
                    prepare()
                    play()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Tocar rádio SomaFM") }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                ensureNotificationPermission()
                openDocumentLauncher.launch(arrayOf("audio/*"))
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Escolher música do celular") }

        Spacer(Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(onClick = {
                controller?.apply {
                    if (currentPosition > 3000) seekTo(0) else seekToPrevious()
                }
            }) { Text("Anterior") }

            Button(onClick = {
                ensureNotificationPermission()
                controller?.apply {
                    if (isPlaying) {
                        pause()
                    } else {
                        if (isCurrentMediaItemLive) {
                            seekTo(currentMediaItemIndex, C.TIME_UNSET)
                        }
                        play()
                    }
                }
            }) { Text(if (isPlaying) "Pausar" else "Tocar") }

            OutlinedButton(onClick = { controller?.seekToNext() }) { Text("Próxima") }
        }

        if (hasError) {
            Spacer(Modifier.height(16.dp))
            OutlinedButton(
                onClick = {
                    controller?.apply {
                        prepare()
                        play()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Tentar novamente") }
        }

        if (!notificationGranted) {
            Spacer(Modifier.height(24.dp))
            Text(
                "Permita as notificações para controlar a música com a tela bloqueada.",
                color = Color.LightGray
            )
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = { ensureNotificationPermission() }) {
                Text("Permitir notificações")
            }
        }
    }
}

private fun queryDisplayName(context: android.content.Context, uri: Uri): String? {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
        ?.use { cursor ->
            if (cursor.moveToFirst()) {
                val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (index >= 0) return cursor.getString(index)
            }
        }
    return null
}
