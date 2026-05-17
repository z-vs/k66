package com.example.k66.domain.usecase

import com.example.k66.domain.repository.NobelRepository

class GetLaureatesUseCase(private val repository: NobelRepository) {
    suspend operator fun invoke(year: Int, category: String) =
        repository.getLaureates(year, category)
}