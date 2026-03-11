package br.leetjourney.taskflowapi.controller;

import br.leetjourney.taskflowapi.domain.entity.Project;
import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;
import br.leetjourney.taskflowapi.dto.request.CreateProjectRequest;
import br.leetjourney.taskflowapi.dto.request.UpdateProjectRequest;
import br.leetjourney.taskflowapi.dto.request.UpdateProjectStatusRequest;
import br.leetjourney.taskflowapi.dto.response.ApiResponse;
import br.leetjourney.taskflowapi.dto.response.PageResponse;
import br.leetjourney.taskflowapi.dto.response.ProjectResponse;
import br.leetjourney.taskflowapi.dto.response.ProjectSummaryResponse;
import br.leetjourney.taskflowapi.mapper.ProjectMapper;
import br.leetjourney.taskflowapi.service.ProjectService;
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
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;
    private final ProjectMapper projectMapper;


    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ProjectSummaryResponse>>> listProjects(
            @RequestHeader("X-User-Id") Long currentUserId,
            @RequestParam(required = false) ProjectStatus status,
            @PageableDefault(size = 10, sort = "createdAt",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        Page<ProjectSummaryResponse> page = projectService
                .findAllByOwner(currentUserId, status, pageable)
                .map(projectMapper::toSummaryResponse);

        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(page)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponse>> getProject(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long id) {

        Project project = projectService.findByIdAndOwner(id, currentUserId);
        return ResponseEntity.ok(
                ApiResponse.ok(projectMapper.toResponse(project)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectResponse>> createProject(
            @RequestHeader("X-User-Id") Long currentUserId,
            @Valid @RequestBody CreateProjectRequest request) {

        Project project = projectMapper.toEntity(request);
        Project saved = projectService.create(project, currentUserId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(projectMapper.toResponse(saved)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponse>> updateProject(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long id,
            @Valid @RequestBody UpdateProjectRequest request) {

        Project updatedData = projectMapper.toEntity(request);
        Project saved = projectService.update(id, currentUserId, updatedData);

        return ResponseEntity.ok(ApiResponse.ok(
                "Project updated successfully",
                projectMapper.toResponse(saved)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<ProjectResponse>> updateProjectStatus(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long id,
            @Valid @RequestBody UpdateProjectStatusRequest request) {

        Project updated = projectService.updateStatus(
                id, currentUserId, request.status());

        return ResponseEntity.ok(ApiResponse.ok(
                "Project status updated successfully",
                projectMapper.toResponse(updated)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProject(
            @RequestHeader("X-User-Id") Long currentUserId,
            @PathVariable Long id) {

        projectService.delete(id, currentUserId);
        return ResponseEntity.ok(
                ApiResponse.noContent("Project deleted successfully"));
    }
}

