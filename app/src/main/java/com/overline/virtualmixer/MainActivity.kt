
package com.overline.virtualmixer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class Channel(
    val name: String,
    val level: Float = 0.75f,
    val muted: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VirtualMixerApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VirtualMixerApp() {
    var channels by remember {
        mutableStateOf(
            listOf(
                Channel("CHANNEL 1"),
                Channel("CHANNEL 2"),
                Channel("CHANNEL 3")
            )
        )
    }

    var master by remember { mutableFloatStateOf(0.80f) }
    var masterMuted by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("VIRTUAL MIXER") }
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card {
                        Column(
                            Modifier.fillMaxWidth().padding(16.dp)
                        ) {
                            Text("MASTER")
                            Text(
                                if (masterMuted) "MUTE"
                                else "${(master * 100).toInt()} %"
                            )
                            Slider(
                                value = master,
                                onValueChange = { master = it },
                                enabled = !masterMuted
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Mute master")
                                Spacer(Modifier.weight(1f))
                                Switch(
                                    checked = masterMuted,
                                    onCheckedChange = { masterMuted = it }
                                )
                            }
                        }
                    }
                    Text("CHANNELS")
                }

                items(channels.indices.toList()) { index ->
                    val channel = channels[index]

                    Card {
                        Column(
                            Modifier.fillMaxWidth().padding(16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(channel.name)
                                Spacer(Modifier.weight(1f))
                                Text(
                                    if (channel.muted) "MUTED"
                                    else "${(channel.level * 100).toInt()} %"
                                )
                            }

                            Slider(
                                value = channel.level,
                                onValueChange = { value ->
                                    channels = channels.toMutableList().also {
                                        it[index] = channel.copy(level = value)
                                    }
                                },
                                enabled = !channel.muted
                            )

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Mute")
                                Spacer(Modifier.weight(1f))
                                Switch(
                                    checked = channel.muted,
                                    onCheckedChange = { muted ->
                                        channels = channels.toMutableList().also {
                                            it[index] = channel.copy(muted = muted)
                                        }
                                    }
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        "Prototype 0.1 - Démonstration uniquement. " +
                            "Aucun traitement audio réel n'est actif.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
