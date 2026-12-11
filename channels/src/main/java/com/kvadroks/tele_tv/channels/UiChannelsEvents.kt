package com.kvadroks.tele_tv.channels

sealed class UiChannelsEvents {
    class PlayerNavigationEvent(val channelId: String):UiChannelsEvents()
    data object LoginNavigationEvent:UiChannelsEvents()
}