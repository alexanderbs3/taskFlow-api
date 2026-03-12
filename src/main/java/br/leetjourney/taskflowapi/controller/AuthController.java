package br.leetjourney.taskflowapi.controller;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.dto.request.LoginRequest;
import br.leetjourney.taskflowapi.dto.request.RegisterRequest;
import br.leetjourney.taskflowapi.dto.response.ApiResponse;
import br.leetjourney.taskflowapi.dto.response.AuthResponse;
import br.leetjourney.taskflowapi.mapper.UserMapper;
import br.leetjourney.taskflowapi.service.AuthService;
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

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        AuthResponse response = authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(response));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
