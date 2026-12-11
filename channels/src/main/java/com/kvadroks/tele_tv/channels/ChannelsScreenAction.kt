package com.kvadroks.tele_tv.channels

import com.kvadroks.tele_tv.domain.model.Category
import com.kvadroks.tele_tv.domain.model.TvChannel

sealed interface ChannelsScreenAction {
    class SaveChosenChannel(val channel: com.kvadroks.tele_tv.domain.model.TvChannel) : ChannelsScreenAction
    data object DownloadUpdate : ChannelsScreenAction
    data object Logout : ChannelsScreenAction
    class UpdateSelectedTabIndex(val category: com.kvadroks.tele_tv.domain.model.Category): ChannelsScreenAction
}