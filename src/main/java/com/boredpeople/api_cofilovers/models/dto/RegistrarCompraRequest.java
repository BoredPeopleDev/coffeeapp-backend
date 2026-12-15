package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.*;

import java.util.UUID;

public record RegistrarCompraRequest(@NotNull(message = "El código QR es obligatorio") UUID codigoQr,
                                     @NotBlank(message = "El número de orden es obligatorio") @Size(max = 100) String numeroOrden) {
}
