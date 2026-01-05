package com.jerressy.taskmaster.dto;


import com.jerressy.taskmaster.entity.TaskPriority;
import com.jerressy.taskmaster.entity.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskDTO(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDate dueDate
) {
}
