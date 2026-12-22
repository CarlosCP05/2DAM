package com.example.practicahilt22n.domain.model.juegosModels


import com.example.practicahilt22n.domain.DomainConstantes
import com.google.gson.annotations.SerializedName

data class Juego(
    @SerializedName(DomainConstantes.ID)
    val id: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NOMBRE)
    val nombre: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.FOTO)
    val foto: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.HORAS_JUEGO)
    val horasJuego: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.USUARIO_ID)
    val usuarioId: List<String> = emptyList(),

    @SerializedName(DomainConstantes.USUARIO)
    val usuario: String = DomainConstantes.EMPTY,
)

