package com.example.summatch10.features.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.summatch10.domain.model.Card
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        generateCards()
    }

    private fun generateCards() {
        val values = mutableListOf<Int>()
        // Generar 8 pares que sumen 10 (Total 16 cartas para 4x4)
        repeat(8) {
            val first = (1..9).random()
            val second = 10 - first
            values.add(first)
            values.add(second)
        }
        values.shuffle()

        val cards = values.map { Card(value = it) }
        _uiState.update { it.copy(cards = cards, score = 0, isGameOver = false) }
    }

    fun onCardClicked(index: Int) {
        val state = _uiState.value
        val card = state.cards[index]

        // Evitar clics si ya está volteada, emparejada o el sistema está procesando
        if (card.isFlipped || card.isMatched || state.isProcessing) return

        if (state.firstSelectedCardIndex == null) {
            // Primer carta seleccionada
            flipCard(index, true)
            _uiState.update { it.copy(firstSelectedCardIndex = index) }
        } else {
            // Segunda carta seleccionada
            flipCard(index, true)
            _uiState.update { it.copy(isProcessing = true) }
            validateMatch(state.firstSelectedCardIndex, index)
        }
    }

    private fun validateMatch(firstIndex: Int, secondIndex: Int) {
        viewModelScope.launch {
            delay(1000) // Pausa para que el usuario vea la segunda carta
            
            val cards = _uiState.value.cards.toMutableList()
            val firstCard = cards[firstIndex]
            val secondCard = cards[secondIndex]

            if (firstCard.value + secondCard.value == 10) {
                // ¡Acierto! Marcar como emparejadas
                cards[firstIndex] = firstCard.copy(isMatched = true)
                cards[secondIndex] = secondCard.copy(isMatched = true)
                
                _uiState.update { it.copy(
                    cards = cards,
                    score = it.score + 10,
                    firstSelectedCardIndex = null,
                    isProcessing = false
                ) }
                checkGameOver()
            } else {
                // Fallo: Voltear de nuevo
                cards[firstIndex] = firstCard.copy(isFlipped = false)
                cards[secondIndex] = secondCard.copy(isFlipped = false)
                
                _uiState.update { it.copy(
                    cards = cards,
                    firstSelectedCardIndex = null,
                    isProcessing = false
                ) }
            }
        }
    }

    private fun flipCard(index: Int, isFlipped: Boolean) {
        val cards = _uiState.value.cards.toMutableList()
        cards[index] = cards[index].copy(isFlipped = isFlipped)
        _uiState.update { it.copy(cards = cards) }
    }

    private fun checkGameOver() {
        if (_uiState.value.cards.all { it.isMatched }) {
            _uiState.update { it.copy(isGameOver = true) }
        }
    }
    
    fun resetGame() {
        generateCards()
    }
}
