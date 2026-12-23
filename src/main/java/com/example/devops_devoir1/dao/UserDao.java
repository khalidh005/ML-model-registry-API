package com.example.devops_devoir1.dao;

import com.example.devops_devoir1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao extends JpaRepository<User, String> {

    boolean existsByEmail(String email);
}
