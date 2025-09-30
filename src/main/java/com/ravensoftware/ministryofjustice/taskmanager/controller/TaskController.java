package com.ravensoftware.ministryofjustice.taskmanager.controller;

import com.ravensoftware.ministryofjustice.taskmanager.dto.TaskRequest;
import com.ravensoftware.ministryofjustice.taskmanager.dto.TaskStatusUpdateRequest;

import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import com.ravensoftware.ministryofjustice.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService taskService) {
        this.service = taskService;
    }

    /** Create a new task
     * @param req TaskRequest object containing task details
     * @return Created Task object with HTTP status 201 (Created)
     */
    @Operation(summary = "Create a new task")
    @PostMapping
    public ResponseEntity<Task> create(@Valid @RequestBody TaskRequest req) {
        Task task = Task.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .dueDateTime(req.getDueDateTime())
                .status(req.getStatus())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(task));
    }

    /** Get a task by its ID
     * @param id ID of the task to be retrieved
     * @return Task object if found with HTTP status 200 (OK)
     */
    @Operation(summary = "Get a task by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    /** Get all tasks
     * @return List of all Task objects with HTTP status 200 (OK)
     */
    @Operation(summary = "Get all tasks")
    @GetMapping
    public ResponseEntity<List<Task>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    /** Update the status of a task
     * @param id ID of the task to be updated
     * @param req TaskStatusUpdateRequest object containing new status
     * @return Updated Task object with HTTP status 200 (OK)
     */
    @Operation(summary = "Update task status")
    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long id, @Valid @RequestBody TaskStatusUpdateRequest req) {
        return ResponseEntity.ok(service.updateStatus(id, req.getStatus()));
    }

    /** Delete a task by its ID
     * @param id ID of the task to be deleted
     * @return HTTP status 204 (No Content) if deletion is successful
     */
    @Operation(summary = "Delete a task")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
