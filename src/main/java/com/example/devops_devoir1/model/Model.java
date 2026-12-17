package com.example.devops_devoir1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class Model {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotBlank
    @Size(min = 3, max = 50)
    @Column(length = 50, nullable = false)
    private String name;

    @NotBlank
    @Size(min = 6, max = 1000)
    @Column(length = 1000, nullable = false) // 255 par défaut, trop court
    private String description;

    private String framework;
    private String version;

    @NotBlank
    @URL
    @Size(min = 6, max = 200)
    @Column(length = 200, nullable = false)
    private String artifactUrl;

    private int downloads = 0;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> tags = new ArrayList<>();

    @Column(updatable = false)
    private String publishDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id")
    private User owner;

    public Model() {}

    public Model(String id, String name, String description, String framework, String version, String artifactUrl, int downloads, List<String> tags, String publishDate, User owner) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.framework = framework;
        this.version = version;
        this.artifactUrl = artifactUrl;
        this.downloads = downloads;
        this.tags = tags;
        this.publishDate = publishDate;
        this.owner = owner;
    }

    public Model(String name, String description, String framework, String version,
                 String artifactUrl, List<String> tags, User owner) {
        this.name = name;
        this.description = description;
        this.framework = framework;
        this.version = version;
        this.artifactUrl = artifactUrl;
        this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags);
        this.owner = owner;
    }

    @PrePersist
    public void generatePublishDate() {
        if (publishDate == null) {
            publishDate = Instant.now().toString();
        }
    }


}