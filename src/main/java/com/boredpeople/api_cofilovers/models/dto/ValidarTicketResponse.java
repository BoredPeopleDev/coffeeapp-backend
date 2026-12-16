package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;
import java.util.List;
import java.math.BigDecimal;
public record ValidarTicketResponse(
    Long ticketId, String numeroTicket, UUID clienteId, Long sucursalId, List<ProductoTicketResponse> productos, Long cantidadProductos, BigDecimal totalCompra, Integer puntosOtorgados
) {}
