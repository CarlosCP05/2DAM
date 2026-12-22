package com.example.practicahilt22n.data.repositories

import android.util.Log
import com.example.practicahilt22n.data.commons.DataConstantes
import com.example.practicahilt22n.data.commons.ErrorHandler
import com.example.practicahilt22n.data.commons.NetworkResult
import com.example.practicahilt22n.data.remote.api.UserApi
import com.example.practicahilt22n.domain.model.userModel.ClavesResponse
import com.example.practicahilt22n.domain.model.userModel.LoginDTO
import com.example.practicahilt22n.domain.model.userModel.LoginResponse
import com.example.practicahilt22n.domain.model.userModel.RegistrarClavePublicaRequest
import com.example.practicahilt22n.domain.model.userModel.RegistroRequest
import com.example.practicahilt22n.domain.model.userModel.UsuarioDTO
import retrofit2.HttpException
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userApi: UserApi
) {

    suspend fun login(loginDTO: LoginDTO): NetworkResult<LoginResponse> {
        return try {
            val response = userApi.login(loginDTO)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun register(registerRequest: RegistroRequest): NetworkResult<UsuarioDTO> {
        return try {
            val response = userApi.register(registerRequest)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getRegisterErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun registrarClavePublica(publicKey: String, firma: String): NetworkResult<ClavesResponse> {
        return try {
            val request = RegistrarClavePublicaRequest(publicKey, firma)
            val response = userApi.registrarClavePublica(request)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun getAllUsers(): NetworkResult<List<UsuarioDTO>> {
        return try {
            val response = userApi.getAllUsers()
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }
}