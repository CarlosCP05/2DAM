package com.example.examenevalcompose.domain.useCase

import com.example.examenevalcompose.data.BibliotecaRepository

class CargarLibrosUseCases {
    fun cargarLibros(idPersona: Int) = BibliotecaRepository.cargarLibros(idPersona)
}