package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.dto.ListPreview;
import com.example.devops_devoir1.dto.ModelCreate;
import com.example.devops_devoir1.dto.ModelPreview;
import com.example.devops_devoir1.dto.mapper.ModelMapper;
import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.service.ModelService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class ModelController {

    @Autowired
    private ModelService modelService;

    @GetMapping("/models")
    public ListPreview<ModelPreview> getAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(modelService.getAll(page, limit).map(ModelMapper::toPreview));
    }

    @GetMapping("/users/{id}/models")
    public ListPreview<ModelPreview> getModelByOwnerId(
            @PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(modelService.getModelByOwnerId(id, page, limit).map(ModelMapper::toPreview));
    }

    @GetMapping("/tags/{tag}/models")
    public ListPreview<ModelPreview> getModelByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(modelService.getModelByTag(tag, page, limit).map(ModelMapper::toPreview));
    }

    @GetMapping("/tags")
    public ListPreview<String> getTags(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(modelService.getTags(page, limit));
    }

    @GetMapping("/models/{id}")
    public Model getModelById(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id) {
        return modelService.getModelById(id);
    }

    @PostMapping("/models")
    @ResponseStatus(HttpStatus.CREATED)
    public Model createModel(@Valid @RequestBody ModelCreate model) {
        return modelService.createModel(model);
    }

    @PatchMapping("/models/{id}")
    public Model updateModel(@PathVariable String id, @Valid @RequestBody ModelCreate model) {
        return modelService.updateModel(id, model);
    }

    @DeleteMapping("/models/{id}")
    public String deleteModel(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id) {
        return modelService.deleteModel(id);
    }
}
