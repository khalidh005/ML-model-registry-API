package com.example.devops_devoir1.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EvaluationCreate {

    @Pattern(regexp = "accuracy|f1|auc|rmse|mae",
            message = "metric must be accuracy, f1, auc, rmse or mae")
    private String metric;

    @PositiveOrZero
    private Double value;

    @Size(min = 2, max = 100)
    private String datasetName;

    @Size(min = 2, max = 500)
    private String comment;

    private String author;

    private String model;


    @Override
    public String toString() {
        return "EvaluationCreate{" +
                "metric='" + metric + '\'' +
                ", value=" + value +
                ", datasetName='" + datasetName + '\'' +
                ", comment='" + comment + '\'' +
                ", author id='" + author + '\'' +
                ", model id='" + model + '\'' +
                '}';
    }
}
