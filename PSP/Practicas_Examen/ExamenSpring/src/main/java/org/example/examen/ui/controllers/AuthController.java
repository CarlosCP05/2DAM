package org.example.examen.ui.controllers;

import jakarta.servlet.http.HttpSession;


import lombok.val;
import org.example.examen.data.UserRepository;
import org.example.examen.data.mappers.UsuarioMapper;
import org.example.examen.data.modelo.UserEntity;
import org.example.examen.domain.modelo.Usuario;
import org.example.examen.ui.service.AuthService;
import org.example.examen.ui.service.EmailService;
import org.example.examen.ui.dto.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.SecureRandom;
import java.util.*;

@RestController
@RequestMapping("/")
public class AuthController {

    private final AuthService authService;
    private final UserRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;


   private final UsuarioMapper userMapper;

    public AuthController(AuthService authService, UserRepository usuarioRepository, PasswordEncoder passwordEncoder, EmailService emailService, UsuarioMapper userMapper) {
        this.authService = authService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
        this.userMapper = userMapper;
    }

    //Recordar separar en 2
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpSession session) {
        Optional<Usuario> usuario = authService.login(request.username(), request.password(), session);


        if (usuario.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Login exitoso");
            response.put("usuario", Map.of(
                "id", usuario.get().id(),
                "username", usuario.get().username(),
                "email", usuario.get().email(),
                "nombre", usuario.get().nombre()
            ));
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(Map.of("success", false, "message", "Credenciales inválidas"));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistroRequest request) {
        if (usuarioRepository.existsByName(request.username())) {
            return ResponseEntity.badRequest()
                .body(Map.of("success", false, "message", "El username ya existe"));
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        SecureRandom sr =  new SecureRandom();
        byte [] secure = new byte[16];
        sr.nextBytes(secure);
        String codigoActivacionSecure = new String(Base64.getUrlEncoder().encode(secure));

        Usuario nuevoUsuario = new Usuario(
            null,
            request.username(),
            hashedPassword,
            request.email(),
            request.nombre(),
            codigoActivacionSecure,
            false
        );


        emailService.enviarEmailActivacion(nuevoUsuario.email(), nuevoUsuario.nombre(), nuevoUsuario.codigoActivacion());


        Usuario usuarioGuardado = userMapper.toModel(usuarioRepository.save(userMapper.toEntity(nuevoUsuario)));

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(Map.of(
                "success", true,
                "message", "Usuario registrado exitosamente",
                "usuario", Map.of(
                    "id", usuarioGuardado.id(),
                    "username", usuarioGuardado.username(),
                    "email", usuarioGuardado.email(),
                    "nombre", usuarioGuardado.nombre()
                )
            ));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        authService.logout(session);
        return ResponseEntity.ok(Map.of("success", true, "message", "Logout exitoso"));
    }

    @GetMapping("/session")
    public ResponseEntity<?> checkSession(HttpSession session) {
        if (authService.isAuthenticated(session)) {
            Long usuarioId = authService.getUsuarioIdFromSession(session);
            Optional<UserEntity> usuario = usuarioRepository.findById(usuarioId);

            if (usuario.isPresent()) {
                val user = userMapper.toModel(usuario.get());
                return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "usuario", Map.of(
                        "id", user.id(),
                        "username", user.username(),
                        "email", user.email(),
                        "nombre", user.nombre()
                    )
                ));
            }
        }

        return ResponseEntity.ok(Map.of("authenticated", false));
    }
}
