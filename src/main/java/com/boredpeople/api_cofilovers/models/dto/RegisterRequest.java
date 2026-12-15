package com.boredpeople.api_cofilovers.models.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


public record RegisterRequest(@NotBlank(message = "El nombre es obligatorio")
                              @Size(
                                      min = 2,
                                      max = 255,
                                      message = "El nombre debe contener entre 2 y 255 caracteres"
                              )
                              String nombre,

                              @NotBlank(message = "El correo es obligatorio")
                              @Email(message = "El correo electrónico no es válido")
                              @Size(
                                      max = 255,
                                      message = "El correo excede la longitud permitida"
                              )
                              String correo,

                              @NotBlank(message = "La contraseña es obligatoria")
                              @Size(
                                      min = 8,
                                      max = 72,
                                      message = "La contraseña debe contener entre 8 y 72 caracteres"
                              )
                              String password
) {

}
