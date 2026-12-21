package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoRequest;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoResponse;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoResultado;
import com.boredpeople.api_cofilovers.models.dto.CerrarTurnoResponse;
import com.boredpeople.api_cofilovers.models.dto.EmpleadoSucursalResponse;
import com.boredpeople.api_cofilovers.models.dto.SucursalGerenteResponse;
import com.boredpeople.api_cofilovers.repositories.TurnosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.boredpeople.api_cofilovers.models.dto.TurnoActivoResponse;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoSupervisorRequest;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoSupervisorResponse;
import com.boredpeople.api_cofilovers.models.dto.AbrirTurnoSupervisorResultado;
import com.boredpeople.api_cofilovers.models.dto.CerrarTurnoNipResultado;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TurnosServices {

    private final TurnosRepository turnosRepository;

    private final TurnosTransactionService turnosTransactionService;

    // =====================================================
    // 1. Abrir turno
    // =====================================================

    public AbrirTurnoResponse abrirTurno(UUID usuarioGerenteId, AbrirTurnoRequest request) {

        var apertura = turnosTransactionService.abrirTurno(usuarioGerenteId, request);

        AbrirTurnoResultado resultado = apertura.resultado();

        if (!Boolean.TRUE.equals(resultado.exito())) {

            HttpStatus status = switch (resultado.codigo()) {

                case "INVALID_PARAMETERS" -> HttpStatus.BAD_REQUEST;

                case "MANAGER_ACCESS_DENIED", "BRANCH_ACCESS_DENIED", "INVALID_PIN" -> HttpStatus.FORBIDDEN;

                case "EMPLOYEE_NOT_AVAILABLE" -> HttpStatus.NOT_FOUND;

                case "PIN_NOT_CONFIGURED", "ACTIVE_SHIFT_EXISTS" -> HttpStatus.CONFLICT;

                case "PIN_BLOCKED" -> HttpStatus.TOO_MANY_REQUESTS;

                default -> HttpStatus.INTERNAL_SERVER_ERROR;
            };

            throw new BusinessException(status, resultado.codigo(), resultado.mensaje());
        }

        return apertura.response();
    }

    // =====================================================
    // 2. Cerrar turno
    // =====================================================

    public CerrarTurnoResponse cerrarTurno(UUID usuarioId, Long turnoId) {

        CerrarTurnoResponse resultado = turnosRepository.cerrarTurno(usuarioId, turnoId);

        if (!Boolean.TRUE.equals(resultado.exito())) {

            HttpStatus status = switch (resultado.codigo()) {

                case "INVALID_PARAMETERS" -> HttpStatus.BAD_REQUEST;

                case "SHIFT_ACCESS_DENIED", "PIN_REQUIRED" -> HttpStatus.FORBIDDEN;

                case "SHIFT_NOT_FOUND" -> HttpStatus.NOT_FOUND;

                case "SHIFT_ALREADY_CLOSED" -> HttpStatus.CONFLICT;

                default -> HttpStatus.INTERNAL_SERVER_ERROR;
            };

            throw new BusinessException(status, resultado.codigo(), resultado.mensaje());
        }

        return resultado;
    }

    // =====================================================
    // 3. Obtener empleados de una sucursal
    // =====================================================

    public List<EmpleadoSucursalResponse> obtenerEmpleadosPorSucursal(UUID usuarioGerenteId, Long sucursalId) {

        if (sucursalId == null || sucursalId <= 0) {

            throw new BusinessException(HttpStatus.BAD_REQUEST, "INVALID_BRANCH_ID", "El identificador de la sucursal no es válido");
        }

        return turnosRepository.obtenerEmpleadosPorSucursal(usuarioGerenteId, sucursalId);
    }

    // =====================================================
    // 4. Obtener sucursales del gerente
    // =====================================================

    public List<SucursalGerenteResponse> obtenerSucursalesGerente(UUID usuarioGerenteId) {

        return turnosRepository.obtenerSucursalesGerente(usuarioGerenteId);
    }

    // =====================================================
    // 6. Obtener turnos activos del gerente
    // =====================================================

    public List<TurnoActivoResponse> obtenerTurnosActivosGerente(UUID usuarioGerenteId) {

        return turnosRepository.obtenerTurnosActivosGerente(usuarioGerenteId);
    }

    // =====================================================
    // 7. Obtener turno actual del empleado
    // =====================================================

    public TurnoActivoResponse obtenerTurnoActualEmpleado(UUID usuarioEmpleadoId, Long turnoId, Long sucursalId) {

        return turnosRepository.obtenerTurnoActualEmpleado(usuarioEmpleadoId, turnoId, sucursalId).orElseThrow(() -> new BusinessException(HttpStatus.FORBIDDEN, "INVALID_OPERATIONAL_SHIFT", "El turno operativo no es valido o ya fue finalizado"));
    }

    // =====================================================
    // Obtener empleados de la sucursal del supervisor
    // =====================================================

    public List<EmpleadoSucursalResponse> obtenerEmpleadosSupervisor(UUID usuarioSupervisorId) {

        List<EmpleadoSucursalResponse> empleados = turnosRepository.obtenerEmpleadosSupervisor(usuarioSupervisorId);

        if (empleados.isEmpty()) {

            throw new BusinessException(HttpStatus.FORBIDDEN, "SUPERVISOR_ACCESS_DENIED", "El supervisor no tiene una sucursal disponible.");
        }

        return empleados.stream().filter(empleado -> empleado.empleadoId() != null).toList();
    }

    // =====================================================
// Abrir turno desde el supervisor
// =====================================================

    public AbrirTurnoSupervisorResponse abrirTurnoSupervisor(UUID usuarioSupervisorId, AbrirTurnoSupervisorRequest request) {

        var apertura = turnosTransactionService.abrirTurnoSupervisor(usuarioSupervisorId, request);

        AbrirTurnoSupervisorResultado resultado = apertura.resultado();

        if (!Boolean.TRUE.equals(resultado.exito())) {

            HttpStatus status = switch (resultado.codigo()) {

                case "INVALID_PARAMETERS" -> HttpStatus.BAD_REQUEST;

                case "SUPERVISOR_ACCESS_DENIED", "INVALID_PIN" -> HttpStatus.FORBIDDEN;

                case "EMPLOYEE_NOT_AVAILABLE" -> HttpStatus.NOT_FOUND;

                case "PIN_NOT_CONFIGURED", "ACTIVE_SHIFT_EXISTS" -> HttpStatus.CONFLICT;

                case "PIN_BLOCKED" -> HttpStatus.TOO_MANY_REQUESTS;

                default -> HttpStatus.INTERNAL_SERVER_ERROR;
            };

            throw new BusinessException(status, resultado.codigo(), resultado.mensaje());
        }

        return apertura.response();
    }

    // =====================================================
// Cerrar turno mediante NIP
// =====================================================

    public CerrarTurnoNipResultado cerrarTurnoNip(UUID usuarioEmpleadoId, Long turnoId, Long sucursalId, String nip) {

        CerrarTurnoNipResultado resultado = turnosTransactionService.cerrarTurnoNip(usuarioEmpleadoId, turnoId, sucursalId, nip);

        if (!Boolean.TRUE.equals(resultado.exito())) {

            HttpStatus status = switch (resultado.codigo()) {

                case "INVALID_PARAMETERS" -> HttpStatus.BAD_REQUEST;

                case "SHIFT_ACCESS_DENIED", "INVALID_PIN" -> HttpStatus.FORBIDDEN;

                case "SHIFT_NOT_FOUND" -> HttpStatus.NOT_FOUND;

                case "SHIFT_ALREADY_CLOSED", "PIN_NOT_REQUIRED", "PIN_NOT_CONFIGURED" -> HttpStatus.CONFLICT;

                case "PIN_BLOCKED" -> HttpStatus.TOO_MANY_REQUESTS;

                default -> HttpStatus.INTERNAL_SERVER_ERROR;
            };

            throw new BusinessException(status, resultado.codigo(), resultado.mensaje());
        }

        return resultado;
    }
}