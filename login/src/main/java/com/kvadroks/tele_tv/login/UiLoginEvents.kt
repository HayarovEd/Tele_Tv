package com.kvadroks.tele_tv.login

sealed class UiLoginEvents {
    data object ChannelsNavigationEvent : UiLoginEvents()
}