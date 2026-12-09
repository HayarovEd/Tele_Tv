package com.kvadroks.impuls.tele_tv.login

import com.kvadroks.impuls.tele_tv.resources.uikit.UiText


data class LoginScreenState(
    val message: UiText? = null,
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
)