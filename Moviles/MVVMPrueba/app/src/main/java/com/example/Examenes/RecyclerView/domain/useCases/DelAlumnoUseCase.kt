package com.example.Examenes.RecyclerView.domain.useCases

import com.example.Examenes.RecyclerView.data.Alumnos
import com.example.Examenes.RecyclerView.domain.model.Alumno

class DelAlumnoUseCase {
    fun delAlumno(a: Alumno) = Alumnos.del(a)
}