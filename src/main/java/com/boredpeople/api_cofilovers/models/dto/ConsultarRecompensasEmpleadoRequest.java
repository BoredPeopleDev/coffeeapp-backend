package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;
import jakarta.validation.constraints.NotNull;
public record ConsultarRecompensasEmpleadoRequest(@NotNull UUID codigoQr) {}
