package com.example.devops_devoir1.dto.mapper;

import com.example.devops_devoir1.dto.ModelPreview;
import com.example.devops_devoir1.model.Model;

public interface ModelMapper {

    static ModelPreview toPreview(Model m) {
        String description = m.getDescription();
        if (description != null && description.length() > 50) {
            description = description.substring(0, 50);
        }
        return new ModelPreview(m.getId(), m.getName(), description, m.getFramework(), m.getVersion(),
                m.getDownloads(), m.getTags(), m.getPublishDate(), UserMapper.toPreview(m.getOwner()));
    }
}
