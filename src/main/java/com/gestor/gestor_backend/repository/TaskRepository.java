package com.gestor.gestor_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestor.gestor_backend.Model.Task;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Buscar tareas por el ID del usuario asignado
    List<Task> findByUsuarioAsignado_Id(Long userId);
}
