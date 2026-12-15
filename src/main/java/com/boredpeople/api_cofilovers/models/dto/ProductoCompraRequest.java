package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductoCompraRequest(

        @NotNull(message = "El producto es obligatorio")
        @Positive(message = "El producto debe ser válido")
        @Max(
                value = 999999999999999999L,
                message = "El identificador del producto es inválido"
        )
        Long productoId,

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad mínima es 1")
        @Max(value = 100, message = "La cantidad máxima es 100")
        Integer cantidad

) {
}