package com.boredpeople.api_cofilovers.models.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record RegistrarCompraResponse(

        Long compraId,
        UUID clienteId,
        Long sucursalId,
        String numeroOrden,
        BigDecimal totalCompra,
        Integer puntosOtorgados,
        Integer puntosAcumulados,
        Boolean selloOtorgado,
        Integer sellosActuales,
        Integer sellosMeta,
        Boolean tarjetaCompletada,
        String motivoSello

) {
}