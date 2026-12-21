package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import com.boredpeople.api_cofilovers.models.dto.CerrarTurnoNipResultado;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class TurnosRepository {

    private final JdbcClient jdbcClient;

    // =====================================================
    // 1. Abrir turno de empleado
    // =====================================================

    public AbrirTurnoResultado abrirTurno(UUID usuarioId, Long empleadoId, Long sucursalId, String nip) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.abrir_turno_empleado(
                    CAST(:usuarioId AS UUID),
                    CAST(:empleadoId AS BIGINT),
                    CAST(:sucursalId AS BIGINT),
                    CAST(:nip AS VARCHAR)
                )
                """).param("usuarioId", usuarioId).param("empleadoId", empleadoId).param("sucursalId", sucursalId).param("nip", nip).query((rs, rowNum) -> new AbrirTurnoResultado(

                rs.getObject("exito", Boolean.class), rs.getString("codigo"), rs.getString("mensaje"),

                rs.getObject("turnoId", Long.class), rs.getObject("empleadoId", Long.class), rs.getObject("usuarioEmpleadoId", UUID.class),

                rs.getString("nombreEmpleado"), rs.getObject("sucursalId", Long.class), rs.getObject("gerenteId", Long.class),

                rs.getObject("fechaInicio", OffsetDateTime.class), rs.getObject("intentosRestantes", Integer.class), rs.getObject("bloqueadoHasta", OffsetDateTime.class)

        )).single();
    }

    // =====================================================
    // 2. Cerrar turno de empleado
    // =====================================================

    public CerrarTurnoResponse cerrarTurno(UUID usuarioId, Long turnoId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.cerrar_turno_empleado(
                    CAST(:usuarioId AS UUID),
                    CAST(:turnoId AS BIGINT)
                )
                """).param("usuarioId", usuarioId).param("turnoId", turnoId).query((rs, rowNum) -> new CerrarTurnoResponse(

                rs.getObject("exito", Boolean.class), rs.getString("codigo"), rs.getString("mensaje"),

                rs.getObject("turnoId", Long.class), rs.getObject("empleadoId", Long.class), rs.getObject("sucursalId", Long.class),

                rs.getObject("fechaInicio", OffsetDateTime.class), rs.getObject("fechaFin", OffsetDateTime.class),

                rs.getString("estado")

        )).single();
    }

    // =====================================================
    // 3. Obtener empleados de una sucursal
    // =====================================================

    public List<EmpleadoSucursalResponse> obtenerEmpleadosPorSucursal(UUID usuarioGerenteId, Long sucursalId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_empleados_por_sucursal(
                    CAST(:usuarioGerenteId AS UUID),
                    CAST(:sucursalId AS BIGINT)
                )
                """).param("usuarioGerenteId", usuarioGerenteId).param("sucursalId", sucursalId).query((rs, rowNum) -> new EmpleadoSucursalResponse(

                rs.getObject("empleadoId", Long.class), rs.getString("nombre"), rs.getObject("sucursalId", Long.class), rs.getObject("nipConfigurado", Boolean.class), rs.getObject("turnoActivo", Boolean.class)

        )).list();
    }

    // =====================================================
    // 4. Obtener identificador de acceso del empleado
    // =====================================================

    public Optional<String> obtenerIdentificadorEmpleado(UUID usuarioEmpleadoId) {

        return jdbcClient.sql("""
                SELECT u.usr_identificador
                FROM public.usuarios u
                
                INNER JOIN public.roles r
                    ON r.rol_id = u.usr_rol_id
                
                WHERE u.usr_id = :usuarioEmpleadoId
                    AND u.usr_activo = 'T'
                    AND u.usr_eliminado_en IS NULL
                    AND r.rol_nombre = 'EMPLEADO'
                    AND r.rol_activo = 'T'
                """).param("usuarioEmpleadoId", usuarioEmpleadoId).query(String.class).optional();
    }

    // =====================================================
    // 5. Obtener sucursales del gerente
    // =====================================================

    public List<SucursalGerenteResponse> obtenerSucursalesGerente(UUID usuarioGerenteId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_sucursales_gerente(
                    CAST(:usuarioGerenteId AS UUID)
                )
                """).param("usuarioGerenteId", usuarioGerenteId).query((rs, rowNum) -> new SucursalGerenteResponse(

                rs.getObject("sucursalId", Long.class), rs.getString("nombre"), rs.getString("ubicacion"), rs.getObject("esMatriz", Boolean.class), rs.getString("zonaHoraria")

        )).list();
    }

    // =====================================================
    // 6. Obtener turnos activos del gerente
    // =====================================================

    public List<TurnoActivoResponse> obtenerTurnosActivosGerente(UUID usuarioGerenteId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_turnos_activos_gerente(
                    CAST(:usuarioGerenteId AS UUID)
                )
                """).param("usuarioGerenteId", usuarioGerenteId).query((rs, rowNum) -> new TurnoActivoResponse(

                rs.getObject("turnoId", Long.class), rs.getObject("empleadoId", Long.class), rs.getString("nombreEmpleado"),

                rs.getObject("sucursalId", Long.class), rs.getString("nombreSucursal"),

                rs.getObject("gerenteId", Long.class), rs.getObject("fechaInicio", OffsetDateTime.class), rs.getString("estado")

        )).list();
    }

    // =====================================================
    // 7. Obtener turno actual del empleado
    // =====================================================

    public Optional<TurnoActivoResponse> obtenerTurnoActualEmpleado(UUID usuarioEmpleadoId, Long turnoId, Long sucursalId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_turno_actual_empleado(
                    CAST(:usuarioEmpleadoId AS UUID),
                    CAST(:turnoId AS BIGINT),
                    CAST(:sucursalId AS BIGINT)
                )
                """).param("usuarioEmpleadoId", usuarioEmpleadoId).param("turnoId", turnoId).param("sucursalId", sucursalId).query((rs, rowNum) -> new TurnoActivoResponse(

                rs.getObject("turnoId", Long.class), rs.getObject("empleadoId", Long.class), rs.getString("nombreEmpleado"),

                rs.getObject("sucursalId", Long.class), rs.getString("nombreSucursal"),

                rs.getObject("gerenteId", Long.class), rs.getObject("fechaInicio", OffsetDateTime.class), rs.getString("estado")

        )).optional();
    }

    // =====================================================
    // Obtener empleados de la sucursal del supervisor
    // =====================================================

    public List<EmpleadoSucursalResponse> obtenerEmpleadosSupervisor(UUID usuarioSupervisorId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_empleados_supervisor(
                    CAST(:usuarioSupervisorId AS UUID)
                )
                """).param("usuarioSupervisorId", usuarioSupervisorId).query((rs, rowNum) -> new EmpleadoSucursalResponse(

                rs.getObject("empleadoId", Long.class), rs.getString("nombre"), rs.getObject("sucursalId", Long.class), rs.getObject("nipConfigurado", Boolean.class), rs.getObject("turnoActivo", Boolean.class)

        )).list();
    }

    // =====================================================
// Abrir turno de empleado desde el supervisor
// =====================================================

    public AbrirTurnoSupervisorResultado abrirTurnoSupervisor(UUID usuarioSupervisorId, Long empleadoId, String nip) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.abrir_turno_supervisor(
                    CAST(:usuarioSupervisorId AS UUID),
                    CAST(:empleadoId AS BIGINT),
                    CAST(:nip AS VARCHAR)
                )
                """).param("usuarioSupervisorId", usuarioSupervisorId).param("empleadoId", empleadoId).param("nip", nip).query((rs, rowNum) -> new AbrirTurnoSupervisorResultado(

                rs.getObject("exito", Boolean.class), rs.getString("codigo"), rs.getString("mensaje"),

                rs.getObject("turnoId", Long.class), rs.getObject("empleadoId", Long.class), rs.getObject("usuarioEmpleadoId", UUID.class),

                rs.getString("nombreEmpleado"), rs.getObject("sucursalId", Long.class), rs.getObject("supervisorId", Long.class),

                rs.getObject("fechaInicio", OffsetDateTime.class), rs.getObject("intentosRestantes", Integer.class), rs.getObject("bloqueadoHasta", OffsetDateTime.class)

        )).single();
    }
    // =====================================================
// Cerrar turno de empleado mediante NIP
// =====================================================

    public CerrarTurnoNipResultado cerrarTurnoNip(UUID usuarioEmpleadoId, Long turnoId, Long sucursalId, String nip) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.cerrar_turno_empleado_nip(
                    CAST(:usuarioEmpleadoId AS UUID),
                    CAST(:turnoId AS BIGINT),
                    CAST(:sucursalId AS BIGINT),
                    CAST(:nip AS VARCHAR)
                )
                """).param("usuarioEmpleadoId", usuarioEmpleadoId).param("turnoId", turnoId).param("sucursalId", sucursalId).param("nip", nip).query((rs, rowNum) -> new CerrarTurnoNipResultado(

                rs.getObject("exito", Boolean.class), rs.getString("codigo"), rs.getString("mensaje"), rs.getObject("turnoId", Long.class), rs.getObject("empleadoId", Long.class), rs.getObject("sucursalId", Long.class), rs.getObject("fechaInicio", OffsetDateTime.class), rs.getObject("fechaFin", OffsetDateTime.class), rs.getString("estado"), rs.getObject("intentosRestantes", Integer.class), rs.getObject("bloqueadoHasta", OffsetDateTime.class)

        )).single();
    }
}