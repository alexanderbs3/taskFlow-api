package br.leetjourney.taskflowapi.dto.response;

import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;

import java.time.LocalDateTime;

public record ProjectResponse(
        Long id,
        String name,
        String description,
        ProjectStatus status,
        UserResponse owner,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}