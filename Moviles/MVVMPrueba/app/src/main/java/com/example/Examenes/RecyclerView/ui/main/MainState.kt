package com.example.Examenes.RecyclerView.ui.main

import com.example.Examenes.RecyclerView.domain.model.Alumno

data class MainState(
    val alumnos: List<Alumno>,
    val error: String? = null
)