package com.example.practicahilt22n.data.remote.api

import com.example.practicahilt22n.data.commons.DataConstantes
import com.example.practicahilt22n.domain.model.userModel.ClavesResponse
import com.example.practicahilt22n.domain.model.userModel.LoginDTO
import com.example.practicahilt22n.domain.model.userModel.LoginResponse
import com.example.practicahilt22n.domain.model.userModel.RegistrarClavePublicaRequest
import com.example.practicahilt22n.domain.model.userModel.RegistroRequest
import com.example.practicahilt22n.domain.model.userModel.UsuarioDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface UserApi {
    @POST(DataConstantes.AUTH_LOGIN)
    suspend fun login(
        @Body loginDTO: LoginDTO
    ): LoginResponse

    @POST(DataConstantes.AUTH_REGISTER)
    suspend fun register(
        @Body registroRequest: RegistroRequest
    ): UsuarioDTO

    @GET(DataConstantes.AUTH_REFRESH)
    suspend fun refreshToken(
        @Header(DataConstantes.AUTHORIZATION) token: String,
    ): Response<LoginResponse>

    @POST(DataConstantes.AUTH_REGISTRAR_CLAVE_PUBLICA)
    suspend fun registrarClavePublica(
        @Body request: RegistrarClavePublicaRequest
    ): ClavesResponse


    @GET(DataConstantes.AUTH_USUARIOS)
    suspend fun getAllUsers(): List<UsuarioDTO>


}
