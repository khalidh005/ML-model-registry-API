package com.example.devops_devoir1.dto;

import com.example.devops_devoir1.model.Model;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.catalina.User;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ModelPreview {

    private String id;
    private String name;
    private String description; // aperçu : 50 caractères max
    private String framework;
    private String version;
    private int downloads;
    private List<String> tags = new ArrayList<>();
    private String publishDate;
    private User owner;

    public ModelPreview(String id, String name, String description, String framework,
                        String version, int downloads, List<String> tags,
                        String publishDate, User owner) {
        this.id = id;
        this.name = name;
        setDescription(description);
        this.framework = framework;
        this.version = version;
        this.downloads = downloads;
        this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags);
        this.publishDate = publishDate;
        this.owner = owner;
    }

    public static ModelPreview from(Model m) {
        User owner = new User(m.getOwner().getId(), m.getOwner().getUsername());
        return new ModelPreview(m.getId(), m.getName(), m.getDescription(),
                m.getFramework(), m.getVersion(), m.getDownloads(), m.getTags(),
                m.getPublishDate(), owner);
    }

    public void setDescription(String description) {
        this.description = description != null && description.length() > 50
                ? description.substring(0, 50)
                : description;
    }
}