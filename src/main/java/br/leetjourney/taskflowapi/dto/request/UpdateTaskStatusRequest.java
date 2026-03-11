package br.leetjourney.taskflowapi.dto.request;

import br.leetjourney.taskflowapi.domain.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(
        @NotNull(message = "Status is required")
        TaskStatus status
) {
}
