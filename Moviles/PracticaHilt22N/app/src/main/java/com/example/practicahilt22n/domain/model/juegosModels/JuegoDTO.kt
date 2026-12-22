package com.example.practicahilt22n.domain.model.juegosModels


import com.example.practicahilt22n.domain.DomainConstantes
import com.google.gson.annotations.SerializedName


data class JuegoDTO(
    @SerializedName(DomainConstantes.ID)
    val id: String,

    @SerializedName(DomainConstantes.TITLE)
    val nombre: String,

    @SerializedName(DomainConstantes.BODY)
    val body: String,

    @SerializedName(DomainConstantes.USER_ID)
    val userId: Int = DomainConstantes.USER_ID_INT
)


fun Juego.toDTO(): JuegoDTO {
    val bodyText = buildString {
        append(DomainConstantes.NOMBRE_BODY).append(nombre).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.FOTO_BODY).append(foto).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.HORAS_JUEGO_BODY).append(horasJuego).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.USUARIO_ID_BODY).append(usuarioId)
    }

    return JuegoDTO(
        id = id,
        nombre = nombre,
        body = bodyText,
        userId = DomainConstantes.USER_ID_INT
    )
}


