package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.*;
import java.util.UUID;

public record ValidarTicketRequest(
    @NotNull(message = "El código QR es obligatorio") UUID codigoQr,
    @NotBlank(message = "El número de ticket es obligatorio") @Size(max = 100) String numeroTicket
) {}
