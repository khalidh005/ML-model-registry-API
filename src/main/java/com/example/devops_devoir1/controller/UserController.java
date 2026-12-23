package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.dto.ListPreview;
import com.example.devops_devoir1.dto.UserPreview;
import com.example.devops_devoir1.dto.mapper.UserMapper;
import com.example.devops_devoir1.model.User;
import com.example.devops_devoir1.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ListPreview<UserPreview> getAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(userService.getAll(page, limit).map(UserMapper::toPreview));
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id) {
        return userService.getUserById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    @PatchMapping("/{id}")
    public User updateUser(@PathVariable String id, @Valid @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id) {
        return userService.deleteUser(id);
    }
}
