package br.leetjourney.taskflowapi.controller;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.dto.request.RegisterRequest;
import br.leetjourney.taskflowapi.dto.response.ApiResponse;
import br.leetjourney.taskflowapi.dto.response.AuthResponse;
import br.leetjourney.taskflowapi.mapper.UserMapper;
import br.leetjourney.taskflowapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserMapper userMapper;


    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {

        User user = userMapper.toEntity(request);
        User saved = userService.create(user);

        AuthResponse response = AuthResponse.of(
                "jwt-token-placeholder",
                userMapper.toResponse(saved));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(response));

    }
}
