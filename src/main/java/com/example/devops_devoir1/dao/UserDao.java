package com.example.devops_devoir1.dao;

import com.example.devops_devoir1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;


@Repository
public interface UserDao extends JpaRepository<User, UUID> {
    boolean existsByEmail(String email);

    <T> ScopedValue<T> findById(Integer id);
}