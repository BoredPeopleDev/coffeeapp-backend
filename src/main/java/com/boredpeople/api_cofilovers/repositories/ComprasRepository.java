package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.dto.*;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.core.JacksonException;
import org.springframework.dao.DataRetrievalFailureException;

import java.util.Arrays;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class ComprasRepository {

    private final JdbcClient jdbcClient;
    private final JsonMapper jsonMapper;

    public RegistrarCompraResponse registrarCompra(UUID usuarioId, UUID codigoQr, String numeroOrden, Long turnoId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.registrar_compra(
                    CAST(:usuarioId AS UUID),
                    CAST(:codigoQr AS UUID),
                    CAST(:numeroOrden AS VARCHAR),
                    CAST(:turnoId AS BIGINT)
                )
                """).param("usuarioId", usuarioId).param("codigoQr", codigoQr).param("numeroOrden", numeroOrden).param("turnoId", turnoId).query((rs, rowNum) -> new RegistrarCompraResponse(rs.getLong("compraId"), rs.getObject("clienteId", UUID.class), rs.getLong("sucursalId"), rs.getString("numeroOrden"), rs.getBigDecimal("totalCompra"), rs.getInt("puntosOtorgados"), rs.getInt("puntosAcumulados"), rs.getBoolean("selloOtorgado"), rs.getInt("sellosActuales"), rs.getInt("sellosMeta"), rs.getBoolean("tarjetaCompletada"), rs.getString("motivoSello"))).single();
    }

    public IdentificarClienteResponse identificarCliente(UUID usuarioId, UUID codigoQr, Long turnoId) {
        return jdbcClient.sql("""
                SELECT * FROM public.identificar_cliente_qr(
                    CAST(:usuarioId AS UUID), CAST(:codigoQr AS UUID), CAST(:turnoId AS BIGINT))
                """).param("usuarioId", usuarioId).param("codigoQr", codigoQr).param("turnoId", turnoId).query((rs, n) -> new IdentificarClienteResponse(rs.getObject("clienteId", UUID.class), rs.getString("nombre"), rs.getInt("sellosActuales"), rs.getInt("sellosMeta"), rs.getInt("puntosAcumulados"), rs.getBoolean("tarjetaCompletada"))).single();
    }

    public ValidarTicketResponse validarTicket(UUID usuarioId, UUID codigoQr, String numeroTicket, Long turnoId) {
        return jdbcClient.sql("""
                SELECT * FROM public.validar_ticket_test(
                    CAST(:usuarioId AS UUID), CAST(:codigoQr AS UUID),
                    CAST(:numeroTicket AS VARCHAR), CAST(:turnoId AS BIGINT))
                """).param("usuarioId", usuarioId).param("codigoQr", codigoQr).param("numeroTicket", numeroTicket).param("turnoId", turnoId).query((rs, n) -> {
            ProductoTicketResponse[] productos;
            try {
                productos = jsonMapper.readValue(rs.getString("productos"), ProductoTicketResponse[].class);
            } catch (JacksonException ex) {
                throw new DataRetrievalFailureException("Detalle de ticket inválido", ex);
            }
            if (productos == null || productos.length == 0) {
                throw new DataRetrievalFailureException("Detalle de ticket vacío");
            }
            return new ValidarTicketResponse(rs.getLong("ticketId"), rs.getString("numeroTicket"), rs.getObject("clienteId", UUID.class), rs.getLong("sucursalId"), Arrays.asList(productos), rs.getLong("cantidadProductos"), rs.getBigDecimal("totalCompra"), rs.getInt("puntosOtorgados"));
        }).single();
    }
}
