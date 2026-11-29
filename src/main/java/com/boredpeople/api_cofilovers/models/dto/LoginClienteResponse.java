package com.boredpeople.api_cofilovers.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;


public record LoginClienteResponse(UUID id,
                                   String mensaje,
                                   String nombre,
                                   String correo) {

}