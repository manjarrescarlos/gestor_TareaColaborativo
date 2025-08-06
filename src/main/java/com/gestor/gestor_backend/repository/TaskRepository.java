package com.gestor.gestor_backend.repository;

import com.gestor.gestor_backend.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUsuarioAsignadoId(Long usuarioId);
}
