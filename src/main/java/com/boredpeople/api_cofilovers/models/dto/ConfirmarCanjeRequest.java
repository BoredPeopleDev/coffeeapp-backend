package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ConfirmarCanjeRequest(

        @NotBlank
        @Pattern(
                regexp = "^[A-Za-z0-9_-]{43}$",
                message = "El formato del código QR no es válido"
        )
        String codigoQr

) {

    @Override
    public String toString() {

        return "ConfirmarCanjeRequest[codigoQr=REDACTED]";
    }
}