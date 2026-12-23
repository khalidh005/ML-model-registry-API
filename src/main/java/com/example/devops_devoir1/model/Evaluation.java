package com.example.devops_devoir1.model;

import com.example.devops_devoir1.dto.EvaluationCreate;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String metric;
    @Column(name = "metric_value")
    private Double value;
    private String datasetName;
    private String comment;

    @ManyToOne(optional = false)
    @JoinColumn(name = "author_id")
    @JsonIgnoreProperties({"email", "organization", "dateOfBirth", "registerDate", "phone", "location"})
    private User author;

    private String model;

    @Column(updatable = false)
    private String publishDate;


    public Evaluation(EvaluationCreate evaluationCreate, User author) {
        this.metric = evaluationCreate.getMetric();
        this.value = evaluationCreate.getValue();
        this.datasetName = evaluationCreate.getDatasetName();
        this.comment = evaluationCreate.getComment();
        this.author = author;
        this.model = evaluationCreate.getModel();
    }

    @PrePersist
    public void generatePublishDate() {
        if (publishDate == null) {
            publishDate = Instant.now().toString();
        }
    }

    @Override
    public String toString() {
        return "Evaluation{" +
                "id='" + id + '\'' +
                ", metric='" + metric + '\'' +
                ", value=" + value +
                ", datasetName='" + datasetName + '\'' +
                ", comment='" + comment + '\'' +
                ", author=" + author +
                ", model='" + model + '\'' +
                ", publishDate='" + publishDate + '\'' +
                '}';
    }
}
