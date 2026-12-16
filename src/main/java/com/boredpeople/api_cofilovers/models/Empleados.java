package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "empleados")
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
public class Empleados {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    @ToString.Include
    private Long id;

    @Column(name = "emp_caf_id", nullable = false)
    private Long cafeteriaId;

    @Column(name = "emp_nombre", nullable = false)
    private String nombre;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_usr_id", unique = true)
    private Usuario usuario;
}
