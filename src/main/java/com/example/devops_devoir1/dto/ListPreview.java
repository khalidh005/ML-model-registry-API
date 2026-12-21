package com.example.devops_devoir1.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Page;

@Getter
@AllArgsConstructor
public class ListPreview<T> {
    private List<T> data;
    private long total;
    private int page;
    private int limit;

    public static <T> ListPreview<T> of(Page<T> p) {
        return new ListPreview<>(p.getContent(), p.getTotalElements(), p.getNumber(), p.getSize());
    }
}
