package com.ravensoftware.ministryofjustice.taskmanager.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ravensoftware.ministryofjustice.taskmanager.dto.TaskRequest;
import com.ravensoftware.ministryofjustice.taskmanager.dto.TaskStatusUpdateRequest;
import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import com.ravensoftware.ministryofjustice.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create_shouldReturnCreatedTask() throws Exception {
        TaskRequest req = new TaskRequest("Title", "Description", LocalDateTime.now(), Task.Status.PENDING);
        Task task = Task.builder().id(1L).title("Title").description("Desc").dueDateTime(req.getDueDateTime()).status(Task.Status.PENDING).build();

        when(service.create(any(Task.class))).thenReturn(task);

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Title"));
    }

    @Test
    void getById_shouldReturnTask() throws Exception {
        Task task = Task.builder().id(1L).title("Title").description("Desc").dueDateTime(LocalDateTime.now()).status(Task.Status.PENDING).build();

        when(service.getById(1L)).thenReturn(task);

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Title"));
    }

    @Test
    void getAll_shouldReturnListOfTasks() throws Exception {
        Task task1 = Task.builder().id(1L).title("Title1").description("Desc1").dueDateTime(LocalDateTime.now()).status(Task.Status.PENDING).build();
        Task task2 = Task.builder().id(2L).title("Title2").description("Desc2").dueDateTime(LocalDateTime.now()).status(Task.Status.COMPLETED).build();

        when(service.getAll()).thenReturn(List.of(task1, task2));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void updateStatus_shouldReturnUpdatedTask() throws Exception {
        TaskStatusUpdateRequest req = new TaskStatusUpdateRequest(Task.Status.COMPLETED);
        Task updatedTask = Task.builder().id(1L).title("Title").description("Desc").dueDateTime(LocalDateTime.now()).status(Task.Status.COMPLETED).build();

        when(service.updateStatus(eq(1L), eq(Task.Status.COMPLETED))).thenReturn(updatedTask);

        mockMvc.perform(patch("/api/tasks/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {
        Mockito.doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isNoContent());
    }
}
