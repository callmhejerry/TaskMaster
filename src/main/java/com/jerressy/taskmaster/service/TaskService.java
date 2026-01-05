package com.jerressy.taskmaster.service;

import com.jerressy.taskmaster.dto.TaskRequestDTO;
import com.jerressy.taskmaster.dto.TaskUpdateRequestDTO;
import com.jerressy.taskmaster.entity.Category;
import com.jerressy.taskmaster.entity.TaskEntity;
import com.jerressy.taskmaster.entity.TaskPriority;
import com.jerressy.taskmaster.entity.TaskStatus;
import com.jerressy.taskmaster.exceptions.NoTaskFoundException;
import com.jerressy.taskmaster.exceptions.UpdateTaskException;
import com.jerressy.taskmaster.repository.TaskRepository;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskEntity createTask(TaskRequestDTO taskRequestDTO) {
        TaskEntity task = new TaskEntity();
        task.setTitle(taskRequestDTO.title());
        task.setDescription(taskRequestDTO.description());
        task.setDueDate(taskRequestDTO.dueDate());
        task.setPriority(taskRequestDTO.priority());

        taskRepository.save(task);
        return task;
    }

    public List<TaskEntity> getAllTasks() {
        return taskRepository
                .findAll()
                .stream()
                .filter((t) -> !t.getIsDeleted()).toList();
    }

    public TaskEntity getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new NoTaskFoundException(id));
    }

    @Transactional
    public TaskEntity updateTask(
            Long taskId,
            TaskUpdateRequestDTO taskUpdateRequestDTO
    ) {
        TaskEntity task = taskRepository
                .findById(taskId)
                .orElseThrow(() -> new NoTaskFoundException(taskId));

        if (task.getStatus() == TaskStatus.COMPLETED) {
            throw new UpdateTaskException("Cannot update " +
                    "a completed task");
        }

        if (taskUpdateRequestDTO.getTitle() != null) {
            task.setTitle(taskUpdateRequestDTO.getTitle());
        }
        if (taskUpdateRequestDTO.getDescription() != null) {
            task.setDescription(taskUpdateRequestDTO.getDescription());
        }
        if (taskUpdateRequestDTO.getDueDate() != null) {
            task.setDueDate(taskUpdateRequestDTO.getDueDate());
        }

        if (taskUpdateRequestDTO.getStatus() != null) {
            task.setStatus(taskUpdateRequestDTO.getStatus());
        }

        task.setUpdatedAt(LocalDateTime.now());

        return task;
    }

    @Transactional
    public TaskEntity updateTaskPriority(
            Long taskId,
            TaskPriority taskPriority
    ) {
        TaskEntity task = taskRepository
                .findById(taskId)
                .orElseThrow(() -> new NoTaskFoundException(taskId));
        task.setPriority(taskPriority);
        return task;
    }

    @Transactional
    public TaskEntity deleteTask(Long taskId) {
        TaskEntity task = taskRepository
                .findById(taskId)
                .orElseThrow(() -> new NoTaskFoundException(taskId));
        task.setIsDeleted(true);
        return task;
    }

    @Transactional
    public TaskEntity assignCategoryToTask(
            Long taskId,
            Category category
    ) {
        TaskEntity taskEntity = taskRepository
                .findById(taskId)
                .orElseThrow(() -> new NoTaskFoundException(taskId));
        taskEntity.setCategory(category);
        return taskEntity;
    }


}
