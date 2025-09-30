package com.ravensoftware.ministryofjustice.taskmanager.repositories;

import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {}
