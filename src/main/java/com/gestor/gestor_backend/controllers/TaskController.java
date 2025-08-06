package com.gestor.gestor_backend.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestor.gestor_backend.service.TaskService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import com.gestor.gestor_backend.Model.Task; 
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> obtenerTodas() {
        return ResponseEntity.ok(taskService.listarTareas());
    }

    @GetMapping("/usuario/{userId}")
    public ResponseEntity<List<Task>> obtenerPorUsuario(@PathVariable Long userId) {
        return ResponseEntity.ok(taskService.listarPorUsuario(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> obtenerPorId(@PathVariable Long id) {
        return taskService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Task> crear(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.guardar(task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> actualizar(@PathVariable Long id, @RequestBody Task task) {
        return taskService.obtenerPorId(id)
                .map(t -> {
                    task.setId(id);
                    return ResponseEntity.ok(taskService.guardar(task));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        taskService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    
}
