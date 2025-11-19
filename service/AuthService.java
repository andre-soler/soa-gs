package com.gs.gs_project.service;

import com.gs.gs_project.dto.AuthDTO;
import com.gs.gs_project.entities.Usuario;
import com.gs.gs_project.repositories.UsuarioRepository;
import com.gs.gs_project.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UsuarioRepository usuarioRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String login(AuthDTO dto) {

        // Agora findByEmail retorna Optional<Usuario>
        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));

        boolean senhaValida = passwordEncoder.matches(dto.getSenha(), usuario.getSenha());

        if (!senhaValida) {
            throw new RuntimeException("Senha inválida");
        }

        // Gerar token JWT
        return jwtUtil.gerarToken(usuario.getEmail(), usuario.getPerfil().name());
    }
}
