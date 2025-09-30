package com.ravensoftware.ministryofjustice.taskmanager.repositories;

import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    // Add test methods here to test TaskRepository functionalities
    @Test
    void testSaveAndFindById() {
        Task task = Task.builder()
                .title("Test Task")
                .description("This is a test task")
                .status(Task.Status.PENDING)
                .dueDateTime(LocalDateTime.now())
                .build();

        Task savedTask = taskRepository.save(task);
        assertThat(savedTask.getId()).isNotNull();

        Task foundTask = taskRepository.findById(savedTask.getId()).orElse(null);
        assertThat(foundTask).isNotNull();
        assertThat(foundTask.getTitle()).isEqualTo("Test Task");
    }
}
