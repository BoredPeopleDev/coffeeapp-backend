package com.boredpeople.api_cofilovers.services;


import com.boredpeople.api_cofilovers.models.*;
import com.boredpeople.api_cofilovers.models.dto.*;
import com.boredpeople.api_cofilovers.repositories.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor

public class DataServices {

    private final ClientesRepository clientesRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final AdministradorRepository administradorRepository;
    private final GerenteRepository gerenteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthResponse login(LoginRequest request) {
        String identificador = request.correo().trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByIdentificadorIgnoreCaseAndEliminadoEnIsNull(identificador).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        String rolNombre = usuario.getRol().getNombre().toUpperCase();
        UUID perfilId = usuario.getId();
        String nombreMostrar;

        switch (rolNombre) {
            case "CLIENTE" -> {
                Clientes cliente = clientesRepository.findByUsuarioId(usuario.getId())
                        .orElseThrow(() -> new IllegalArgumentException("Perfil de cliente no encontrado"));
                perfilId = cliente.getCliId(); // ajusta al nombre exacto de tu getter en Clientes
                nombreMostrar = cliente.getCliNombre();
            }
            case "ADMIN" -> nombreMostrar = administradorRepository.findByUsuarioId(usuario.getId())
                    .map(Administrador::getNombre)
                    .orElse(usuario.getIdentificador());
            case "GERENTE" -> nombreMostrar = gerenteRepository.findByUsuarioId(usuario.getId())
                    .map(Gerente::getNombre)
                    .orElse(usuario.getIdentificador());
            case "EMPLEADO" -> nombreMostrar = empleadoRepository.findByUsuarioId(usuario.getId())
                    .map(Empleados::getNombre)
                    .orElse(usuario.getIdentificador());
            default -> nombreMostrar = usuario.getIdentificador();
        }

        if (!"T".equalsIgnoreCase(usuario.getActivo())) {
            throw new IllegalArgumentException("La cuenta está inactiva");
        }

        if (!passwordEncoder.matches(request.password(), usuario.getPasswordHash())) {
            throw new IllegalArgumentException("Contraseña incorrecta");
        }

        return new AuthResponse(perfilId, "Bienvenido, " + nombreMostrar, nombreMostrar, usuario.getIdentificador(), rolNombre);
    }

    @Transactional
    public AuthResponse registrarCliente(RegisterRequest request) {
        String correoLimpio = request.correo().trim().toLowerCase();
        String nombreLimpio = request.nombre().trim();

        if (usuarioRepository.existsByIdentificadorIgnoreCaseAndEliminadoEnIsNull(correoLimpio)) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Rol rolCliente = rolRepository.findByNombre("CLIENTE").orElseThrow(() -> new IllegalStateException("Rol CLIENTE no configurado en BD"));

        String hash = passwordEncoder.encode(request.password());

        Usuario usuarioGuardado = usuarioRepository.save(
                Usuario.builder()
                        .rol(rolCliente)
                        .nombre(nombreLimpio)
                        .identificador(correoLimpio)
                        .passwordHash(hash)
                        .build()
        );

        Clientes nuevoCliente = new Clientes();
        nuevoCliente.setUsuario(usuarioGuardado);
        nuevoCliente.setCliNombre(nombreLimpio);
        nuevoCliente.setCliCorreo(correoLimpio);
        nuevoCliente.setCliPasswordHash(hash);
        nuevoCliente.setCliActivo("T");

        Clientes clienteGuardado = clientesRepository.save(nuevoCliente);

        return new AuthResponse(clienteGuardado.getCliId(), "Bienvenido, " + clienteGuardado.getCliNombre(), clienteGuardado.getCliCorreo(), usuarioGuardado.getIdentificador(), rolCliente.getNombre());
    }


}
