package com.example.devops_devoir1.model;

import com.example.devops_devoir1.dto.ModelCreate;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Model {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 6, max = 1000)
    private String description;

    private String framework;
    private String version;

    @URL
    @Size(min = 6, max = 200)
    private String artifactUrl;

    private int downloads = 0;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> tags = new ArrayList<>();

    @Column(updatable = false)
    private String publishDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id")
    @JsonIgnoreProperties({"email", "organization", "dateOfBirth", "registerDate", "phone", "location"})
    private User owner;


    public Model(ModelCreate modelCreate, User owner) {
        this.name = modelCreate.getName();
        this.description = modelCreate.getDescription();
        this.framework = modelCreate.getFramework();
        this.version = modelCreate.getVersion();
        this.artifactUrl = modelCreate.getArtifactUrl();
        this.tags = modelCreate.getTags() == null ? new ArrayList<>() : new ArrayList<>(modelCreate.getTags());
        this.owner = owner;
    }

    @PrePersist
    public void generatePublishDate() {
        if (publishDate == null) {
            publishDate = Instant.now().toString();
        }
    }

    @Override
    public String toString() {
        return "Model{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description=" + description +
                ", framework='" + framework + '\'' +
                ", version='" + version + '\'' +
                ", artifactUrl=" + artifactUrl +
                ", downloads='" + downloads + '\'' +
                ", publishDate='" + publishDate + '\'' +
                ", owner='" + owner + '\'' +
                '}';
    }


}
