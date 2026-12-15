package com.boredpeople.api_cofilovers.models.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
        @NotBlank(message = "El identificador es obligatorio")
        @Size(max = 255, message = "El identificador excede la longitud permitida")
        String correo,
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(max = 72, message = "La contraseña excede la longitud permitida")
        String password
) {

}
