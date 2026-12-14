package com.ute.techdash.ui.notificaciones
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ute.techdash.notificaciones.TokenFcmRepositoryCanar
import com.ute.techdash.utils.PreferenciasRepositoryCanar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaConfigFCMCanar(
    // El ViewModel recibe un repositorio por constructor: sin factory, viewModel() falla en ejecución
    vm: NotificacionesViewModelCanar = LocalContext.current.applicationContext.let { appContext ->
        viewModel(
            factory = viewModelFactory {
                initializer {
                    NotificacionesViewModelCanar(TokenFcmRepositoryCanar(PreferenciasRepositoryCanar(appContext)))
                }
            }
        )
    }
) {
    val token by vm.token.collectAsStateWithLifecycle("")
    val suscripciones by vm.suscripciones.collectAsStateWithLifecycle(emptySet())

    val topics = listOf(
        "noticias" to "Nuevas mascotas disponibles",
        "ofertas" to "Campañas de adopción y vacunación",
        "actualizaciones" to "Estado de tu solicitud de adopción"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Avisos del refugio (push)",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Token FCM
            item {
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            text = "Token del dispositivo",
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = token.ifEmpty { "Obteniendo token..." },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (token.isNotEmpty()) {
                            Spacer(Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = { vm.copiarToken() },
                                modifier = Modifier.align(Alignment.End)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Copiar token")
                            }
                        }
                    }
                }
            }

            // Suscripciones a topics
            item {
                Text(
                    text = "Temas de avisos",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            items(topics) { (topicId, nombre) ->
                val estasSuscrito = topicId in suscripciones
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(nombre, fontWeight = FontWeight.Medium)
                            Text(
                                text = if (estasSuscrito) "Suscrito" else "No suscrito",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (estasSuscrito) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = estasSuscrito,
                            onCheckedChange = { vm.toggleTopic(topicId, it) }
                        )
                    }
                }
            }
        }
    }
}

class NotificacionesViewModelCanar(
    private val tokenRepo: TokenFcmRepositoryCanar
) : ViewModel() {

    private val _token = MutableStateFlow("")
    val token: StateFlow<String> = _token.asStateFlow()

    private val _suscripciones = MutableStateFlow(setOf<String>())
    val suscripciones: StateFlow<Set<String>> = _suscripciones.asStateFlow()

    init {
        viewModelScope.launch {
            _token.value = tokenRepo.obtenerToken() ?: ""
        }
    }

    fun toggleTopic(topic: String, suscribir: Boolean) {
        viewModelScope.launch {
            if (suscribir) {
                tokenRepo.suscribirA(topic)
                _suscripciones.update { it + topic }
            } else {
                tokenRepo.desuscribirDe(topic)
                _suscripciones.update { it - topic }
            }
        }
    }

    fun copiarToken() {
        // Aquí usarías ClipboardManager para copiar al portapapeles
        println("Token copiado: ${_token.value}")
    }
}