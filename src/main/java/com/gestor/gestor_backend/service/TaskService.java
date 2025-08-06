package com.gestor.gestor_backend.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.gestor.gestor_backend.Model.Task;
import com.gestor.gestor_backend.repository.TaskRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<Task> listarTareas() {
        return taskRepository.findAll();
    }

    public List<Task> listarPorUsuario(Long userId) {
        return taskRepository.findByUsuarioAsignado_Id(userId);
    }

    public Optional<Task> obtenerPorId(Long id) {
        return taskRepository.findById(id);
    }

    public Task guardar(Task task) {
        return taskRepository.save(task);
    }

    public void eliminar(Long id) {
        taskRepository.deleteById(id);
    }
}
