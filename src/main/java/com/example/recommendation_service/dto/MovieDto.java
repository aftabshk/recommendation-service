package com.example.recommendation_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class MovieDto {

    private String name;
    private Integer duration;
    private List<String> genres;
}
