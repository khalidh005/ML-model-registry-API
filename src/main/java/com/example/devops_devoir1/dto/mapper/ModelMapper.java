package com.example.devops_devoir1.dto.mapper;

import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface ModelMapper {

    ModelMapper INSTANCE = Mappers.getMapper(ModelMapper.class);

    @Mapping(target = "owner", source = "User")
}
