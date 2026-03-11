package br.leetjourney.taskflowapi.dto.response;

import br.leetjourney.taskflowapi.domain.enums.TaskPriority;
import br.leetjourney.taskflowapi.domain.enums.TaskStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        ProjectSummaryResponse project,
        UserResponse assignedTo,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {

}