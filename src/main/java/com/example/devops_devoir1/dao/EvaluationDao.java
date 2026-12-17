package com.example.devops_devoir1.dao;

import com.example.devops_devoir1.model.Evaluation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvaluationDao extends JpaRepository<Evaluation, Integer> {

    Page<Evaluation> findByAuthorId(Integer authorId, Pageable pageable);

    Page<Evaluation> findByModelId(Integer modelId, Pageable pageable);
}
