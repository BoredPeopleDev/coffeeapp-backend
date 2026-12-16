package com.boredpeople.api_cofilovers.repositories;

import com.boredpeople.api_cofilovers.models.dto.RecompensaResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class RecompensasRepository {

    private final JdbcClient jdbcClient;

    public List<RecompensaResponse> obtenerRecompensas(UUID usuarioId) {

        return jdbcClient.sql("""
                        
                        SELECT *
                        FROM public.obtener_recompensas(
                            CAST(:usuarioId AS UUID)
                        )
                        
                        """)

                .param("usuarioId", usuarioId)

                .query((rs, rowNum) -> new RecompensaResponse(

                        rs.getLong("recompensaId"), rs.getLong("cafeteriaId"), rs.getString("cafeteriaNombre"), rs.getString("nombre"), rs.getString("descripcion"), rs.getInt("costoPuntos"), rs.getInt("puntosDisponibles"), rs.getInt("sellosActuales"), rs.getInt("sellosMeta"), rs.getBoolean("disponibleParaCanje"), rs.getString("motivo")

                ))

                .list();
    }
}