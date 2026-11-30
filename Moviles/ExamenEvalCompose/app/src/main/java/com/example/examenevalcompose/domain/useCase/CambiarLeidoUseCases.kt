package com.example.examenevalcompose.domain.useCase

import com.example.examenevalcompose.data.BibliotecaRepository

class CambiarLeidoUseCases {
    fun cambiarLeido(idPersona: Int, idLibro: Int) = BibliotecaRepository.cambiarLeido(idPersona, idLibro)
}