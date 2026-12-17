package com.example.springcompose

import android.util.Log

import retrofit2.HttpException
import java.lang.String.format
import javax.inject.Inject

class JsonPlaceHolderRepository @Inject constructor(
    private val api: JsonPlaceHolderApi
) {

    suspend fun getPosts(): Result<List<Cosa>> {
        return try {

            Result.success(api.getPost().map { it.toModel() })
        } catch (e: HttpException) {
            Log.e("Error http", String.format("ASDAD", e.code(), e.message()))
            Result.failure(e)
        } catch (e: Exception) {
            Log.d("Error",
                format("Error", e.localizedMessage)
            )
            Result.failure(e)
        }
    }
}