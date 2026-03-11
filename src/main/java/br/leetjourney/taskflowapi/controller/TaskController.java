package br.leetjourney.taskflowapi.controller;

import br.leetjourney.taskflowapi.domain.entity.Task;
import br.leetjourney.taskflowapi.domain.enums.TaskPriority;
import br.leetjourney.taskflowapi.domain.enums.TaskStatus;
import br.leetjourney.taskflowapi.dto.request.CreateTaskRequest;
import br.leetjourney.taskflowapi.dto.request.UpdateTaskRequest;
import br.leetjourney.taskflowapi.dto.request.UpdateTaskStatusRequest;
import br.leetjourney.taskflowapi.dto.response.ApiResponse;
import br.leetjourney.taskflowapi.dto.response.PageResponse;
import br.leetjourney.taskflowapi.dto.response.TaskResponse;
import br.leetjourney.taskflowapi.mapper.TaskMapper;
import br.leetjourney.taskflowapi.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/projects/{projectId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<TaskResponse>>> listTasks(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long projectId,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) TaskPriority priority,
            @RequestParam(required = false) Long assignedToId,
            @PageableDefault(size = 20, sort = "createdAt",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        Page<TaskResponse> page = taskService
                .findAllByProject(projectId, currentUserId,
                        status, priority, assignedToId, pageable)
                .map(taskMapper::toResponse);

        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(page)));
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<ApiResponse<TaskResponse>> getTask(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long projectId,
            @PathVariable Long taskId) {

        Task task = taskService.findByIdAndProject(
                taskId, projectId, currentUserId);

        return ResponseEntity.ok(
                ApiResponse.ok(taskMapper.toResponse(task)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TaskResponse>> createTask(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long projectId,
            @Valid @RequestBody CreateTaskRequest request) {

        Task task = taskMapper.toEntity(request);
        Task saved = taskService.create(task, projectId, currentUserId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(taskMapper.toResponse(saved)));
    }
    @PutMapping("/{taskId}")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long projectId,
            @PathVariable Long taskId,
            @Valid @RequestBody UpdateTaskRequest request) {

        Task updatedData = taskMapper.toEntity(request);
        Task saved = taskService.update(
                taskId, projectId, currentUserId, updatedData);

        return ResponseEntity.ok(ApiResponse.ok(
                "Task updated successfully",
                taskMapper.toResponse(saved)));
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTaskStatus(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long projectId,
            @PathVariable Long taskId,
            @Valid @RequestBody UpdateTaskStatusRequest request) {

        Task updated = taskService.updateStatus(
                taskId, projectId, currentUserId, request.status());

        return ResponseEntity.ok(ApiResponse.ok(
                "Task status updated successfully",
                taskMapper.toResponse(updated)));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<ApiResponse<Void>> deleteTask(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long projectId,
            @PathVariable Long taskId) {

        taskService.delete(taskId, projectId, currentUserId);
        return ResponseEntity.ok(
                ApiResponse.noContent("Task deleted successfully"));
    }
}
