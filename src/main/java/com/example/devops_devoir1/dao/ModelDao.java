package com.example.devops_devoir1.dao;

import com.example.devops_devoir1.model.Model;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ModelDao extends JpaRepository<Model, String> {

    Page<Model> findByTagsContaining(String tag, Pageable pageable);

    Page<Model> findByOwnerId(String ownerId, Pageable pageable);

    @Query(value = "select distinct t from Model m join m.tags t order by t",
            countQuery = "select count(distinct t) from Model m join m.tags t")
    Page<String> findAllTags(Pageable pageable);
}
