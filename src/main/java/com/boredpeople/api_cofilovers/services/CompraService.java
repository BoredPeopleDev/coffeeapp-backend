package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.DatabaseExceptionTranslator;
import com.boredpeople.api_cofilovers.models.dto.*;
import com.boredpeople.api_cofilovers.repositories.ComprasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompraService {
    private final ComprasRepository comprasRepository;

    @Transactional
    public RegistrarCompraResponse registrarCompra(UUID usuarioId, Long turnoId, RegistrarCompraRequest request) {
        try {
            return comprasRepository.registrarCompra(usuarioId, request.codigoQr(), request.numeroOrden().trim(), turnoId);
        } catch (DataAccessException ex) {
            throw DatabaseExceptionTranslator.traducirCompra(ex);
        }
    }

    @Transactional
    public IdentificarClienteResponse identificarCliente(UUID usuarioId, Long turnoId, IdentificarClienteRequest request) {
        try {
            return comprasRepository.identificarCliente(usuarioId, request.codigoQr(), turnoId);
        } catch (DataAccessException ex) {
            throw DatabaseExceptionTranslator.traducirCompra(ex);
        }
    }

    @Transactional
    public ValidarTicketResponse validarTicket(UUID usuarioId, Long turnoId, ValidarTicketRequest request) {
        try {
            return comprasRepository.validarTicket(usuarioId, request.codigoQr(), request.numeroTicket().trim(), turnoId);
        } catch (DataAccessException ex) {
            throw DatabaseExceptionTranslator.traducirCompra(ex);
        }
    }
}
