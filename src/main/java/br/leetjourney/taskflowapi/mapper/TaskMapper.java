package br.leetjourney.taskflowapi.mapper;

import br.leetjourney.taskflowapi.domain.entity.Task;
import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.dto.request.CreateTaskRequest;
import br.leetjourney.taskflowapi.dto.request.UpdateTaskRequest;
import br.leetjourney.taskflowapi.dto.response.TaskResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class, ProjectMapper.class})
public interface TaskMapper {

    TaskResponse toResponse(Task task);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "priority",
            expression = "java(request.priority() != null ? request.priority() : br.leetjourney.taskflowapi.domain.enums.TaskPriority.MEDIUM)")
    @Mapping(target = "assignedTo",
            expression = "java(mapAssignedTo(request.assignedToId()))")
    Task toEntity(CreateTaskRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "priority",
            expression = "java(request.priority() != null ? request.priority() : br.leetjourney.taskflowapi.domain.enums.TaskPriority.MEDIUM)")
    @Mapping(target = "assignedTo",
            expression = "java(mapAssignedTo(request.assignedToId()))")
    Task toEntity(UpdateTaskRequest request);

    default User mapAssignedTo(Long assignedToId) {
        if (assignedToId == null) return null;
        User user = new User();
        user.setId(assignedToId);
        return user;
    }
}