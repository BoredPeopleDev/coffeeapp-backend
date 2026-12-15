package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.dto.ProductoMenuResponse;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class ProductosRepository {

    private final JdbcClient jdbcClient;

    public ProductosRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<ProductoMenuResponse> obtenerProductosEmpleado(UUID usuarioEmpleadoId, Long turnoId, Long sucursalId) {

        return jdbcClient.sql("""
                SELECT *
                FROM public.obtener_productos_empleado(
                    CAST(:usuarioEmpleadoId AS UUID),
                    CAST(:turnoId AS BIGINT),
                    CAST(:sucursalId AS BIGINT)
                )
                """).param("usuarioEmpleadoId", usuarioEmpleadoId).param("turnoId", turnoId).param("sucursalId", sucursalId).query((rs, rowNum) -> new ProductoMenuResponse(

                rs.getObject("productoId", Long.class),

                rs.getString("nombre"),

                rs.getString("descripcion"),

                rs.getBigDecimal("precio"),

                rs.getObject("puntosOtorgados", Integer.class)

        )).list();
    }
}