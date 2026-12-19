package com.vald3nir.projectbase.presentation.features.home

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.vald3nir.projectbase.domain.dtos.ExemploDTO

internal class HomeProvider : PreviewParameterProvider<HomeUiModel> {
    override val values: Sequence<HomeUiModel> = sequenceOf(generateFakeData())
}

private fun generateFakeData() = HomeUiModel(
    items = listOf(
        ExemploDTO(id = 1, name = "Item 1"),
        ExemploDTO(id = 2, name = "Item 2"),
        ExemploDTO(id = 3, name = "Item 3")
    )
)