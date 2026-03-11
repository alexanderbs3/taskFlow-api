package br.leetjourney.taskflowapi.mapper;

import br.leetjourney.taskflowapi.domain.entity.Project;
import br.leetjourney.taskflowapi.dto.request.CreateProjectRequest;
import br.leetjourney.taskflowapi.dto.request.UpdateProjectRequest;
import br.leetjourney.taskflowapi.dto.response.ProjectResponse;
import br.leetjourney.taskflowapi.dto.response.ProjectSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface ProjectMapper {

    ProjectResponse toResponse(Project project);

    ProjectSummaryResponse toSummaryResponse(Project project);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Project toEntity(CreateProjectRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Project toEntity(UpdateProjectRequest request);
}
