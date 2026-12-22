package com.example.practicahilt22n.data.remote.api

import com.example.practicahilt22n.data.modelo.Post
import com.example.practicahilt22n.data.commons.DataConstantes
import com.example.practicahilt22n.domain.model.juegosModels.JuegoDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


// Eliminar las inneccesarias
interface JsonPlaceholderApi {


    @GET("posts")
    suspend fun nombreBonitoParaQSeVeaBienLoQueSeHace(): List<Post>

    @GET("posts")
    suspend fun nombreBonitoParaQSeVeaBienLoQueSeHaceConResponseParaControlarMejorlaRespuesta(): Response<List<Post>>

    @POST(DataConstantes.POSTS)
    suspend fun createJuego(@Body juego: JuegoDTO): JuegoDTO

    @PUT(DataConstantes.POSTS_ID)
    suspend fun updateJuego(@Path(DataConstantes.ID) id: String, @Body juego: JuegoDTO): JuegoDTO

    @DELETE(DataConstantes.POSTS_ID)
    suspend fun deleteJuego(@Path(DataConstantes.ID) id: String)

}

