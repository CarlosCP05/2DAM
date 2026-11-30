package com.example.examenevalcompose.domain.useCase

import com.example.examenevalcompose.data.BibliotecaRepository

class DelPersonaUseCases {
    fun delPersona(idPersona: Int): Boolean {
        return BibliotecaRepository.borrarPersona(idPersona)
    }
}