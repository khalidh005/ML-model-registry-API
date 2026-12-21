package com.example.devops_devoir1.dto.mapper;

import org.springframework.web.bind.annotation.Mapping;

public interface EvaluationMapper {

    EvaluationMapper INSTANCE = Mappers.getMapper(EvaluationMapper.class);

    @Mapping(target = "author", source = "User.id")
    @Mapping(target = "model", source = "model.id");

}
