package com.example.examenevalcompose

import com.example.examenevalcompose.domain.model.Libro
import com.example.examenevalcompose.domain.model.Persona

data class MainState(
    val personas:List<Persona>,
    val libros: List<Libro>?,
    val personaSeleccionada: Int?,
    val libroSeleccionado: Int?,
    val error: String?
) {}
