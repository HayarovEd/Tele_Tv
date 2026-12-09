package com.kvadroks.impuls.tele_tv.login

sealed class UiLoginEvents {
    data object ChannelsNavigationEvent : UiLoginEvents()
}