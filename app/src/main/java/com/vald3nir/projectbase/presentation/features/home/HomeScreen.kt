package com.vald3nir.projectbase.presentation.features.home

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.vald3nir.projectbase.presentation.components.AppPreview
import com.vald3nir.toolkit.core.baseclasses.BaseUiState
import com.vald3nir.toolkit.designsystem.components.ToolkitSpacingMd
import com.vald3nir.toolkit.designsystem.components.ToolkitSpacingXs
import com.vald3nir.toolkit.designsystem.extensions.ToolkitPreviewContainer
import com.vald3nir.toolkit.designsystem.templates.ToolkitColumn
import com.vald3nir.toolkit.designsystem.templates.ToolkitLoadingFullscreen

@Composable
internal fun HomeScreen(viewModel: HomeViewModel = hiltViewModel(), onRedirectToInput: () -> Unit) {
    val uiModel by viewModel.uiModel.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    if (uiState is BaseUiState.LoadingState) {
        ToolkitLoadingFullscreen()
    } else {
        ScreenContent(
            uiModel = uiModel
        )
    }
}

@Composable
private fun ScreenContent(uiModel: HomeUiModel) {
    ToolkitColumn(
        modifier = Modifier.padding(
            vertical = ToolkitSpacingXs,
            horizontal = ToolkitSpacingMd
        )
    ) {
        // todo implements
    }
}

@AppPreview
@Composable
private fun Preview(@PreviewParameter(HomeProvider::class) uiModel: HomeUiModel) {
    ToolkitPreviewContainer {
        ScreenContent(uiModel)
    }
}