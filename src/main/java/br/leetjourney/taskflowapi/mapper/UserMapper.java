package br.leetjourney.taskflowapi.mapper;

import br.leetjourney.taskflowapi.domain.entity.User;
import br.leetjourney.taskflowapi.dto.request.RegisterRequest;
import br.leetjourney.taskflowapi.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User Response);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "role", expression = "java(UserRole.ROLE_USER)")
    User toEntity(RegisterRequest request);
}
