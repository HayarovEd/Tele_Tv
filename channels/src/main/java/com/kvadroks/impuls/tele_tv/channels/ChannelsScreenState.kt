package com.kvadroks.impuls.tele_tv.channels

import com.kvadroks.resources.uikit.UiText
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

data class ChannelsScreenState @OptIn(ExperimentalTime::class) constructor(
    val credintial: com.kvadroks.impuls.tele_tv.domain.model.Credintial? = null,
    val tvChannels: List<com.kvadroks.impuls.tele_tv.domain.model.TvChannel> = emptyList(),
    val categories: List<com.kvadroks.impuls.tele_tv.domain.model.Category> = emptyList(),
    val lastTvChannels: List<com.kvadroks.impuls.tele_tv.domain.model.TvChannel> = emptyList(),
    val groupedTvChannels: Map<com.kvadroks.impuls.tele_tv.domain.model.Category, List<com.kvadroks.impuls.tele_tv.domain.model.TvChannel>> = emptyMap(),
    val isLoading: Boolean = false,
    val message: UiText? = null,
    //val focusedChannelId: String? = null,
    val enableUpdate: Boolean = false,
    val isUpdating: Boolean = false,
    val release: com.kvadroks.impuls.tele_tv.domain.model.LastVersionApp? = null,
    val percentDownload: Int = 0,
    val selectedTabIndex: com.kvadroks.impuls.tele_tv.domain.model.Category? = null,
    val currentTime: LocalDateTime = Clock.System.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
)