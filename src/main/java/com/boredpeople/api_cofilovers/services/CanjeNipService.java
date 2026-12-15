package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.models.dto.*;
import com.boredpeople.api_cofilovers.repositories.CanjeNipRepository;
import com.boredpeople.api_cofilovers.exceptions.DatabaseExceptionTranslator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import org.springframework.dao.DataAccessException;
import java.util.*;
@Service
@RequiredArgsConstructor
public class CanjeNipService {
    private final CanjeNipRepository repository;
    @Transactional
    public List<RecompensaEmpleadoResponse> recompensas(UUID usuario, Long turno, UUID qr) {
        try { return repository.recompensas(usuario,turno,qr); }
        catch(DataAccessException e) { throw DatabaseExceptionTranslator.traducirCanjeOperativo(e); }
    }
    @Transactional(propagation=Propagation.REQUIRES_NEW)
    public CanjeNipResponse confirmar(UUID usuario, Long turno, ConfirmarCanjeNipRequest request) {
        try { return repository.confirmar(usuario,turno,request); }
        catch(DataAccessException e) { throw DatabaseExceptionTranslator.traducirCanjeOperativo(e); }
    }
}
