package com.jose.logincrud.controller;

import com.jose.logincrud.entity.Usuario;
import com.jose.logincrud.repository.UsuarioRepository;
import com.jose.logincrud.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        String username = body.getOrDefault("username", "");
        String password = body.getOrDefault("password", "");

        Optional<Usuario> opt = usuarioRepository.findByUsername(username);
        if (opt.isPresent()) {
            Usuario u = opt.get();
            boolean ok = false;
            if (u.getPassword() != null) {
                if (u.getPassword().startsWith("$2a$") || u.getPassword().startsWith("$2b$")) {
                    ok = passwordEncoder.matches(password, u.getPassword());
                } else {
                    ok = password.equals(u.getPassword());
                }
            }
            if (ok) {
                String token = jwtUtil.generateToken(username);
                return Map.of("token", token, "username", username);
            }
        }
        return Map.of("error", "Usuario o contraseña incorrectos");
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Usuario usuario) {
        if (usuario.getPassword() != null) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        usuarioRepository.save(usuario);
        return Map.of("ok", true);
    }
}
