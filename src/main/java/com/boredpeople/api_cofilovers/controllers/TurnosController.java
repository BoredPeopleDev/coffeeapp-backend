package com.boredpeople.api_cofilovers.controllers;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoRequest;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoResponse;
import com.boredpeople.api_cofilovers.models.dto.CerrarTurnoResponse;
import com.boredpeople.api_cofilovers.models.dto.EmpleadoSucursalResponse;
import com.boredpeople.api_cofilovers.models.dto.SucursalGerenteResponse;
import com.boredpeople.api_cofilovers.services.TurnosServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import com.boredpeople.api_cofilovers.models.dto.TurnoActivoResponse;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoSupervisorRequest;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoSupervisorResponse;
import com.boredpeople.api_cofilovers.models.dto.CerrarTurnoNipRequest;
import com.boredpeople.api_cofilovers.models.dto.CerrarTurnoNipResultado;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class TurnosController {

    private final TurnosServices turnosService;
    // =====================================================
    // Obtener sucursal de la sesión operativa
    // =====================================================

    private Long obtenerSucursalId(Jwt jwt) {

        Object sucursalIdClaim = jwt.getClaims().get("sucursalId");

        if (!(sucursalIdClaim instanceof Number numero) || numero.longValue() <= 0) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_SHIFT_TOKEN", "El token no contiene una sucursal valida");
        }

        return numero.longValue();
    }

    // =====================================================
    // 1. Obtener empleados por sucursal
    // =====================================================

    @GetMapping("/gerentes/sucursales/{sucursalId}/empleados")
    public ResponseEntity<List<EmpleadoSucursalResponse>> obtenerEmpleadosPorSucursal(@AuthenticationPrincipal Jwt jwt, @PathVariable("sucursalId") Long sucursalId) {

        UUID usuarioGerenteId = obtenerUsuarioId(jwt);

        return ResponseEntity.ok(turnosService.obtenerEmpleadosPorSucursal(usuarioGerenteId, sucursalId));
    }

    // =====================================================
    // 2. Abrir turno
    // =====================================================

    @PostMapping("/gerentes/turnos/abrir")
    public ResponseEntity<AbrirTurnoResponse> abrirTurno(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody AbrirTurnoRequest request) {

        UUID usuarioGerenteId = obtenerUsuarioId(jwt);

        AbrirTurnoResponse response = turnosService.abrirTurno(usuarioGerenteId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // =====================================================
    // 3. Cerrar turno desde el gerente
    // =====================================================

    @PostMapping("/gerentes/turnos/{turnoId}/cerrar")
    public ResponseEntity<CerrarTurnoResponse> cerrarTurnoGerente(@AuthenticationPrincipal Jwt jwt, @PathVariable("turnoId") Long turnoId) {

        UUID usuarioGerenteId = obtenerUsuarioId(jwt);

        return ResponseEntity.ok(turnosService.cerrarTurno(usuarioGerenteId, turnoId));
    }

    // =====================================================
    // 4. Cerrar turno desde el empleado
    // =====================================================

    @PostMapping("/empleados/turnos/cerrar")
    public ResponseEntity<CerrarTurnoResponse> cerrarTurnoEmpleado(@AuthenticationPrincipal Jwt jwt) {

        UUID usuarioEmpleadoId = obtenerUsuarioId(jwt);

        Long turnoId = obtenerTurnoId(jwt);

        return ResponseEntity.ok(turnosService.cerrarTurno(usuarioEmpleadoId, turnoId));
    }

    // =====================================================
    // 5. Obtener sucursales del gerente
    // =====================================================

    @GetMapping("/gerentes/sucursales")
    public ResponseEntity<List<SucursalGerenteResponse>> obtenerSucursalesGerente(@AuthenticationPrincipal Jwt jwt) {

        UUID usuarioGerenteId = obtenerUsuarioId(jwt);

        List<SucursalGerenteResponse> sucursales = turnosService.obtenerSucursalesGerente(usuarioGerenteId);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(sucursales);
    }

    // =====================================================
    // 6. Obtener UUID del usuario autenticado
    // =====================================================

    private UUID obtenerUsuarioId(Jwt jwt) {

        if (jwt == null || jwt.getSubject() == null) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_TOKEN_SUBJECT", "La sesión no es válida");
        }

        try {

            return UUID.fromString(jwt.getSubject());

        } catch (IllegalArgumentException exception) {

            throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_TOKEN_SUBJECT", "El identificador de la sesión no es válido");
        }
    }

    // =====================================================
    // 7. Obtener turno desde el JWT operativo
    // =====================================================

    private Long obtenerTurnoId(Jwt jwt) {

        if (!"OPERATIVA".equals(jwt.getClaimAsString("tipoSesion"))) {

            throw new BusinessException(HttpStatus.FORBIDDEN, "OPERATIONAL_SESSION_REQUIRED", "Se requiere una sesión operativa");
        }

        Object claim = jwt.getClaims().get("turnoId");

        if (claim instanceof Number numero) {

            long turnoId = numero.longValue();

            if (turnoId > 0) {
                return turnoId;
            }
        }

        throw new BusinessException(HttpStatus.UNAUTHORIZED, "INVALID_SHIFT_TOKEN", "La sesión no contiene un turno válido");
    }

    // =====================================================
    // Obtener turnos activos del gerente
    // =====================================================

    @GetMapping("/gerentes/turnos/activos")
    public ResponseEntity<List<TurnoActivoResponse>> obtenerTurnosActivosGerente(@AuthenticationPrincipal Jwt jwt) {

        UUID usuarioGerenteId = obtenerUsuarioId(jwt);

        List<TurnoActivoResponse> turnos = turnosService.obtenerTurnosActivosGerente(usuarioGerenteId);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(turnos);
    }

    // =====================================================
    // Obtener turno actual del empleado
    // =====================================================

    @GetMapping("/empleados/turnos/actual")
    public ResponseEntity<TurnoActivoResponse> obtenerTurnoActualEmpleado(@AuthenticationPrincipal Jwt jwt) {

        UUID usuarioEmpleadoId = obtenerUsuarioId(jwt);

        Long turnoId = obtenerTurnoId(jwt);

        Long sucursalId = obtenerSucursalId(jwt);

        TurnoActivoResponse turno = turnosService.obtenerTurnoActualEmpleado(usuarioEmpleadoId, turnoId, sucursalId);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(turno);
    }
    // =====================================================
    // Obtener empleados de la sucursal del supervisor
    // =====================================================

    @GetMapping("/supervisores/empleados")
    public ResponseEntity<List<EmpleadoSucursalResponse>> obtenerEmpleadosSupervisor(@AuthenticationPrincipal Jwt jwt) {

        UUID usuarioSupervisorId = obtenerUsuarioId(jwt);

        List<EmpleadoSucursalResponse> empleados = turnosService.obtenerEmpleadosSupervisor(usuarioSupervisorId);

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(empleados);
    }

    // =====================================================
// Abrir turno desde el supervisor
// =====================================================

    @PostMapping("/supervisores/turnos/abrir")
    public ResponseEntity<AbrirTurnoSupervisorResponse> abrirTurnoSupervisor(

            @AuthenticationPrincipal Jwt jwt, @Valid @RequestBody AbrirTurnoSupervisorRequest request) {

        UUID usuarioSupervisorId = obtenerUsuarioId(jwt);

        AbrirTurnoSupervisorResponse response = turnosService.abrirTurnoSupervisor(usuarioSupervisorId, request);

        return ResponseEntity.status(HttpStatus.CREATED).cacheControl(CacheControl.noStore()).body(response);
    }
    // =====================================================
// Cerrar turno de empleado mediante NIP
// =====================================================

    @PostMapping("/empleados/turnos/cerrar-nip")
    public ResponseEntity<CerrarTurnoNipResultado> cerrarTurnoEmpleadoNip(

            @AuthenticationPrincipal Jwt jwt, @Valid @RequestBody CerrarTurnoNipRequest request) {

        UUID usuarioEmpleadoId = obtenerUsuarioId(jwt);

        Long turnoId = obtenerTurnoId(jwt);

        Long sucursalId = obtenerSucursalId(jwt);

        CerrarTurnoNipResultado resultado = turnosService.cerrarTurnoNip(usuarioEmpleadoId, turnoId, sucursalId, request.nip());

        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(resultado);
    }
}