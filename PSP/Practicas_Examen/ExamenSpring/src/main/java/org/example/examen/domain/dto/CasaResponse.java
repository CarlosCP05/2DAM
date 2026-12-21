package org.example.examen.domain.dto;

import org.example.examen.domain.modelo.Direccion;

public record CasaResponse(
        Long id,
        String nombre,
        String descripcion,
        Long usuarioId,
        String usuario,
        Direccion direccion
) {
}
