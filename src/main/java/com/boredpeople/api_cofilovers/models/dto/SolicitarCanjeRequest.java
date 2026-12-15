package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SolicitarCanjeRequest(
        @NotNull
        @Positive
        Long recompensaId
) {
}
