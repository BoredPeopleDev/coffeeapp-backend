package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;

public record LealtadClientInfoResponse(UUID clienteId,
                                        UUID codigoQr,
                                        Integer sellosActuales,
                                        Integer sellosMeta,
                                        Integer puntosAcumulados) {

}
