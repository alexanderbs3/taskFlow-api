package br.leetjourney.taskflowapi.controller;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.dto.request.UpdateUserRequest;
import br.leetjourney.taskflowapi.dto.response.ApiResponse;
import br.leetjourney.taskflowapi.dto.response.UserResponse;
import br.leetjourney.taskflowapi.mapper.UserMapper;
import br.leetjourney.taskflowapi.service.UserService;
import br.leetjourney.taskflowapi.util.SecurityUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getProfile() {
        User user = userService.findById(br.leetjourney.taskflowapi.util.SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.ok(userMapper.toResponse(user)));
    }

    @PutMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> updateProfile(
            @Valid @RequestBody UpdateUserRequest request) {

        User updated = userService.update(
                SecurityUtils.getCurrentUserId(), request.name());

        return ResponseEntity.ok(ApiResponse.ok(
                "Profile updated successfully",
                userMapper.toResponse(updated)));
    }
}