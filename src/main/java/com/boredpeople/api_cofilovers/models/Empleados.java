package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "empleados")
@Data
public class Empleados {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private Long id;

    @Column(name = "emp_caf_id", nullable = false)
    private Long cafeteriaId;

    @Column(name = "emp_nombre", nullable = false)
    private String nombre;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_usr_id", unique = true)
    private Usuario usuario;
}
