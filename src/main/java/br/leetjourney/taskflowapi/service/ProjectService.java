package br.leetjourney.taskflowapi.service;

import br.leetjourney.taskflowapi.domain.entity.Project;
import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.domain.enums.ProjectStatus;
import br.leetjourney.taskflowapi.domain.enums.TaskStatus;
import br.leetjourney.taskflowapi.exception.BusinessException;
import br.leetjourney.taskflowapi.exception.ResourceNotFoundException;
import br.leetjourney.taskflowapi.repository.ProjectRepository;
import br.leetjourney.taskflowapi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static br.leetjourney.taskflowapi.domain.enums.ProjectStatus.COMPLETED;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectService {


    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserService userService;


    public Page<Project> findAllByOwner(Long ownerId, ProjectStatus status,
                                        Pageable pageable) {

        return projectRepository.findByOwnerIdAndOptionalStatus(ownerId, status, pageable);

    }

    public Project findByIdAndOwner(Long id,Long ownerId){
        return projectRepository.findByIdAndOwnerId(id, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));
    }

    @Transactional
    public Project create(Project project, Long ownerId) {
        User owner = userService.findById(ownerId);
        project.setOwner(owner);
        return projectRepository.save(project);
    }

    @Transactional
    public Project update(Long id, Long ownerId, Project updatedData) {
        Project project = findByIdAndOwner(id, ownerId);

        project.setName(updatedData.getName());
        project.setDescription(updatedData.getDescription());
        project.setStatus(updatedData.getStatus());

        return projectRepository.save(project);
    }

    @Transactional
    public void delete(Long id, Long ownerId){
        Project project = findByIdAndOwner(id, ownerId);

        long activeTasks = taskRepository.countByProjectIdAndStatus(
                id, TaskStatus.IN_PROGRESS);

        if (activeTasks > 0) {
            throw new BusinessException(
                    "Cannot delete project with %d active task(s). "
                            .formatted(activeTasks) +
                            "Complete or cancel them first.");
        }

        projectRepository.delete(project);

    }

    @Transactional
    public Project updateStatus(Long id, Long ownerId, ProjectStatus newStatus) {
        Project project = findByIdAndOwner(id, ownerId);

        validateStatusTransition(project.getStatus(), newStatus);

        project.setStatus(newStatus);
        return projectRepository.save(project);
    }

    private void validateStatusTransition(ProjectStatus current,
                                          ProjectStatus next) {
        boolean invalid = switch (current) {
            case COMPLETED, CANCELLED ->
                    next != current;
            case PLANNING ->
                    next == COMPLETED;
            default -> false;
        };

        if (invalid) {
            throw new BusinessException(
                    "Invalid status transition: %s → %s"
                            .formatted(current, next));
        }
    }


}
