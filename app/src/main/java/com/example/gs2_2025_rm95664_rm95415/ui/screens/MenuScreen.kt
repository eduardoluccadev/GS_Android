package com.example.gs2_2025_rm95664_rm95415.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuScreen(
    onGoToImc: () -> Unit,
    onGoToTeam: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Menu", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onGoToImc,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Cálculo de IMC")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoToTeam,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Equipe")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Voltar para o Login")
        }
    }
}
