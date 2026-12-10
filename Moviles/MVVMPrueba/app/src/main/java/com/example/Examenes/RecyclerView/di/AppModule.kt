package com.example.Examenes.RecyclerView.di

import com.example.Examenes.RecyclerView.domain.useCases.DelAlumnoUseCase
import com.example.Examenes.RecyclerView.domain.useCases.ObtenerAlumnosUseCase

object AppModule {
    val delAlumnoUseCase: DelAlumnoUseCase = DelAlumnoUseCase()
    val obtenerAlumnosUseCase: ObtenerAlumnosUseCase = ObtenerAlumnosUseCase()
}