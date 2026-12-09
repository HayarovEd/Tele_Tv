package com.kvadroks.impuls.tele_tv.data.repository

import com.kvadroks.impuls.tele_tv.data.handler.convertToTvEpg
import com.kvadroks.impuls.tele_tv.data.handler.ensureSuccess
import com.kvadroks.impuls.tele_tv.data.handler.parseOrThrow
import com.kvadroks.impuls.tele_tv.data.handler.safeApiCall
import com.kvadroks.impuls.tele_tv.data.remote.CategoryResponse
import com.kvadroks.impuls.tele_tv.data.remote.ChannelListResponse
import com.kvadroks.impuls.tele_tv.data.remote.EpgDataResponse
import com.kvadroks.impuls.tele_tv.domain.model.Category
import com.kvadroks.impuls.tele_tv.domain.model.TvChannel
import com.kvadroks.impuls.tele_tv.domain.model.TvEpg
import com.kvadroks.impuls.tele_tv.domain.repository.RemoteRepository
import com.kvadroks.impuls.tele_tv.domain.utils.BASE_URL
import com.kvadroks.impuls.tele_tv.domain.utils.CHANNEL_URL_PREFIX
import com.kvadroks.impuls.tele_tv.domain.utils.DataError
import com.kvadroks.impuls.tele_tv.domain.utils.ResultWork
import io.ktor.client.HttpClient
import io.ktor.client.request.basicAuth
import io.ktor.client.request.forms.submitForm
import io.ktor.client.request.get
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.contentType
import io.ktor.http.parameters

class RemoteRepositoryImpl(
    private val httpClient: HttpClient
) : RemoteRepository {

    override suspend fun authorization(username: String, password: String): ResultWork<Unit, DataError> =
        safeApiCall {
            val response = httpClient.get("login") {
                contentType(ContentType.Application.Json)
                basicAuth(username, password)
            }
            response.ensureSuccess()
        }

    override suspend fun getTvChannels(username: String, password: String): ResultWork<List<TvChannel>, DataError> =
        safeApiCall {
            httpClient.submitForm(
                url = "api/channel/grid",
                formParameters = parameters {
                    append("limit", "500")
                    append("sort", "number")
                }
            ) {
                method = HttpMethod.Post
                basicAuth(username, password)
            }.parseOrThrow<ChannelListResponse>().entries.map {
                TvChannel(
                    tvgChannelNumber = it.number,
                    name = it.name,
                    url = "$BASE_URL$CHANNEL_URL_PREFIX${it.uuid}",
                    tvgLogo = it.iconPublicUrl,
                    tvgId = it.uuid,
                    categoryIds = it.tags
                )
            }
        }

    override suspend fun getEpg(
        username: String, password: String,
        dir: String, start: Int, limit: Int
    ): ResultWork<List<TvEpg>, DataError> = safeApiCall {
        httpClient.submitForm(
            url = "api/epg/events/grid",
            formParameters = parameters {
                append("dir", dir)
                append("start", "$start")
                append("limit", "$limit")
            }
        ) {
            method = HttpMethod.Post
            basicAuth(username, password)
        }.parseOrThrow<EpgDataResponse>().convertToTvEpg()
    }

    override suspend fun getEpgByChannelId(
        username: String, password: String,
        dir: String, start: Int, limit: Int, channelId: String
    ): ResultWork<List<TvEpg>, DataError> = safeApiCall {
        httpClient.submitForm(
            url = "api/epg/events/grid",
            formParameters = parameters {
                append("dir", dir)
                append("start", "$start")
                append("limit", "$limit")
                append("channel", channelId)
            }
        ) {
            method = HttpMethod.Post
            basicAuth(username, password)
        }.parseOrThrow<EpgDataResponse>().convertToTvEpg()
    }

    override suspend fun getCategories(username: String, password: String): ResultWork<List<Category>, DataError> =
        safeApiCall {
            httpClient.get("api/channeltag/list") {
                basicAuth(username, password)
            }.parseOrThrow<CategoryResponse>().entries
                .filter { it.valX !in listOf("TV channels", "SDTV") }
                .map { Category(key = it.key, name = it.valX) }
        }
}
