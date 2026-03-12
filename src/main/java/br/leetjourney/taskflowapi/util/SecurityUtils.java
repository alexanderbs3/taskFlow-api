package br.leetjourney.taskflowapi.util;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.exception.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.exception.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public final class SecurityUtils {

    private SecurityUtils() {}

    public static User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof User user)) {
            throw new UnauthorizedException("User not authenticated");
        }

        return user;
    }

    public static Long getCurrentUserId() {
        return getCurrentUser().getId();
    }
}