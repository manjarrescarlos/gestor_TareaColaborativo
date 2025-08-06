package com.gestor.gestor_backend.controllers;

import com.gestor.gestor_backend.Model.User;
import com.gestor.gestor_backend.security.JwtUtil;
import com.gestor.gestor_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    // DTO para el login
    public static class LoginRequest {
        public String correo;
        public String contrasena;
    }

    // Registro de usuarios
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody(required = false) User user) {
        if (user == null) {
            return ResponseEntity.badRequest().body("El cuerpo de la solicitud está vacío o malformado.");
        }

        try {
            User nuevo = userService.guardarUsuario(user);  // Asegúrate de que aquí se cifre la contraseña
            return ResponseEntity.ok(nuevo);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al registrar el usuario: " + e.getMessage());
        }
    }

    // Login de usuarios
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        if (loginRequest == null || loginRequest.correo == null || loginRequest.contrasena == null) {
            return ResponseEntity.badRequest().body("Correo y contraseña son requeridos.");
        }

        try {
            User usuario = userService.buscarPorCorreo(loginRequest.correo);

            if (usuario == null || !userService.validarPassword(loginRequest.contrasena, usuario.getContraseña())) {
                return ResponseEntity.status(401).body("Credenciales inválidas");
            }

            String token = jwtUtil.generarToken(usuario);

            // Retornamos un objeto con clave 'token' para Swagger
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al iniciar sesión: " + e.getMessage());
        }
    }
}
