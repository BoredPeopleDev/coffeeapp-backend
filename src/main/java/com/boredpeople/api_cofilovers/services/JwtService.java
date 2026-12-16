package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.config.JwtProperties;
import com.boredpeople.api_cofilovers.models.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final JwtProperties jwtProperties;

    public String generateAccessToken(Usuario usuario) {

        Instant now = Instant.now();

        Instant expiration = now.plusSeconds(jwtProperties.expiration());

        String rol = usuario.getRol().getNombre().toUpperCase(Locale.ROOT);

        JwtClaimsSet claims = JwtClaimsSet.builder()

                .issuer(jwtProperties.issuer())

                .subject(usuario.getId().toString())

                .audience(List.of(jwtProperties.audience()))

                .issuedAt(now)

                .expiresAt(expiration)

                .id(UUID.randomUUID().toString())

                .claim("rol", rol)

                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }

    public String generateOperationalAccessToken(UUID usuarioEmpleadoId, Long turnoId, Long sucursalId) {

        Instant now = Instant.now();

        Instant expiration = now.plusSeconds(jwtProperties.expiration());

        JwtClaimsSet claims = JwtClaimsSet.builder()

                .issuer(jwtProperties.issuer())

                .subject(usuarioEmpleadoId.toString())

                .audience(List.of(jwtProperties.audience()))

                .issuedAt(now)

                .expiresAt(expiration)

                .id(UUID.randomUUID().toString())

                .claim("rol", "EMPLEADO")

                .claim("tipoSesion", "OPERATIVA")

                .claim("turnoId", turnoId)

                .claim("sucursalId", sucursalId)

                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }
}