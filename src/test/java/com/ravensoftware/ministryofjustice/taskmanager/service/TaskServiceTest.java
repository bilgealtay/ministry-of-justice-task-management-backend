package com.ravensoftware.ministryofjustice.taskmanager.service;

import com.ravensoftware.ministryofjustice.taskmanager.exceptions.ResourceNotFoundException;
import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import com.ravensoftware.ministryofjustice.taskmanager.repositories.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService underTest;

    private Task sampleTask;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        sampleTask = Task.builder()
                .id(1L)
                .title("Sample Task")
                .description("This is a sample task")
                .status(Task.Status.PENDING)
                .dueDateTime(LocalDateTime.now())
                .build();
    }

    @Test
    void create_shouldSaveTask() {
        when(repository.save(any(Task.class))).thenReturn(sampleTask);
        Task createdTask = underTest.create(sampleTask);
        assertEquals(sampleTask, createdTask);
        verify(repository).save(sampleTask);
    }

    @Test
    void getById_shouldReturnTask() {
        when(repository.findById(1L)).thenReturn(Optional.ofNullable(sampleTask));
        Task foundTask = underTest.getById(1L);
        assertEquals(sampleTask, foundTask);
        verify(repository).findById(1L);
    }

    @Test
    void getAll_shouldThrowExceptionWhenNotFound() {
        when(repository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> underTest.getById(2L));
    }

    @Test
    void getAll_shouldReturnAllTasks() {
        when(repository.findAll()).thenReturn(List.of(sampleTask));
        List<Task> tasks = underTest.getAll();
        assertEquals(1, tasks.size());
        assertEquals(sampleTask, tasks.getFirst());
        verify(repository).findAll();
    }

    @Test
    void updateStatus_shouldUpdateTaskStatus() {
        when(repository.findById(1L)).thenReturn(Optional.ofNullable(sampleTask));
        when(repository.save(any(Task.class))).thenReturn(sampleTask);
        Task updatedTask = underTest.updateStatus(1L, Task.Status.COMPLETED);
        assertEquals(Task.Status.COMPLETED, updatedTask.getStatus());
        verify(repository).findById(1L);
        verify(repository).save(sampleTask);
    }

    @Test
    void delete_shouldDeleteTask() {
        when(repository.existsById(1L)).thenReturn(true);
        underTest.delete(1L);
        verify(repository).existsById(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowExceptionWhenNotFound() {
        when(repository.existsById(2L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> underTest.delete(2L));
        verify(repository).existsById(2L);
    }
}
