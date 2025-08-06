package com.gestor.gestor_backend.controllers;

import com.gestor.gestor_backend.Model.User;
import com.gestor.gestor_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User newUser = userService.guardarUsuario(user);
        return ResponseEntity.ok(newUser);
    }

    @GetMapping("/{correo}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String correo) {
        return userService.loadUserByUsername(correo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}