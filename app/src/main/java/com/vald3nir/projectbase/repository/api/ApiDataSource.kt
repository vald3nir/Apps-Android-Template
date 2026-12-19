package com.vald3nir.projectbase.repository.api

import javax.inject.Inject

internal class ApiDataSource @Inject constructor(private val api: ApiService) {
    suspend fun download(): List<ExemploApiModel>? = api.download()
}