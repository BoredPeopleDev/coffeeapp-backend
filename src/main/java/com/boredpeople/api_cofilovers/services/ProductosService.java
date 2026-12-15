package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.DatabaseExceptionTranslator;
import com.boredpeople.api_cofilovers.models.dto.ProductoMenuResponse;
import com.boredpeople.api_cofilovers.repositories.ProductosRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductosService {

    private final ProductosRepository productosRepository;

    // =================================================
    // CONSULTAR CATALOGO DE PRODUCTOS DEL EMPLEADO
    // =================================================

    @Transactional(readOnly = true)
    public List<ProductoMenuResponse> obtenerProductosEmpleado(

            UUID usuarioEmpleadoId,
            Long turnoId,
            Long sucursalId

    ) {

        try {

            return productosRepository.obtenerProductosEmpleado(
                    usuarioEmpleadoId,
                    turnoId,
                    sucursalId);

        } catch (DataAccessException exception) {

            throw DatabaseExceptionTranslator.traducirCatalogo(
                    exception);
        }
    }
}