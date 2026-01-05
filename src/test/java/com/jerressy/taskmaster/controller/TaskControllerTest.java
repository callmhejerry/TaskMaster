package com.jerressy.taskmaster.controller;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.jerressy.taskmaster.dto.TaskRequestDTO;
import com.jerressy.taskmaster.entity.TaskEntity;
import com.jerressy.taskmaster.entity.TaskPriority;
import com.jerressy.taskmaster.entity.TaskStatus;
import com.jerressy.taskmaster.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@AutoConfigureMockMvc
@SpringBootTest
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void shouldGetTaskById() throws Exception {
        // Given
        Long taskId = 1L;

        // When & Then
        mockMvc.perform(get("/api/v1/tasks/{id}", taskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(taskId))
                .andExpect(jsonPath("$.title").value
                        ("New Task"));
    }

    @Test
    void shouldCreateTask() throws Exception {
        // Given
        TaskRequestDTO request = new TaskRequestDTO(
                "New Task",
                "Description",
                LocalDate.now().plusDays(1),
                TaskPriority.LOW
        );

        // When & Then
        mockMvc.perform(post("/api/v1/tasks")
                        .contentType(MediaType
                                .APPLICATION_JSON)
                        .content(objectMapper
                                .writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value
                        ("New" +
                                " Task"))
                .andExpect(jsonPath("$.priority").value(
                        "LOW"));
    }

    @Test
    public void shouldFailWhenTaskIdIsNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/tasks/2"))
                .andExpect(status().is(404))
                .andExpect(jsonPath("$.errorCode").value(404))
                .andExpect(jsonPath("$.errorMessage").value(
                        "No task with id 2 found"));
    }


}


