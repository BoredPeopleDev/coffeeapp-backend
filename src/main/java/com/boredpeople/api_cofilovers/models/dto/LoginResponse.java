package com.boredpeople.api_cofilovers.models.dto;

import java.util.UUID;


public record LoginResponse(UUID id,
                            String mensaje,
                            String nombre,
                            String correo) {

}