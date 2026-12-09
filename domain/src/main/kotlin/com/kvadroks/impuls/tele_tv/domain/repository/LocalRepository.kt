package com.kvadroks.impuls.tele_tv.domain.repository

import com.kvadroks.impuls.tele_tv.domain.model.TvChannel
import com.kvadroks.impuls.tele_tv.domain.utils.DataError
import com.kvadroks.impuls.tele_tv.domain.utils.ResultWork
import kotlinx.coroutines.flow.Flow

interface LocalRepository {
    suspend fun insertChannel(
        tvChannel: TvChannel
    ): ResultWork<Unit, DataError.LocalDateBase>

    suspend fun getAllChannels(): Flow<ResultWork<List<TvChannel>, DataError.LocalDateBase>>
}