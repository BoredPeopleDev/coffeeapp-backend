package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "usr_id")
    @ToString.Include
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usr_rol_id", nullable = false)
    private Rol rol;

    @Column(name = "usr_identificador", nullable = false)
    private String identificador;

    @Column(name = "usr_nombre")
    private String nombre;

    @Column(name = "usr_password_hash", nullable = false)
    private String passwordHash;

    @Builder.Default
    @Column(name = "usr_activo", nullable = false)
    @ToString.Include
    private String activo = "T";

    @Column(name = "usr_eliminado_en")
    private LocalDateTime eliminadoEn;
}