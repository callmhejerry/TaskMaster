package com.jerressy.taskmaster.mappers;

import com.jerressy.taskmaster.dto.TaskDTO;
import com.jerressy.taskmaster.entity.TaskEntity;

public class TaskMappers {
    public static TaskEntity mapToEntity(TaskDTO taskDTO) {
        TaskEntity taskEntity = new TaskEntity();
        taskEntity.setTitle(taskDTO.title());
        taskEntity.setDescription(taskDTO.description());
        taskEntity.setCreatedAt(taskDTO.createdAt());
        taskEntity.setUpdatedAt(taskDTO.updatedAt());

        return taskEntity;
    }

    public static TaskDTO mapToDTO(TaskEntity taskEntity) {

        return new TaskDTO(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getStatus(),
                taskEntity.getPriority(),
                taskEntity.getCreatedAt(),
                taskEntity.getUpdatedAt(),
                taskEntity.getDueDate()
        );
    }
}
