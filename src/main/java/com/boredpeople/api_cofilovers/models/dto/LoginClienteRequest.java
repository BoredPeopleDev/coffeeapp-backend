package com.boredpeople.api_cofilovers.models.dto;

import lombok.Data;


public record LoginClienteRequest(String correo,
                                  String password) {

}
