package com.example.examenevalcompose.domain.useCase

import com.example.examenevalcompose.data.BibliotecaRepository

class CargarPersonasUseCases {
    fun cargarPersona() = BibliotecaRepository.cargarPersonas()
}