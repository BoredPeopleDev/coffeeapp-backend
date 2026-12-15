package com.boredpeople.api_cofilovers.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "clientes", schema = "public")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
public class Clientes {

    @Id
    @GeneratedValue
    @Column(
            name = "cli_id",
            updatable = false,
            nullable = false
    )
    @ToString.Include
    private UUID cliId;

    @Column(
            name = "cli_nombre",
            nullable = false,
            length = 255
    )
    private String cliNombre;

    @Column(
            name = "cli_correo",
            nullable = false,
            unique = true,
            length = 255
    )
    private String cliCorreo;

    @Column(
            name = "cli_codigo_qr",
            nullable = false,
            unique = true
    )
    private UUID cliCodigoQr;

    @Setter(AccessLevel.NONE)
    @Column(
            name = "cli_puntos_acumulados",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private Integer cliPuntosAcumulados;

    @Column(
            name = "cli_creado_en",
            nullable = false,
            updatable = false
    )
    private OffsetDateTime cliCreadoEn;

    @Column(name = "cli_actualizado_en")
    private OffsetDateTime cliActualizadoEn;

    @Column(name = "cli_eliminado_en")
    private OffsetDateTime cliEliminadoEn;

    @Column(name = "cli_activo", length = 255)
    @ToString.Include
    private String cliActivo;

    @Column(name = "cli_password_hash", length = 255)
    private String cliPasswordHash;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cli_usr_id", unique = true)
    private Usuario usuario;

    @PrePersist
    public void prePersist() {

        if (this.cliCreadoEn == null) {
            this.cliCreadoEn = OffsetDateTime.now();
        }

        if (this.cliActivo == null) {
            this.cliActivo = "T";
        }

        if (this.cliCodigoQr == null) {
            this.cliCodigoQr = UUID.randomUUID();
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.cliActualizadoEn = OffsetDateTime.now();
    }
}