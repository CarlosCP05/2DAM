package com.example.examenevalcompose.domain.model

data class Libro (
    val id: Int,
    val titulo: String,
    val autor: String,
    var genero: String,
    var leido: Boolean
) {}