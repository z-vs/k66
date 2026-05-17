package com.example.k66.domain.usecase

import com.example.k66.domain.repository.NobelRepository

class AddFavoriteUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(prizeId: Int) = repository.addFavorite(prizeId)
}