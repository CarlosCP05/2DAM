package com.example.Examenes.RecyclerView.domain.useCases

import com.example.Examenes.RecyclerView.data.Alumnos

class ObtenerAlumnosUseCase {
    fun obtenerAlumnos() = Alumnos.dameLista()
}