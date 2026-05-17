package com.example.k66.domain.usecase

import com.example.k66.domain.repository.NobelRepository

class GetPrizesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(year: Int? = null, category: String? = null) =
        repository.getPrizes(year, category)
}