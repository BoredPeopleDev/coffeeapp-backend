package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;
import java.time.OffsetDateTime;
public record CanjeNipResponse(Boolean exito, String codigo, String mensaje, Integer intentosRestantes, OffsetDateTime bloqueadoHasta, Long canjeId, UUID clienteId, Long recompensaId, String nombreRecompensa, Long sucursalId, Integer puntosDescontados, Integer puntosAcumulados, Integer sellosActuales, Integer sellosMeta, String estado, OffsetDateTime confirmadoEn) {}
