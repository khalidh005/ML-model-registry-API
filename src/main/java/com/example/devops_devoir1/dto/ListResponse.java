package com.example.devops_devoir1.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

@Getter
@Setter
public class ListResponse<T> {

    private List<T> data;
    private long total;
    private int page;
    private int limit;

    public ListResponse(){

    }

    public ListResponse(List<T> data, long total, int page, int limit) {
        this.data = data;
        this.total = total;
        this.page = page;
        this.limit = limit;
    }

    public static <E, T> ListResponse<T> of(Page<E> p, int page, int limit, Function<E, T> mapper) {
        List<T> items = p.getContent().stream().map(mapper).toList();
        return new ListResponse<>(items, p.getTotalElements(), page, limit);
    }

}
