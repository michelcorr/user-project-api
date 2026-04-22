package com.example.userapp.mapper;
import com.example.userapp.controller.dto.request.CreateUserRequest;
import com.example.userapp.controller.dto.request.UpdateUserRequest;
import com.example.userapp.controller.dto.response.UserResponse;
import com.example.userapp.model.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = ExternalProjectMapper.class)
public interface UserMapper {

    User toEntity(CreateUserRequest request);

    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromRequest(UpdateUserRequest request,
                               @MappingTarget User user);
}
