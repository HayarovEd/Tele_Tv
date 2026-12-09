package com.kvadroks.impuls.tele_tv.data.remote


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChannelListResponse(
    @SerialName("entries")
    val entries: List<com.kvadroks.impuls.tele_tv.data.remote.ChannelResponse>,
    @SerialName("total")
    val total: Int
)