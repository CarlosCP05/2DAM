package com.example.practicahilt22n.data.remote.api

import com.example.practicahilt22n.data.commons.DataConstantes
import com.example.practicahilt22n.domain.model.juegosModels.Juego
import retrofit2.http.GET
import retrofit2.http.Path


interface JuegosRest {
    @GET(value = DataConstantes.CHARACTERS)
    suspend fun getAllCharacters(): List<Juego>

    @GET(value = DataConstantes.CHARACTER_ID)
    suspend fun getJuegoById(@Path(DataConstantes.ID) id: String): List<Juego>

}