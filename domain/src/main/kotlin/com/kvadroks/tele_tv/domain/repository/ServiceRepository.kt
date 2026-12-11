package com.kvadroks.tele_tv.domain.repository

interface ServiceRepository {
    fun getVersionName(): Double?
    fun setWakeLock()
    fun releaseWakeLock()
}