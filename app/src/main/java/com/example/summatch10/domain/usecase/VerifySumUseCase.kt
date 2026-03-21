package com.example.summatch10.domain.usecase

class VerifySumUseCase {
    operator fun invoke(firstCard: Int, secondCard: Int, target: Int = 10): Boolean {
        return (firstCard + secondCard) == target
    }
}
