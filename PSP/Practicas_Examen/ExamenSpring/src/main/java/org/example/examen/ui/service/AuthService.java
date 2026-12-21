package org.example.examen.ui.service;

import jakarta.servlet.http.HttpSession;

import org.example.examen.data.UserRepository;
import org.example.examen.data.mappers.UsuarioMapper;
import org.example.examen.data.modelo.UserEntity;
import org.example.examen.domain.modelo.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    public AuthService(UserRepository usuarioRepository, PasswordEncoder passwordEncoder, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
    }

    public Optional<Usuario> login(String username, String password, HttpSession session) {
        Optional<UserEntity> usuario = usuarioRepository.findByName(username);

        if (usuario.isPresent() && passwordEncoder.matches(password, usuario.get().getPassword())) {
            session.setAttribute("usuario", usuario);
            return Optional.ofNullable(usuarioMapper.toModel(usuario.get()));
        }

        return Optional.empty();
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }

    public boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }

    public Long getUsuarioIdFromSession(HttpSession session) {
        return ((Usuario) session.getAttribute("usuario")).id();
    }
}
