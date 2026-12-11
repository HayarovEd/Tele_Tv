package com.kvadroks.tele_tv.channels

import com.kvadroks.tele_tv.resources.uikit.UiText
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

data class ChannelsScreenState(
    val credintial: com.kvadroks.tele_tv.domain.model.Credintial? = null,
    val tvChannels: List<com.kvadroks.tele_tv.domain.model.TvChannel> = emptyList(),
    val categories: List<com.kvadroks.tele_tv.domain.model.Category> = emptyList(),
    val lastTvChannels: List<com.kvadroks.tele_tv.domain.model.TvChannel> = emptyList(),
    val groupedTvChannels: Map<com.kvadroks.tele_tv.domain.model.Category, List<com.kvadroks.tele_tv.domain.model.TvChannel>> = emptyMap(),
    val isLoading: Boolean = false,
    val message: UiText? = null,
    //val focusedChannelId: String? = null,
    val enableUpdate: Boolean = false,
    val isUpdating: Boolean = false,
    val release: com.kvadroks.tele_tv.domain.model.LastVersionApp? = null,
    val percentDownload: Int = 0,
    val selectedTabIndex: com.kvadroks.tele_tv.domain.model.Category? = null,
    val currentTime: LocalDateTime = Clock.System.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
)