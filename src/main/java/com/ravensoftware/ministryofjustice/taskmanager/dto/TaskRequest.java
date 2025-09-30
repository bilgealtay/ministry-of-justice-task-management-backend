package com.ravensoftware.ministryofjustice.taskmanager.dto;

import com.ravensoftware.ministryofjustice.taskmanager.models.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {
    @NotBlank
    private String title;

    private String description;
    @NotNull
    private LocalDateTime dueDateTime;
    @NotNull
    private Task.Status status;
}
