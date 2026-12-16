package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.sql.Types;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CanjesRepository {

    private final JdbcClient jdbcClient;

    // ==========================================
    // SOLICITAR CANJE
    // ==========================================

    public SolicitarCanjeResponse solicitarCanje(UUID usuarioId, Long recompensaId, String token, byte[] tokenHash) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.solicitar_canje(
                    CAST(:usuarioId AS UUID),
                    CAST(:recompensaId AS BIGINT),
                    CAST(:tokenHash AS BYTEA)
                )
                """).param("usuarioId", usuarioId).param("recompensaId", recompensaId).param("tokenHash", tokenHash, Types.BINARY).query((rs, rowNum) -> new SolicitarCanjeResponse(rs.getLong("canjeId"), rs.getLong("recompensaId"), rs.getString("nombreRecompensa"), rs.getInt("costoPuntos"), rs.getInt("puntosDisponibles"), rs.getInt("puntosDespuesDelCanje"), rs.getString("estado"), rs.getObject("solicitadoEn", OffsetDateTime.class), rs.getObject("codigoExpiraEn", OffsetDateTime.class), token)).single();
    }

    // ==========================================
    // CONSULTAR CANJE PENDIENTE
    // ==========================================

    public Optional<CanjePendienteResponse> obtenerCanjePendiente(UUID usuarioId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_canje_pendiente(
                    CAST(:usuarioId AS UUID)
                )
                """).param("usuarioId", usuarioId).query((rs, rowNum) -> new CanjePendienteResponse(rs.getLong("canjeId"), rs.getLong("recompensaId"), rs.getLong("cafeteriaId"), rs.getString("cafeteriaNombre"), rs.getString("nombreRecompensa"), rs.getInt("costoPuntos"), rs.getInt("puntosDisponibles"), rs.getString("estado"), rs.getObject("solicitadoEn", OffsetDateTime.class), rs.getObject("codigoExpiraEn", OffsetDateTime.class), rs.getBoolean("codigoVigente"))).optional();
    }

    // ==========================================
    // CONSULTAR ESTADO INDIVIDUAL
    // ==========================================

    public CanjeEstadoResponse obtenerEstadoCanje(UUID usuarioId, Long canjeId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_estado_canje(
                    CAST(:usuarioId AS UUID),
                    CAST(:canjeId AS BIGINT)
                )
                """).param("usuarioId", usuarioId).param("canjeId", canjeId).query((rs, rowNum) -> new CanjeEstadoResponse(rs.getLong("canjeId"), rs.getLong("recompensaId"), rs.getString("nombreRecompensa"), rs.getInt("costoPuntos"), rs.getString("estado"), rs.getObject("solicitadoEn", OffsetDateTime.class), rs.getObject("confirmadoEn", OffsetDateTime.class), rs.getObject("canceladoEn", OffsetDateTime.class))).single();
    }

    // ==========================================
    // RENOVAR CODIGO
    // ==========================================

    public RenovarCodigoResponse renovarCodigo(UUID usuarioId, Long canjeId, String token, byte[] tokenHash) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.renovar_codigo_canje(
                    CAST(:usuarioId AS UUID),
                    CAST(:canjeId AS BIGINT),
                    CAST(:tokenHash AS BYTEA)
                )
                """).param("usuarioId", usuarioId).param("canjeId", canjeId).param("tokenHash", tokenHash, Types.BINARY).query((rs, rowNum) -> new RenovarCodigoResponse(rs.getLong("canjeId"), rs.getString("estado"), rs.getObject("codigoCreadoEn", OffsetDateTime.class), rs.getObject("codigoExpiraEn", OffsetDateTime.class), token)).single();
    }

    // ==========================================
    // CANCELAR CANJE
    // ==========================================

    public CancelarCanjeResponse cancelarCanje(UUID usuarioId, Long canjeId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.cancelar_canje(
                    CAST(:usuarioId AS UUID),
                    CAST(:canjeId AS BIGINT)
                )
                """).param("usuarioId", usuarioId).param("canjeId", canjeId).query((rs, rowNum) -> new CancelarCanjeResponse(rs.getLong("canjeId"), rs.getString("estado"), rs.getInt("puntosDisponibles"), rs.getObject("canceladoEn", OffsetDateTime.class))).single();
    }

    // ==========================================
    // CONFIRMAR CANJE
    // ==========================================

    public ConfirmarCanjeResponse confirmarCanje(UUID usuarioId, byte[] tokenHash, Long turnoId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.confirmar_canje(
                    CAST(:usuarioId AS UUID),
                    CAST(:tokenHash AS BYTEA),
                    CAST(:turnoId AS BIGINT)
                )
                """).param("usuarioId", usuarioId).param("tokenHash", tokenHash, Types.BINARY).param("turnoId", turnoId, Types.BIGINT).query((rs, rowNum) -> new ConfirmarCanjeResponse(rs.getLong("canjeId"), rs.getObject("clienteId", UUID.class), rs.getLong("recompensaId"), rs.getString("nombreRecompensa"), rs.getLong("sucursalId"), rs.getInt("puntosDescontados"), rs.getInt("puntosAcumulados"), rs.getInt("sellosActuales"), rs.getInt("sellosMeta"), rs.getString("estado"), rs.getObject("confirmadoEn", OffsetDateTime.class))).single();
    }
}
