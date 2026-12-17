package org.practica.pruebasspring2fa.domain.model;

import lombok.With;

@With
public record User(
    Long id,
    String username,
    String password,
    String email,
    String name,
    String rol,
    String codigoActivacion,
    Boolean activado,
    Boolean twoFactorEnable,
    String twoFactorSecret
)
{
    public User(Long id, String username, String password, String email, String nombre, String rol, String codigoActivacion, Boolean twoFactorEnable) {
        this(id, username, password, email, nombre, rol, codigoActivacion, true, twoFactorEnable, "");
    }
}
