package com.example.summatch10.domain.model

import java.util.UUID

data class Card(
    val id: String = UUID.randomUUID().toString(),
    val value: Int,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)
