package com.example.examenevalcompose.data

import com.example.examenevalcompose.domain.model.Libro
import com.example.examenevalcompose.domain.model.Persona

object BibliotecaRepository {

    private val personas = mutableListOf(
        Persona(1, "Paco", mutableListOf(
                Libro(1, "Lo que el viento se llevo", "Don Pecas", "Comedia", false),
                Libro(2, "Lo que el viento no se pudo llevar", "Don Pecas", "Comedia", false),
                Libro(3, "Que sera", "Don Pecas", "Misterio", true),
                Libro(4, "Ni idea", "Don Pecas", "Misterio", true),
            )
        ),
        Persona(2, "Alfredo", mutableListOf(
            Libro(1, "Lo que las palabras no pueden decir", "Alfonso mi vecino", "Drama", true),
            Libro(2, "Que comeremos hoy", "Dolores de la Cabeza", "Terror", false),
            Libro(3, "Poesia en la lluvia", "Jesus", "Drama", true),
            Libro(4, "Cantos de dolor", "Roberto", "Drama", true),
            Libro(5, "Bomba en la playa", "Francisco", "Comedia", true),
        )
        ),
        Persona(3, "Mario", mutableListOf(
            Libro(1, "El quijote", "Miguel de Cervantes", "Aventura", false),
            Libro(2, "La divina comedia", "Dante", "Aventura", true),
            Libro(3, "El principito", "Se HA COLAO", "TERROR", true),
        )
        )
    )

    fun cargarPersonas(): List<Persona> {
        return personas.toList()
    }

    fun cargarLibros(idPersona: Int): MutableList<Libro> {
        return personas.find { it.id == idPersona }?.libros?.toMutableList()?: mutableListOf()
    }

    fun cambiarLeido(idPersona: Int, idLibro: Int) {
        personas.find { it.id == idPersona }?.let { persona ->
            persona.libros.find { it.id == idLibro }?.let { libro ->
                libro.leido = !libro.leido
            }
        }
    }

    fun aniadirLibro(idPersona: Int, libro: Libro) {
        personas.find { it.id == idPersona }?.libros?.add(libro)
    }

    fun borrarPersona(idPersona: Int): Boolean {
        val persona = personas.find { it.id == idPersona } ?: return false
        if (persona.libros.isNotEmpty()) return false
        return personas.remove(persona)
    }

    fun borrarLibro(idPersona: Int, idLibro: Int) {
        personas.find { it.id == idPersona }?.libros?.removeAll { it.id == idLibro }
    }
}