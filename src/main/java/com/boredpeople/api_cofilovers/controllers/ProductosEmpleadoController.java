package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.ProductoMenuResponse;
import com.boredpeople.api_cofilovers.services.ProductosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/empleados/productos")
@RequiredArgsConstructor
public class ProductosEmpleadoController {

    private final ProductosService productosService;

    // =================================================
    // CONSULTAR CATALOGO DE PRODUCTOS
    // =================================================

    @GetMapping
    public ResponseEntity<List<ProductoMenuResponse>> obtenerProductosEmpleado(

            @AuthenticationPrincipal Jwt jwt

    ) {

        UUID usuarioEmpleadoId = obtenerUsuarioId(jwt);

        Long turnoId = obtenerTurnoId(jwt);

        Long sucursalId = obtenerSucursalId(jwt);

        List<ProductoMenuResponse> productos = productosService.obtenerProductosEmpleado(usuarioEmpleadoId, turnoId, sucursalId);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(productos);
    }


    // =================================================
    // VALIDAR IDENTIDAD DEL USUARIO
    // =================================================

    private UUID obtenerUsuarioId(Jwt jwt) {

        try {

            if (jwt == null || jwt.getSubject() == null) {

                throw new IllegalArgumentException("Identidad no disponible");
            }

            return UUID.fromString(jwt.getSubject());

        } catch (IllegalArgumentException ex) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_TOKEN_SUBJECT", "La identidad del usuario no es valida");
        }
    }


    // =================================================
    // VALIDAR SESION OPERATIVA Y TURNO
    // =================================================

    private Long obtenerTurnoId(Jwt jwt) {

        if (!"OPERATIVA".equals(jwt.getClaimAsString("tipoSesion"))) {

            throw new BusinessException(HttpStatus.FORBIDDEN, "OPERATIONAL_SESSION_REQUIRED", "Se requiere una sesion operativa");
        }

        Object claim = jwt.getClaims().get("turnoId");

        if (!(claim instanceof Number numero) || numero.longValue() <= 0) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_SHIFT_TOKEN", "El token no contiene un turno valido");
        }

        return numero.longValue();
    }


    // =================================================
    // VALIDAR SUCURSAL OPERATIVA
    // =================================================

    private Long obtenerSucursalId(Jwt jwt) {

        Object claim = jwt.getClaims().get("sucursalId");

        if (!(claim instanceof Number numero) || numero.longValue() <= 0) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_SHIFT_TOKEN", "El token no contiene una sucursal valida");
        }

        return numero.longValue();
    }
}