package com.jerressy.taskmaster.service;

import com.jerressy.taskmaster.dto.TaskRequestDTO;
import com.jerressy.taskmaster.entity.TaskEntity;
import com.jerressy.taskmaster.entity.TaskPriority;
import com.jerressy.taskmaster.entity.TaskStatus;
import com.jerressy.taskmaster.exceptions.NoTaskFoundException;
import com.jerressy.taskmaster.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void shouldCreateTask() {
        // Given
        TaskRequestDTO request = new TaskRequestDTO(
                "Test Task",
                "Description",
                LocalDate.now().plusDays(1),
                TaskPriority.MEDIUM
        );
        
        when(taskRepository.save(any(TaskEntity.class))).thenAnswer(invocation -> {
            TaskEntity task = invocation.getArgument(0);
            task.setId(1L);
            return task;
        });

        // When
        TaskEntity result = taskService.createTask(request);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo(request.title());
        assertThat(result.getPriority()).isEqualTo(request.priority());
        verify(taskRepository).save(any(TaskEntity.class));
    }

    @Test
    void shouldGetTaskById() {
        // Given
        Long taskId = 1L;
        TaskEntity task = new TaskEntity();
        task.setId(taskId);
        task.setTitle("Existing Task");
        
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // When
        TaskEntity result = taskService.getTaskById(taskId);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(taskId);
        assertThat(result.getTitle()).isEqualTo("Existing Task");
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        // Given
        Long taskId = 99L;
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> taskService.getTaskById(taskId))
                .isInstanceOf(NoTaskFoundException.class);
    }
}
