package com.example.examenevalcompose.domain.model

data class Persona (
    val id: Int,
    val nombre: String,
    var libros: MutableList<Libro>
) {}