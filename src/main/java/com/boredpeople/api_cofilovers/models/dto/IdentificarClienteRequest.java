package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.*;
import java.util.UUID;

public record IdentificarClienteRequest(
    @NotNull(message = "El código QR es obligatorio") UUID codigoQr
) {}
