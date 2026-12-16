package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.time.OffsetDateTime;
@Repository
@RequiredArgsConstructor
public class CanjeNipRepository {
    private final JdbcClient jdbcClient;
    public List<RecompensaEmpleadoResponse> recompensas(UUID usuario, Long turno, UUID qr) {
        return jdbcClient.sql("""
            SELECT * FROM public.obtener_recompensas_empleado(CAST(:usuario AS UUID), CAST(:qr AS UUID), CAST(:turno AS BIGINT))
            """).param("usuario",usuario).param("qr",qr).param("turno",turno)
            .query((rs,n)->new RecompensaEmpleadoResponse(rs.getObject("clienteId",UUID.class),rs.getObject("tarjetaId",Long.class),rs.getObject("recompensaId",Long.class),rs.getObject("productoId",Long.class),rs.getString("nombre"),rs.getInt("costoPuntos"),rs.getInt("puntosDisponibles"),rs.getInt("sellosActuales"),rs.getInt("sellosMeta"),rs.getBoolean("disponibleParaCanje"),rs.getString("motivo"))).list();
    }
    public CanjeNipResponse confirmar(UUID usuario, Long turno, ConfirmarCanjeNipRequest r) {
        return jdbcClient.sql("""
            SELECT * FROM public.confirmar_canje_empleado(CAST(:usuario AS UUID), CAST(:qr AS UUID), CAST(:turno AS BIGINT), CAST(:tarjeta AS BIGINT), CAST(:recompensa AS BIGINT), CAST(:nip AS VARCHAR))
            """).param("usuario",usuario).param("qr",r.codigoQr()).param("turno",turno).param("tarjeta",r.tarjetaId()).param("recompensa",r.recompensaId()).param("nip",r.nip())
            .query((rs,n)->new CanjeNipResponse(rs.getObject("exito",Boolean.class),rs.getString("codigo"),rs.getString("mensaje"),rs.getObject("intentosRestantes",Integer.class),rs.getObject("bloqueadoHasta",OffsetDateTime.class),rs.getObject("canjeId",Long.class),rs.getObject("clienteId",UUID.class),rs.getObject("recompensaId",Long.class),rs.getString("nombreRecompensa"),rs.getObject("sucursalId",Long.class),rs.getObject("puntosDescontados",Integer.class),rs.getObject("puntosAcumulados",Integer.class),rs.getObject("sellosActuales",Integer.class),rs.getObject("sellosMeta",Integer.class),rs.getString("estado"),rs.getObject("confirmadoEn",OffsetDateTime.class))).single();
    }
}
