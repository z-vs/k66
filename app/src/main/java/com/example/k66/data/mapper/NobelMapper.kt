package com.example.k66.data.mapper

import com.example.k66.data.remote.dto.LaureateResponseDto
import com.example.k66.data.remote.dto.NobelPrizeResponseDto
import com.example.k66.domain.model.Laureate
import com.example.k66.domain.model.NobelPrize

fun NobelPrizeResponseDto.toDomain() = NobelPrize(
    id = id,
    awardYear = awardYear,
    category = category,
    fullName = fullName,
    motivation = motivation,
    laureates = laureates.map { it.toDomain() }
)

fun LaureateResponseDto.toDomain() = Laureate(
    id = id,
    prizeId = prizeId,
    fullName = fullName,
    portion = portion,
    motivation = motivation,
    portraitUrl = portraitUrl
)