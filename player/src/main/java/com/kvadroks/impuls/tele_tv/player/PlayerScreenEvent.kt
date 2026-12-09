package com.kvadroks.impuls.tele_tv.player

import com.kvadroks.impuls.tele_tv.resources.uikit.UiText

sealed interface PlayerScreenEvent {
    class UiError(val message: UiText) : PlayerScreenEvent
}