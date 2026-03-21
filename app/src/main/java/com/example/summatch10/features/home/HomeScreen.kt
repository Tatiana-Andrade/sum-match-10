package com.example.summatch10.features.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.summatch10.R

@Composable
fun HomeScreen(
    onNavigateToGame: (String) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val userName = viewModel.userName
    val isNameValid = viewModel.isNameValid

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Imagen del Logo (logo.jpeg)
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de SumMatch 10",
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Título del juego
        Text(
            text = "SumMind",
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Descripción breve
        Text(
            text = "Encuentra pares de cartas que sumen exactamente 10 para ganar puntos.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Input de Nombre
        OutlinedTextField(
            value = userName,
            onValueChange = { viewModel.onNameChange(it) },
            label = { Text("Tu Nombre") },
            placeholder = { Text("Ej. Juan") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = userName.isNotEmpty() && !isNameValid,
            supportingText = {
                if (userName.isNotEmpty() && !isNameValid) {
                    Text("El nombre debe tener al menos 3 caracteres")
                }
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (isNameValid) onNavigateToGame(userName)
                }
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón Jugar
        Button(
            onClick = { onNavigateToGame(userName) },
            enabled = isNameValid,
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(
                text = "¡A JUGAR!",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
