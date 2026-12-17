package com.example.springcompose

data class Post(
    val id: Int,
    val userId: Int,
    val nombre: String,
    val descripcion: String,
)


fun Post.toModel(): Cosa = Cosa(
    id = id,
    userId = userId,
    nombre = nombre,
    descripcion = descripcion
)