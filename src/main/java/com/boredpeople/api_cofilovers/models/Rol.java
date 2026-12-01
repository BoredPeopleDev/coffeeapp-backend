package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "roles")
@Data
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rol_id")
    private Long id;

    @Column(name = "rol_nombre", nullable = false, unique = true)
    private String nombre;

    @Column(name = "rol_activo", nullable = false)
    private String activo = "T";
}