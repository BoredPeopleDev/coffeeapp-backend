package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;
import java.time.OffsetDateTime;
public record RecompensaEmpleadoResponse(UUID clienteId, Long tarjetaId, Long recompensaId, Long productoId, String nombre, Integer costoPuntos, Integer puntosDisponibles, Integer sellosActuales, Integer sellosMeta, Boolean disponibleParaCanje, String motivo) {}
