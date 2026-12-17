package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.dto.*;
import com.example.devops_devoir1.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@Validated
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public ListResponse<UserPreview> list(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return service.findAll(page, limit);
    }

    @GetMapping("/{id}")
    public UserFull get(@PathVariable UUID id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserFull create(@Valid @RequestBody UserCreate body) {
        return service.create(body);
    }

    @PatchMapping("/{id}")
    public UserFull update(@PathVariable UUID id, @Valid @RequestBody UserUpdate body) {
        return service.update(id, body);
    }

    @DeleteMapping("/{id}")
    public Map<String, UUID> delete(@PathVariable UUID id) {
        return Map.of("id", service.delete(id));
    }
}
