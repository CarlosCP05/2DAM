package com.example.Examenes.RecyclerView.data

import com.example.Examenes.RecyclerView.domain.model.Alumno

object Alumnos {
    private val alumnos = mutableListOf(
        Alumno("Lucía","Álvarez García", "1ºDAM", 18, "lucia.alvarez@iesquevedo.es"),
        Alumno("Marcos","Castillo Ruiz", "2ºASIR", 19, "marcos.castillo@iesquevedo.es"),
        Alumno("Sofía","Pérez Martin", "1ºSMR", 17, "sofia.perez@iesquevedo.es"),
        Alumno("Pepe","Roni", "2ºDAM", 21, "pepe.roni@iesquevedo.es"),
        Alumno("Juanjo","Lopez Moreno", "1ºDAM", 19, "juanjo.lopez@iesquevedo.es"),
    )

    fun dameLista() = alumnos.toList()
    fun del(a: Alumno) = alumnos.remove(a)
}