package org.example.examen.ui.dto;

import org.example.examen.domain.modelo.Direccion;

public record CasaPostDTO(
        String nombre,
        String descripcion,
        Long usuarioId,
        String usuario,
        Direccion direccion
) {}
