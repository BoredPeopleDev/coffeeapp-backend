
package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.DatabaseExceptionTranslator;
import com.boredpeople.api_cofilovers.models.dto.*;
import com.boredpeople.api_cofilovers.repositories.CanjesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CanjeService {

    private final CanjesRepository canjesRepository;
    private final CanjeTokenService canjeTokenService;

    // ==========================================
    // SOLICITAR CANJE
    // ==========================================

    @Transactional
    public SolicitarCanjeResponse solicitarCanje(
            UUID usuarioId, SolicitarCanjeRequest request) {

        String token = canjeTokenService.generarToken();

        byte[] tokenHash = canjeTokenService.calcularHash(token);

        try {

            return canjesRepository.solicitarCanje(
                    usuarioId, request.recompensaId(), token, tokenHash);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }

    // ==========================================
    // CONSULTAR CANJE PENDIENTE
    // ==========================================

    @Transactional(readOnly = true)
    public Optional<CanjePendienteResponse> obtenerCanjePendiente(
            UUID usuarioId) {

        try {

            return canjesRepository.obtenerCanjePendiente(usuarioId);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }

    // ==========================================
    // CONSULTAR ESTADO
    // ==========================================

    @Transactional(readOnly = true)
    public CanjeEstadoResponse obtenerEstadoCanje(
            UUID usuarioId, Long canjeId) {

        try {

            return canjesRepository.obtenerEstadoCanje(
                    usuarioId, canjeId);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }

    // ==========================================
    // RENOVAR CODIGO
    // ==========================================

    @Transactional
    public RenovarCodigoResponse renovarCodigo(
            UUID usuarioId, Long canjeId) {

        String token = canjeTokenService.generarToken();

        byte[] tokenHash = canjeTokenService.calcularHash(token);

        try {

            return canjesRepository.renovarCodigo(
                    usuarioId, canjeId, token, tokenHash);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }

    // ==========================================
    // CANCELAR CANJE
    // ==========================================

    @Transactional
    public CancelarCanjeResponse cancelarCanje(
            UUID usuarioId, Long canjeId) {

        try {

            return canjesRepository.cancelarCanje(
                    usuarioId, canjeId);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }

    // ==========================================
    // CONFIRMAR CANJE
    // ==========================================

    @Transactional
    public ConfirmarCanjeResponse confirmarCanje(
            UUID usuarioId,
            Long turnoId,
            ConfirmarCanjeRequest request) {

        byte[] tokenHash = canjeTokenService.calcularHash(
                request.codigoQr());

        try {

            return canjesRepository.confirmarCanje(
                    usuarioId, tokenHash, turnoId);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }
}
