package com.boredpeople.api_cofilovers.models.dto;

import java.math.BigDecimal;

public record ProductoMenuResponse(
        Long productoId,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer puntosOtorgados

) {
}