package com.boredpeople.api_cofilovers.models.dto;

import java.math.BigDecimal;
public record ProductoTicketResponse(
    Long productoId, String nombre, Integer cantidad, BigDecimal precioUnitario, Integer puntosUnitarios, BigDecimal subtotal, Long puntos
) {}
