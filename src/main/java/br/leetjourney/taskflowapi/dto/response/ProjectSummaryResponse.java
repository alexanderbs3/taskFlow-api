package br.leetjourney.taskflowapi.dto.response;

import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;

import java.time.LocalDateTime;

public record ProjectSummaryResponse(
        Long id,
        String name,
        ProjectStatus status,
        LocalDateTime createdAt
) {}