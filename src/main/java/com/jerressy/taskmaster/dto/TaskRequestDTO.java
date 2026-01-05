package com.jerressy.taskmaster.dto;

import com.jerressy.taskmaster.entity.TaskPriority;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskRequestDTO(
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority
) { }
