package com.kvadroks.impuls.tele_tv.domain.repository

interface ServiceRepository {
    fun getVersionName(): Double?
    fun setWakeLock()
    fun releaseWakeLock()
}