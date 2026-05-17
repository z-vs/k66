package com.example.k66.domain.usecase

import com.example.k66.domain.repository.NobelRepository

class RemoveFavoriteUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(prizeId: Int) = repository.removeFavorite(prizeId)
}