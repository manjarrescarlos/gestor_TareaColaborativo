package com.gestor.gestor_backend.service;

import com.gestor.gestor_backend.Model.Task;
import com.gestor.gestor_backend.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<Task> listarPorUsuario(Long usuarioId) {
        return taskRepository.findByUsuarioAsignadoId(usuarioId);
    }

    public Task guardar(Task task) {
        return taskRepository.save(task);
    }
}
