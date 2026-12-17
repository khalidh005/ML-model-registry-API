package com.example.devops_devoir1.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Entity
@Getter
@Setter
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
    private User author;

    private String model;

    @Column(updatable = false)
    private String publishDate;

    public Evaluation() {}

    public Evaluation(String id,  String metric, double value, String datasetName, String comment, User author, String model, String publishDate) {
        this.id = id;
        this.metric = metric;
        this.value = value;
        this.datasetName = datasetName;
        this.comment = comment;
        this.author = author;
        this.model = model;
        this.publishDate = publishDate;
    }

    public Evaluation(String metric, double value, String datasetName,
                      String comment, User author, String model) {
        this.metric = metric;
        this.value = value;
        this.datasetName = datasetName;
        this.comment = comment;
        this.author = author;
        this.model = model;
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