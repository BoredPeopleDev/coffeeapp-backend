package com.boredpeople.api_cofilovers.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .formLogin(AbstractHttpConfigurer::disable)

                .httpBasic(AbstractHttpConfigurer::disable)

                .exceptionHandling(exception -> exception.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))

                .authorizeHttpRequests(auth -> auth

                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                        // Autenticacion y registro de clientes
                        .requestMatchers(HttpMethod.POST, "/clientes/login", "/clientes/registro").permitAll()

                        // Endpoints del cliente
                        // MVP: el canje se inicia exclusivamente desde el empleado.
                        .requestMatchers(HttpMethod.POST, "/clientes/me/canjes", "/clientes/me/canjes/*/codigo").denyAll()

                        // Endpoints del cliente
                        .requestMatchers("/clientes/me", "/clientes/me/**").hasRole("CLIENTE")

                        // MVP: impedir confirmación sin NIP.
                        .requestMatchers(HttpMethod.POST, "/empleados/canjes/confirmar").denyAll()

                        // Registro de compras y confirmacion de canjes
                        .requestMatchers(HttpMethod.POST, "/empleados/compras", "/empleados/compras/identificar-cliente", "/empleados/compras/validar-ticket", "/empleados/canjes/recompensas", "/empleados/canjes/confirmar-nip").hasRole("EMPLEADO")

                        // Consultas del gerente
                        .requestMatchers(HttpMethod.GET, "/gerentes/sucursales", "/gerentes/sucursales/*/empleados", "/gerentes/turnos/activos").hasRole("GERENTE")
                        // Consultas del supervisor
                        .requestMatchers(HttpMethod.GET, "/supervisores/empleados").hasRole("SUPERVISOR")
                        // Apertura de turnos por el supervisor
                        .requestMatchers(HttpMethod.POST, "/supervisores/turnos/abrir").hasRole("SUPERVISOR")
                        // Apertura y cierre de turnos por el gerente
                        .requestMatchers(HttpMethod.POST, "/gerentes/turnos/abrir", "/gerentes/turnos/*/cerrar").hasRole("GERENTE")

                        // Cierre de turno por el empleado
                        // Cierre de turno por el empleado
                        .requestMatchers(HttpMethod.POST, "/empleados/turnos/cerrar", "/empleados/turnos/cerrar-nip").hasRole("EMPLEADO")

                        // Consultar turno actual del empleado
                        .requestMatchers(HttpMethod.GET, "/empleados/turnos/actual").hasRole("EMPLEADO")

                        // Consultar catalogo de productos
                        .requestMatchers(HttpMethod.GET, "/empleados/productos").hasRole("EMPLEADO")

                        // Denegar cualquier otra solicitud
                        .anyRequest().denyAll()

                )

                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));

        return http.build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();

        authoritiesConverter.setAuthoritiesClaimName("rol");

        authoritiesConverter.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

        return converter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
}