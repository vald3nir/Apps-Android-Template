package com.vald3nir.projectbase.presentation.features.home

import com.vald3nir.projectbase.domain.dtos.ExemploDTO

internal data class HomeUiModel(
    val items: List<ExemploDTO> = emptyList(),
)