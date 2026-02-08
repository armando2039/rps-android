package com.example.rps.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rps.data.model.RpsMove
import com.example.rps.viewmodel.RpsUiState
import com.example.rps.viewmodel.RpsViewModel

@Composable
fun RpsScreen(
    viewModel: RpsViewModel,
    paddingValues: PaddingValues
) {
    var selectedMove by remember { mutableStateOf<RpsMove?>(null) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(text = "Piedra, Papel o Tijeras", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Elige tu jugada:")
        Spacer(modifier = Modifier.height(8.dp))

        Row {
            MoveButton("ROCK", selectedMove == RpsMove.ROCK) { selectedMove = RpsMove.ROCK }
            Spacer(modifier = Modifier.width(8.dp))
            MoveButton("PAPER", selectedMove == RpsMove.PAPER) { selectedMove = RpsMove.PAPER }
            Spacer(modifier = Modifier.width(8.dp))
            MoveButton("SCISSORS", selectedMove == RpsMove.SCISSORS) { selectedMove = RpsMove.SCISSORS }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { selectedMove?.let { viewModel.play(it) } },
            enabled = selectedMove != null
        ) {
            Text(text = "Jugar")
        }

        Spacer(modifier = Modifier.height(24.dp))

        when (uiState) {
            is RpsUiState.Idle -> Text(text = "Selecciona una jugada para comenzar")
            is RpsUiState.Loading -> CircularProgressIndicator()
            is RpsUiState.Success -> {
                val result = (uiState as RpsUiState.Success).result
                Text(text = "Tu jugada: ${result.playerMove}")
                Text(text = "Jugada servidor: ${result.serverMove}")
                Text(text = "Resultado: ${result.outcome}")
                Text(text = result.message)
                Text(text = "Regla: ${result.rule}")
                Text(text = "Timestamp: ${result.timestamp}")
            }
            is RpsUiState.Error -> {
                val msg = (uiState as RpsUiState.Error).message
                Text(text = "Error: $msg")
            }
        }
    }
}

@Composable
private fun MoveButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    if (selected) {
        Button(onClick = onClick) { Text(text = label) }
    } else {
        OutlinedButton(onClick = onClick) { Text(text = label) }
    }
}
