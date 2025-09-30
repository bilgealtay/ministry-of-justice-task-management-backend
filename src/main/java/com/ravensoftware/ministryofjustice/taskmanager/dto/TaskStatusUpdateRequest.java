package com.ravensoftware.ministryofjustice.taskmanager.dto;

import com.ravensoftware.ministryofjustice.taskmanager.models.Task.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskStatusUpdateRequest {
    @NotNull
    private Status status;
}
