package com.boredpeople.api_cofilovers.models.dto;

public record RecompensaResponse(

        Long recompensaId,
        Long cafeteriaId,
        String cafeteriaNombre,
        String nombre,
        String descripcion,
        Integer costoPuntos,
        Integer puntosDisponibles,
        Integer sellosActuales,
        Integer sellosMeta,
        Boolean disponibleParaCanje,
        String motivo
) {
}
