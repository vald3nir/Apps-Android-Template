package com.vald3nir.projectbase.repository.api

import com.vald3nir.projectbase.BuildConfig
import com.vald3nir.toolkit.core.services.rest.interceptors.MockParam
import retrofit2.http.GET

internal interface ApiService {

    @MockParam(path = "mocks/exemplo.json", load = BuildConfig.ENABLE_API_MOCK)
    @GET("download/exemplo")
    suspend fun download(): List<ExemploApiModel>?
}