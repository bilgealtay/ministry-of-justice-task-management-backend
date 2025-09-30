package com.ravensoftware.ministryofjustice.taskmanager.service;

import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import com.ravensoftware.ministryofjustice.taskmanager.repositories.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ravensoftware.ministryofjustice.taskmanager.exceptions.ResourceNotFoundException;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository taskRepository) {
        this.repository = taskRepository;
    }

    /** Create a new task
     * @param task Task object to be created
     * @return Created Task object
     */
    public Task create(Task task) {
        return repository.save(task);
    }

    /** Get a task by its ID
     * @param id ID of the task to be retrieved
     * @return Task object if found
     * @throws ResourceNotFoundException if task with given ID does not exist
     */
    public Task getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));
    }

    /** Get all tasks
     * @return List of all Task objects
     */
    public List<Task> getAll() {
        return repository.findAll();
    }

    /** Update the status of a task
     * @param id ID of the task to be updated
     * @param status New status to be set
     * @return Updated Task object
     * @throws ResourceNotFoundException if task with given ID does not exist
     */
    @Transactional
    public Task updateStatus(Long id, Task.Status status) {
        Task task = getById(id);
        task.setStatus(status);
        return repository.save(task);
    }

    /** Delete a task by its ID
     * @param id ID of the task to be deleted
     * @throws ResourceNotFoundException if task with given ID does not exist
     */
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found.");
        }
        repository.deleteById(id);
    }
}
