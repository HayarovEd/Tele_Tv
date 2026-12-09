package com.kvadroks.impuls.tele_tv.data.handler


import com.kvadroks.impuls.tele_tv.domain.utils.DataError
import com.kvadroks.impuls.tele_tv.domain.utils.ResultWork
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess
import io.ktor.serialization.JsonConvertException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

suspend fun <D> handleWriteToDataBase(data: suspend () -> D): ResultWork<D, DataError.LocalDateBase> {
    return withContext(Dispatchers.IO) {
        try {
            ResultWork.Success(data())

        } catch (e: Exception) {
            e.printStackTrace()
            ResultWork.Error(DataError.LocalDateBase.ERROR_WRITE_DATA)
        }
    }
}

fun <D> handleReadFromDataBase(data: () -> Flow<D>): Flow<ResultWork<D, DataError.LocalDateBase>> {
    return flow<ResultWork<D, DataError.LocalDateBase>> {
        data.invoke().collect { collector ->
            emit(
                ResultWork.Success(collector)
            )
        }
    }.catch {
        emit(
            ResultWork.Error(DataError.LocalDateBase.ERROR_READ_DATA)
        )
    }
}


suspend fun <T> safeApiCall(block: suspend () -> T): ResultWork<T, DataError> =
    withContext(Dispatchers.IO) {
        try {
            ResultWork.Success(block())
        } catch (e: ClientRequestException) {
            when (e.response.status.value) {
                401, 403 -> ResultWork.Error(DataError.Network.UNAUTHORIZED)
                else -> ResultWork.Error(DataError.Network.UNKNOWN)
            }
        } catch (e: ServerResponseException) {
            e.printStackTrace()
            ResultWork.Error(DataError.Network.SERVER_ERROR)
        } catch (e: HttpRequestTimeoutException) {
            e.printStackTrace()
            ResultWork.Error(DataError.Network.REQUEST_TIMEOUT)
        } catch (e: JsonConvertException) {
            e.printStackTrace()
            ResultWork.Error(DataError.SerializationError.FORMAT_ERROR)
        } catch (e: Exception) {
            e.printStackTrace()
            ResultWork.Error(DataError.Network.UNKNOWN)
        }
    }

fun HttpResponse.ensureSuccess() {
    if (!status.isSuccess()) {
        throw ClientRequestException(this, "Unsuccessful status: $status")
    }
}

suspend inline fun <reified T> HttpResponse.parseOrThrow(): T {
    ensureSuccess()
    return body()
}

