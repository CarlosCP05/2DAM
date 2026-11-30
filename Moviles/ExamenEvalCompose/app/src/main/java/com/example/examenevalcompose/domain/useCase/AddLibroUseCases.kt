package com.example.examenevalcompose.domain.useCase

import com.example.examenevalcompose.data.BibliotecaRepository
import com.example.examenevalcompose.domain.model.Libro

class AddLibroUseCases {
    fun addLibro(idPersona: Int, libro: Libro) = BibliotecaRepository.aniadirLibro(idPersona, libro)
}