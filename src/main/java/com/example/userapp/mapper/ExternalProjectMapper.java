package com.example.userapp.mapper;

import com.example.userapp.controller.dto.request.ExternalProjectRequest;
import com.example.userapp.controller.dto.response.ExternalProjectResponse;
import com.example.userapp.model.ExternalProject;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ExternalProjectMapper {

    @Mapping(target = "user", ignore = true)
    ExternalProject toEntity(ExternalProjectRequest request);

    ExternalProjectResponse toResponse(ExternalProject entity);

    List<ExternalProjectResponse> toResponseList(List<ExternalProject> list);
}
