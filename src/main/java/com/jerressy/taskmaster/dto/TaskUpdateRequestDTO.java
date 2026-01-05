package com.jerressy.taskmaster.dto;

import com.jerressy.taskmaster.entity.TaskStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TaskUpdateRequestDTO {
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate dueDate;
}
