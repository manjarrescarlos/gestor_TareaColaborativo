package com.gestor.gestor_backend.controllers;

import com.gestor.gestor_backend.Model.User;
import com.gestor.gestor_backend.security.JwtUtil;
import com.gestor.gestor_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody User user) {
        User nuevo = userService.guardarUsuario(user);
        return ResponseEntity.ok(nuevo);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User usuario = userService.buscarPorCorreo(user.getCorreo());
        if (usuario == null || !usuario.getContraseña().equals(user.getContraseña())) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
        String token = jwtUtil.generarToken(usuario);
        return ResponseEntity.ok(token);
    }
}