package com.jose.logincrud.controller;

import com.jose.logincrud.entity.Usuario;
import com.jose.logincrud.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class UsuarioRestController {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioRestController(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    // ✅ Listar todos los usuarios
    @GetMapping
    public List<Usuario> list() {
        return repo.findAll();
    }

    // ✅ Obtener un usuario por ID
    @GetMapping("/{id}")
    public Optional<Usuario> get(@PathVariable Long id) {
        return repo.findById(id);
    }

    // ✅ Crear usuario nuevo con contraseña encriptada
    @PostMapping
    public Usuario create(@RequestBody Usuario u) {
        if (u.getPassword() != null && !u.getPassword().isBlank()) {
            u.setPassword(encoder.encode(u.getPassword()));
        }
        return repo.save(u);
    }

    // ✅ Actualizar usuario — conserva contraseña si no se envía una nueva
    @PutMapping("/{id}")
    public Usuario update(@PathVariable Long id, @RequestBody Usuario u) {
        Usuario existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Actualizar el username
        existente.setUsername(u.getUsername());

        // Si se envía una nueva contraseña, la encriptamos
        if (u.getPassword() != null && !u.getPassword().isBlank()) {
            existente.setPassword(encoder.encode(u.getPassword()));
        }
        // Si no se envía contraseña, mantenemos la existente (no hacemos nada)

        return repo.save(existente);
    }

    // ✅ Eliminar usuario por ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
