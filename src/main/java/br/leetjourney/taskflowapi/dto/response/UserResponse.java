package br.leetjourney.taskflowapi.dto.response;

import br.leetjourney.taskflowapi.domain.enums.UserRole;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        UserRole role,
        LocalDateTime createdAt
) {
}
