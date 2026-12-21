package com.example.devops_devoir1.dao;

import com.example.devops_devoir1.model.Model;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelDao extends JpaRepository<Model, Integer> {

    Page<Model> findByTagsContaining(String tag, Pageable pageable);

    Page<Model> findByOwnerId(String owner_id, Pageable pageable);
}