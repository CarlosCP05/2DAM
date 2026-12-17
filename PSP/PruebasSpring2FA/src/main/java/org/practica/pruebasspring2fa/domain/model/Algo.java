package org.practica.pruebasspring2fa.domain.model;

public record Algo (
    int id,
    int userId,
    String nombre,
    String descripcion
)
{}
