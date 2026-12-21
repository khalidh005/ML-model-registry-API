package com.example.devops_devoir1.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ModelPreview {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 6, max = 50)
    private String description;

    private String framework;
    private String version;
    private int downloads = 0;
    private List<String> tags = new ArrayList<>();
    private String publishDate;
    private UserPreview owner;


    public ModelPreview(String name, String description, String framework, String version,
                        int downloads, List<String> tags, String publishDate, UserPreview owner) {
        this.name = name;
        this.description = description;
        this.framework = framework;
        this.version = version;
        this.downloads = downloads;
        this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags);
        this.publishDate = publishDate;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Model{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description=" + description +
                ", framework='" + framework + '\'' +
                ", version='" + version + '\'' +
                ", downloads='" + downloads + '\'' +
                ", publishDate='" + publishDate + '\'' +
                ", owner='" + owner + '\'' +
                '}';
    }
}