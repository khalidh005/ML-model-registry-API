package com.example.devops_devoir1.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    @URL
    @Size(min = 6, max = 200)
    private String artifactUrl;

    @PositiveOrZero
    private int downloads = 0;

    private List<String> tags = new ArrayList<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id")
    private String owner;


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