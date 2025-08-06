package com.gestor.gestor_backend.controllers;

import com.gestor.gestor_backend.Model.Task;
import com.gestor.gestor_backend.Model.User;
import com.gestor.gestor_backend.service.TaskService;
import com.gestor.gestor_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    @GetMapping("/mis-tareas")
    public ResponseEntity<List<Task>> obtenerMisTareas(@AuthenticationPrincipal UserDetails userDetails) {
        String correo = userDetails.getUsername();
        User usuario = userService.buscarPorCorreo(correo);
        return ResponseEntity.ok(taskService.listarPorUsuario(usuario.getId()));
    }

    @PostMapping
    public ResponseEntity<Task> crearTarea(@AuthenticationPrincipal UserDetails userDetails,
                                           @Valid @RequestBody Task task) {
        String correo = userDetails.getUsername();
        User usuario = userService.buscarPorCorreo(correo);
        task.setUsuarioAsignado(usuario);
        Task nueva = taskService.guardar(task);
        return ResponseEntity.ok(nueva);
    }
}