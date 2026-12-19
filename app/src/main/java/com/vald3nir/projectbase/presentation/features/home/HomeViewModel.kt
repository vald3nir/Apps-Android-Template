package com.vald3nir.projectbase.presentation.features.home

import androidx.lifecycle.viewModelScope
import com.vald3nir.projectbase.repository.usecases.ExemploUseCase
import com.vald3nir.toolkit.core.baseclasses.BaseUiState
import com.vald3nir.toolkit.core.baseclasses.BaseViewModel
import com.vald3nir.toolkit.core.baseclasses.BaseViewModelParameters
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
internal class HomeViewModel @Inject constructor(
    useCase: ExemploUseCase,
    parameters: BaseViewModelParameters,
) : BaseViewModel(parameters) {

    val uiModel: StateFlow<HomeUiModel> = useCase.exampleFlow()
        .map { HomeUiModel(items = it) }
        .onStart { notifyState(BaseUiState.LoadingState) }
        .onEach { data ->
            if (data.items.isEmpty()) {
                notifyState(BaseUiState.EmptyState)
            } else {
                notifyState(BaseUiState.ShowState(data))
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5_000),
            initialValue = HomeUiModel(),
        )
}
