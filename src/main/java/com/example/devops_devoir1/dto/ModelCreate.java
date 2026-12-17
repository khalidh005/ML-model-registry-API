package com.example.devops_devoir1.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ModelCreate {

    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 6, max = 1000)
    private String description;

    @Pattern(regexp = "pytorch|tensorflow|sklearn|xgboost|other",
            message = "framework must be pytorch, tensorflow, sklearn, xgboost or other")
    private String framework;

    @Pattern(regexp = "\\d+\\.\\d+\\.\\d+",
            message = "version must look like 1.0.0")
    private String version;

    @Size(min = 6, max = 200)
    @URL
    private String artifactUrl;

    @PositiveOrZero
    private int downloads = 0;

    private List<String> tags = new ArrayList<>();

    private String owner;

    public ModelCreate() {
    }

    public ModelCreate(String name, String description, String framework, String version,
                       String artifactUrl, int downloads, List<String> tags, String owner) {
        this.name = name;
        this.description = description;
        this.framework = framework;
        this.version = version;
        this.artifactUrl = artifactUrl;
        this.downloads = downloads;
        setTags(tags);
        this.owner = owner;
    }

    public void setTags(List<String> tags) {
        this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags);
    }

    @Override
    public String toString() {
        return "ModelCreate{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", framework='" + framework + '\'' +
                ", version='" + version + '\'' +
                ", artifactUrl='" + artifactUrl + '\'' +
                ", downloads=" + downloads +
                ", tags=" + tags +
                ", owner='" + owner + '\'' +
                '}';
    }
}