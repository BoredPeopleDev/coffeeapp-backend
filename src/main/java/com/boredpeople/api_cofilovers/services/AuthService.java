package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.models.*;
import com.boredpeople.api_cofilovers.models.dto.*;
import com.boredpeople.api_cofilovers.repositories.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.boredpeople.api_cofilovers.config.JwtProperties;

import java.util.Locale;

import org.springframework.security.authentication.BadCredentialsException;

import java.util.UUID;

@Service
@RequiredArgsConstructor

public class AuthService {

    private final ClientesRepository clientesRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final AdministradorRepository administradorRepository;
    private final GerenteRepository gerenteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final SupervisorRepository supervisorRepository;

    public AuthResponse login(LoginRequest request) {

        String identificador = request.correo().trim().toLowerCase(Locale.ROOT);

        Usuario usuario = usuarioRepository.findByIdentificadorIgnoreCaseAndEliminadoEnIsNull(identificador)
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

        // Validar contraseña
        if (!passwordEncoder.matches(request.password(), usuario.getPasswordHash())) {
            throw new BadCredentialsException("Credenciales inválidas");
        }

        // Validar estado del usuario
        if (!"T".equals(usuario.getActivo())) {
            throw new BadCredentialsException("Credenciales inválidas");
        }

        // Validar estado del rol
        if (usuario.getRol() == null || !"T".equals(usuario.getRol().getActivo())) {

            throw new BadCredentialsException("Credenciales inválidas");
        }

        String rolNombre = usuario.getRol().getNombre().toUpperCase(Locale.ROOT);

        UUID perfilId = usuario.getId();
        String nombreMostrar;

        switch (rolNombre) {

            case "CLIENTE" -> {

                Clientes cliente = clientesRepository.findByUsuarioId(usuario.getId())
                        .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

                if (!"T".equals(cliente.getCliActivo()) || cliente.getCliEliminadoEn() != null) {

                    throw new BadCredentialsException("Credenciales inválidas");
                }

                perfilId = cliente.getCliId();
                nombreMostrar = cliente.getCliNombre();
            }

            case "ADMIN" ->
                nombreMostrar = administradorRepository.findByUsuarioId(usuario.getId()).map(Administrador::getNombre)
                        .orElse(usuario.getIdentificador());

            case "GERENTE" ->
                nombreMostrar = gerenteRepository.findByUsuarioId(usuario.getId()).map(Gerente::getNombre)
                        .orElse(usuario.getIdentificador());

            case "EMPLEADO" ->
                nombreMostrar = empleadoRepository.findByUsuarioId(usuario.getId()).map(Empleados::getNombre)
                        .orElse(usuario.getIdentificador());
            case "SUPERVISOR" -> {

                supervisorRepository
                        .findByUsuarioIdAndEliminadoEnIsNull(
                                usuario.getId())
                        .orElseThrow(() -> new BadCredentialsException(
                                "Credenciales inválidas"));

                nombreMostrar = usuario.getNombre() != null
                        && !usuario.getNombre().isBlank()
                                ? usuario.getNombre()
                                : usuario.getIdentificador();
            }

            default -> throw new BadCredentialsException("Credenciales inválidas");
        }

        String accessToken = jwtService.generateAccessToken(usuario);

        return new AuthResponse(

                perfilId,
                "Bienvenido, " + nombreMostrar,
                nombreMostrar,
                usuario.getIdentificador(),
                rolNombre,
                accessToken,
                "Bearer",
                jwtProperties.expiration()

        );
    }

    @Transactional
    public AuthResponse registrarCliente(RegisterRequest request) {
        String correoLimpio = request.correo().trim().toLowerCase();
        String nombreLimpio = request.nombre().trim();

        if (usuarioRepository.existsByIdentificadorIgnoreCaseAndEliminadoEnIsNull(correoLimpio)) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Rol rolCliente = rolRepository.findByNombre("CLIENTE")
                .orElseThrow(() -> new IllegalStateException("Rol CLIENTE no configurado en BD"));

        String hash = passwordEncoder.encode(request.password());

        Usuario usuarioGuardado = usuarioRepository.save(Usuario.builder().rol(rolCliente).nombre(nombreLimpio)
                .identificador(correoLimpio).passwordHash(hash).build());

        Clientes nuevoCliente = new Clientes();
        nuevoCliente.setUsuario(usuarioGuardado);
        nuevoCliente.setCliNombre(nombreLimpio);
        nuevoCliente.setCliCorreo(correoLimpio);
        nuevoCliente.setCliPasswordHash(hash);
        nuevoCliente.setCliActivo("T");

        Clientes clienteGuardado = clientesRepository.save(nuevoCliente);

        String accessToken = jwtService.generateAccessToken(
                usuarioGuardado);

        return new AuthResponse(

                clienteGuardado.getCliId(),
                "Bienvenido, " + clienteGuardado.getCliNombre(),
                clienteGuardado.getCliNombre(),
                usuarioGuardado.getIdentificador(),
                rolCliente.getNombre(),
                accessToken,
                "Bearer",
                jwtProperties.expiration()

        );
    }

}
