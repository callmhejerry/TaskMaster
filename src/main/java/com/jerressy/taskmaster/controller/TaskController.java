package com.jerressy.taskmaster.controller;

import com.jerressy.taskmaster.dto.TaskDTO;
import com.jerressy.taskmaster.dto.TaskRequestDTO;
import com.jerressy.taskmaster.dto.TaskUpdateRequestDTO;
import com.jerressy.taskmaster.entity.TaskEntity;
import com.jerressy.taskmaster.mappers.TaskMappers;
import com.jerressy.taskmaster.service.TaskService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController()
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping("/api/v1/tasks")
    public ResponseEntity<@NonNull TaskDTO> createTask(@RequestBody TaskRequestDTO taskRequestDTO) {
        TaskEntity task = taskService.createTask(taskRequestDTO);
        LocalDateTime now  = LocalDateTime.now();
        System.out.println("Now: " + now.toString());
        return ResponseEntity.ok(TaskMappers.mapToDTO(task));
    }

    @GetMapping("/api/v1/tasks")
    public ResponseEntity<@NonNull List<TaskDTO>> getAllTasks() {
        List<TaskEntity> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks.stream().map(TaskMappers::mapToDTO).toList());
    }

    @GetMapping("/api/v1/tasks/{id}")
    public ResponseEntity<@NonNull TaskDTO> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(TaskMappers.mapToDTO(taskService.getTaskById(id)));
    }

    @PutMapping("/api/v1/tasks/{id}")
    public ResponseEntity<@NonNull TaskDTO> updateTask(@PathVariable Long id, @RequestBody TaskUpdateRequestDTO taskUpdateRequestDTO) {
        return ResponseEntity.ok(TaskMappers.mapToDTO(taskService.updateTask(id,taskUpdateRequestDTO)));
    }

    @DeleteMapping("/api/v1/tasks/{id}")
    public ResponseEntity<@NonNull TaskDTO> deleteTask(@PathVariable Long id) {
        return ResponseEntity.ok(TaskMappers.mapToDTO(taskService.deleteTask(id)));
    }
}
