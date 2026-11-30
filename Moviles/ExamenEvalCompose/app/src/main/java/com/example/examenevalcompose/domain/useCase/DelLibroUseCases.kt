package com.example.examenevalcompose.domain.useCase

import com.example.examenevalcompose.data.BibliotecaRepository

class DelLibroUseCases {
    fun delLibro(idPersona: Int, idLibro: Int) = BibliotecaRepository.borrarLibro(idPersona, idLibro)
}