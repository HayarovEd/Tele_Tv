package com.kvadroks.impuls.tele_tv.data.remote


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GroupResponseDto(
    @SerialName("app")
    val appResponseDto: com.kvadroks.impuls.tele_tv.data.remote.AppResponseDto,
    @SerialName("createdDate")
    val createdDate: String,
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String
)