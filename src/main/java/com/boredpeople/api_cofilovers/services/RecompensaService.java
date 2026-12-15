package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.DatabaseExceptionTranslator;
import com.boredpeople.api_cofilovers.models.dto.RecompensaResponse;
import com.boredpeople.api_cofilovers.repositories.RecompensasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RecompensaService {

    private final RecompensasRepository recompensasRepository;

    @Transactional(readOnly = true)
    public List<RecompensaResponse> obtenerRecompensas(UUID usuarioId) {

        try {

            return recompensasRepository.obtenerRecompensas(usuarioId);

        } catch (DataAccessException ex) {

            throw DatabaseExceptionTranslator.traducirCanje(ex);
        }
    }
}