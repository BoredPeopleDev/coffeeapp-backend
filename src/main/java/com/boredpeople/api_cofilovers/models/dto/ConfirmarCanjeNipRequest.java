package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;
import jakarta.validation.constraints.*;
public record ConfirmarCanjeNipRequest(@NotNull UUID codigoQr, @NotNull @Positive Long tarjetaId, @NotNull @Positive Long recompensaId, @NotNull @Pattern(regexp="[0-9]{4}") String nip) {
    @Override public String toString() { return "ConfirmarCanjeNipRequest[nip=REDACTED]"; }
}
