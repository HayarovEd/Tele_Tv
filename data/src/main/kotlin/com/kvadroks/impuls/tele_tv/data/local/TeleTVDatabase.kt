package com.kvadroks.impuls.tele_tv.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        _root_ide_package_.com.kvadroks.impuls.tele_tv.data.local.TvChannelEntity::class],
    version = 1
)
@TypeConverters(_root_ide_package_.com.kvadroks.impuls.tele_tv.data.local.Converters::class)
abstract class TeleTVDatabase : RoomDatabase() {
    abstract val channelDao: com.kvadroks.impuls.tele_tv.data.local.ChannelDao
}