package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.OffsetDateTime;

@Entity
@Table(name = "supervisores")
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
public class Supervisor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sup_id")
    @ToString.Include
    private Long id;

    @Column(name = "sup_caf_id", nullable = false)
    private Long cafeteriaId;

    @Column(name = "sup_suc_id", nullable = false)
    private Long sucursalId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sup_usr_id", nullable = false, unique = true)
    private Usuario usuario;

    @Column(name = "sup_creado_en", nullable = false)
    private OffsetDateTime creadoEn;

    @Column(name = "sup_actualizado_en")
    private OffsetDateTime actualizadoEn;

    @Column(name = "sup_eliminado_en")
    private OffsetDateTime eliminadoEn;
}