package com.jerressy.taskmaster.repository;

import com.jerressy.taskmaster.entity.TaskEntity;
import com.jerressy.taskmaster.entity.TaskPriority;
import com.jerressy.taskmaster.entity.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void shouldSaveAndFindTask() {
        // Given
        TaskEntity task = new TaskEntity();
        task.setTitle("Test Task");
        task.setDescription("Test Description");
        task.setPriority(TaskPriority.HIGH); // Assuming HIGH exists
        task.setDueDate(LocalDate.now().plusDays(1));
        task.setStatus(TaskStatus.PENDING);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        task.setIsDeleted(false);

        // When
        TaskEntity savedTask = taskRepository.save(task);

        // Then
        assertThat(savedTask.getId()).isNotNull();
        
        Optional<TaskEntity> foundTask = taskRepository.findById(savedTask.getId());
        assertThat(foundTask).isPresent();
        assertThat(foundTask.get().getTitle()).isEqualTo("Test Task");
    }
}
