package com.example.devops_devoir1.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EvaluationCreate {

    @NotBlank
    @Pattern(regexp = "accuracy|f1|auc|rmse|mae",
            message = "metric must be accuracy, f1, auc, rmse or mae")
    private String metric;

    @NotNull
    @PositiveOrZero
    private Double value;

    @NotBlank
    @Size(min = 2, max = 100)
    private String datasetName;

    @NotBlank
    @Size(min = 2, max = 500)
    private String comment;

    @NotBlank
    private String author;

    @NotBlank
    private String model;


    public EvaluationCreate() {
    }

    public EvaluationCreate(String metric, Double value, String datasetName,
                            String comment, String author, String model) {
        this.metric = metric;
        this.value = value;
        this.datasetName = datasetName;
        this.comment = comment;
        this.author = author;
        this.model = model;
    }


    @JsonIgnore
    @AssertTrue(message = "value must be between 0 and 1 for accuracy, f1 and auc")
    public boolean isValueInRange() {
        if (metric == null || value == null) {
            return true; // déjà signalé par les autres annotations
        }
        return switch (metric) {
            case "accuracy", "f1", "auc" -> value <= 1.0;
            default -> true;
        };
    }


    @Override
    public String toString() {
        return "EvaluationCreate{" +
                "metric='" + metric + '\'' +
                ", value=" + value +
                ", datasetName='" + datasetName + '\'' +
                ", comment='" + comment + '\'' +
                ", author='" + author + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}