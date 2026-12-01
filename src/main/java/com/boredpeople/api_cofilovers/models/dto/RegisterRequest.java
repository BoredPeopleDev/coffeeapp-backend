package com.boredpeople.api_cofilovers.models.dto;

import lombok.Data;


public record RegisterRequest(String nombre,
                              String correo,
                              String password) {

}
