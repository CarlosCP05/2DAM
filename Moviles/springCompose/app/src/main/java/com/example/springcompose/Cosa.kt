package com.example.springcompose

data class Cosa(
    val id: Int,
    val userId: Int,
    val nombre: String,
    val descripcion: String,
)
{
    fun Cosa.toModel(): Cosa = Cosa(
        id = id,
        userId = userId,
        nombre = nombre,
        descripcion = descripcion
    )
}