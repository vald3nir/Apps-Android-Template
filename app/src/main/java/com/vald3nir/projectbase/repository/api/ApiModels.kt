package com.vald3nir.projectbase.repository.api

import com.google.gson.annotations.SerializedName

data class ExemploApiModel(
    @SerializedName("id") val id: Long? = null,
    @SerializedName("name") val name: String? = null,
)