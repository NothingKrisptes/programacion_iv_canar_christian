package com.ute.techdash.ui.media

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ute.techdash.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaStreamingCanar() {
    val context = LocalContext.current
    val videoLocalUri = remember(context) {
        "android.resource://${context.packageName}/${R.raw.video}"
    }
    var modo by remember { mutableStateOf<ModoMediaCanar>("video") }

    // Playlists de ejemplo: audios sobre cuidado y adopción de mascotas
    val playlistAudio = remember {
        listOf(
            PistaAudioCanar(
                id       = 1,
                titulo   = "Cuidados básicos de tu mascota",
                artista  = "Refugio Huellitas",
                urlAudio = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
            ),
            PistaAudioCanar(
                id       = 2,
                titulo   = "Consejos para adoptar",
                artista  = "Refugio Huellitas",
                urlAudio = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
            ),
            PistaAudioCanar(
                id       = 3,
                titulo   = "Alimentación saludable",
                artista  = "Refugio Huellitas",
                urlAudio = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Videos y audios de mascotas", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Selector de modo
            TabRow(selectedTabIndex = if (modo == "video") 0 else 1) {
                Tab(
                    selected = modo == "video",
                    onClick  = { modo = "video" },
                    text     = { Text("Video") },
                    icon     = { Icon(Icons.Default.VideoLibrary, null) }
                )
                Tab(
                    selected = modo == "audio",
                    onClick  = { modo = "audio" },
                    text     = { Text("Audio") },
                    icon     = { Icon(Icons.Default.LibraryMusic, null) }
                )
            }

            when (modo) {
                "video" -> {
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Reproductor de video sobre adopción y cuidado
                        ReproductorVideoUrlCanar(
                            url      = videoLocalUri,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                        )

                        Spacer(Modifier.height(16.dp))

                        // Información del video
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                text       = "Adopta, no compres: conoce a tus nuevos amigos",
                                style      = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text  = "Video sobre adopción responsable y cuidado de mascotas · Refugio Huellitas",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                AssistChip(onClick = {}, label = { Text("HD") })
                                AssistChip(onClick = {}, label = { Text("Adopción") })
                            }
                        }
                    }
                }

                "audio" -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        ReproductorAudioCanar(
                            playlist = playlistAudio,
                        )
                    }
                }
            }
        }
    }
}

// Alias de tipo para el modo de media
private typealias ModoMediaCanar = String