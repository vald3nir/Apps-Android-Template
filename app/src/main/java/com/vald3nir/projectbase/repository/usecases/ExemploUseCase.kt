package com.vald3nir.projectbase.repository.usecases

import com.vald3nir.projectbase.domain.dtos.ExemploDTO
import com.vald3nir.projectbase.repository.api.ApiDataSource
import com.vald3nir.projectbase.repository.database.dao.ExemploDao
import com.vald3nir.projectbase.repository.database.dao.ExemploEntity
import com.vald3nir.toolkit.core.services.analytics.AnalyticsHelper
import com.vald3nir.toolkit.core.utils.extensions.orZero
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class ExemploUseCase @Inject constructor(
    private val dao: ExemploDao,
    private val dataSource: ApiDataSource,
    private val analyticsHelper: AnalyticsHelper,
) {

    suspend fun fillDatabase() {
        val entities: List<ExemploEntity> = dataSource.download().orEmpty().map {
            ExemploEntity(id = it.id.orZero(), name = it.name.orEmpty())
        }
        analyticsHelper.onLog("Saving: ${entities.size} entities")
        dao.clearAndInsertAll(entities)
    }

    fun exampleFlow(): Flow<List<ExemploDTO>> = dao.getAllFlow().map { list ->
        list.map { ExemploDTO(id = it.id, name = it.name) }
    }
}