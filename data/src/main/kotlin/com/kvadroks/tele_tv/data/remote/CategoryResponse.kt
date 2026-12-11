package com.kvadroks.tele_tv.data.remote


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoryResponse(
    @SerialName("entries")
    val entries: List<com.kvadroks.tele_tv.data.remote.EntryDto>
)