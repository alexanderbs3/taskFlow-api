package br.leetjourney.taskflowapi.service;

import br.leetjourney.taskflowapi.domain.entity.Project;
import br.leetjourney.taskflowapi.domain.entity.Task;
import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;
import br.leetjourney.taskflowapi.domain.enums.TaskPriority;
import br.leetjourney.taskflowapi.domain.enums.TaskStatus;
import br.leetjourney.taskflowapi.exception.BusinessException;
import br.leetjourney.taskflowapi.exception.ResourceNotFoundException;
import br.leetjourney.taskflowapi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static br.leetjourney.taskflowapi.domain.enums.TaskStatus.DONE;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectService projectService;
    private final UserService userService;

    public Page<Task> findAllByProject(Long projectId,
                                       Long ownerId,
                                       TaskStatus status,
                                       TaskPriority priority,
                                       Long assignedToId,
                                       Pageable pageable) {
        projectService.findByIdAndOwner(projectId, ownerId);

        return taskRepository.findByProjectIdWithFilters(
                projectId, status, priority, assignedToId, pageable);
    }

    public Task findByIdAndProject(Long taskId,
                                   Long projectId,
                                   Long ownerId) {
        projectService.findByIdAndOwner(projectId, ownerId);

        return taskRepository.findByIdAndProjectId(taskId, projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", taskId));
    }

    @Transactional
    public Task create(Task task, Long projectId, Long ownerId) {
        Project project = projectService.findByIdAndOwner(projectId, ownerId);

        if (project.getStatus() == ProjectStatus.COMPLETED
                || project.getStatus() == ProjectStatus.CANCELLED) {
            throw new BusinessException(
                    "Cannot add tasks to a project with status: "
                            + project.getStatus());
        }

        if (task.getAssignedTo() != null) {
            User assignedUser = userService.findById(
                    task.getAssignedTo().getId());
            task.setAssignedTo(assignedUser);
        }

        task.setProject(project);
        return taskRepository.save(task);
    }

    @Transactional
    public Task update(Long taskId, Long projectId,
                       Long ownerId, Task updatedData) {
        Task task = findByIdAndProject(taskId, projectId, ownerId);

        task.setTitle(updatedData.getTitle());
        task.setDescription(updatedData.getDescription());
        task.setPriority(updatedData.getPriority());
        task.setDueDate(updatedData.getDueDate());

        if (updatedData.getAssignedTo() != null) {
            User assignedUser = userService.findById(
                    updatedData.getAssignedTo().getId());
            task.setAssignedTo(assignedUser);
        } else {
            task.setAssignedTo(null);
        }

        return taskRepository.save(task);
    }

    @Transactional
    public Task updateStatus(Long taskId, Long projectId,
                             Long ownerId, TaskStatus newStatus) {
        Task task = findByIdAndProject(taskId, projectId, ownerId);

        validateTaskStatusTransition(task.getStatus(), newStatus);

        task.setStatus(newStatus);
        return taskRepository.save(task);
    }

    @Transactional
    public void delete(Long taskId, Long projectId, Long ownerId) {
        Task task = findByIdAndProject(taskId, projectId, ownerId);
        taskRepository.delete(task);
    }

    private void validateTaskStatusTransition(TaskStatus current,
                                              TaskStatus next) {
        boolean invalid = switch (current) {
            case DONE, CANCELLED -> next != current;
            case TODO -> next == DONE;
            default -> false;
        };

        if (invalid) {
            throw new BusinessException(
                    "Invalid task status transition: %s → %s"
                            .formatted(current, next));
        }
    }

}
