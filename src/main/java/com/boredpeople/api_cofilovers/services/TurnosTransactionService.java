package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.config.JwtProperties;
import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoRequest;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoResponse;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoResultado;
import com.boredpeople.api_cofilovers.repositories.TurnosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TurnosTransactionService {

    private final TurnosRepository turnosRepository;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public ResultadoApertura abrirTurno(UUID usuarioGerenteId, AbrirTurnoRequest request) {

        AbrirTurnoResultado resultado = turnosRepository.abrirTurno(usuarioGerenteId, request.empleadoId(), request.sucursalId(), request.nip());

        // Retornar sin lanzar una excepción permite
        // conservar los intentos fallidos del NIP.
        if (!Boolean.TRUE.equals(resultado.exito())) {

            return new ResultadoApertura(resultado, null);
        }

        String identificador = turnosRepository.obtenerIdentificadorEmpleado(resultado.usuarioEmpleadoId()).orElseThrow(() -> new BusinessException(HttpStatus.INTERNAL_SERVER_ERROR, "EMPLOYEE_IDENTIFIER_NOT_FOUND", "No fue posible recuperar el identificador del empleado"));

        String accessToken = jwtService.generateOperationalAccessToken(resultado.usuarioEmpleadoId(), resultado.turnoId(), resultado.sucursalId());

        AbrirTurnoResponse response = new AbrirTurnoResponse(

                resultado.usuarioEmpleadoId(), resultado.mensaje(), resultado.nombreEmpleado(), identificador, "EMPLEADO", accessToken, "Bearer", jwtProperties.expiration(),

                resultado.turnoId(), resultado.empleadoId(), resultado.sucursalId(), resultado.gerenteId(), resultado.fechaInicio(), "OPERATIVA");

        return new ResultadoApertura(resultado, response);
    }

    public record ResultadoApertura(AbrirTurnoResultado resultado, AbrirTurnoResponse response) {

        @Override
        public String toString() {
            return "ResultadoApertura[response=REDACTED]";
        }
    }
}