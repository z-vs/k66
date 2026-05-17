package com.example.k66.domain.usecase

import com.example.k66.domain.repository.NobelRepository

class GetFavoritesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke() = repository.getFavorites()
}