package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "gerentes")
@Data
public class Gerente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ger_id")
    private Long id;

    @Column(name = "ger_caf_id", nullable = false)
    private Long cafeteriaId;

    @Column(name = "ger_nombre", nullable = false)
    private String nombre;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ger_usr_id", unique = true)
    private Usuario usuario;
}
