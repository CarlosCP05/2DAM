package org.practica.pruebasspring2fa.data.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "password")
    private String password;

    
    private String email;
    private String rol;
    private String codigoActivacion;
    private Boolean activado;
    private Boolean twoFactorEnable;
    private String twoFactorSecre;
}
