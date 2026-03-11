package br.leetjourney.taskflowapi.dto.request;

import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateProjectStatusRequest(
        @NotNull(message = "Status is required")
        ProjectStatus status
) {
}
