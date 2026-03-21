package com.example.summatch10.features.game

import com.example.summatch10.domain.model.Card

data class GameUiState(
    val cards: List<Card> = emptyList(),
    val score: Int = 0,
    val firstSelectedCardIndex: Int? = null,
    val isGameOver: Boolean = false,
    val isProcessing: Boolean = false // Para evitar clics durante la validación
)
