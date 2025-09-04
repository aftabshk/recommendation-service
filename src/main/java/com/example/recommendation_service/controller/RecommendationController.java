package com.example.recommendation_service.controller;

import com.example.recommendation_service.dto.MovieDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RecommendationController {

    @GetMapping("/recommendations")
    public List<MovieDto> recommendations() {
        MovieDto bulletTrain = MovieDto.builder()
                .name("Bullet Train")
                .genres(List.of("Action", "Comedy"))
                .duration(150)
                .build();
        MovieDto f1 = MovieDto.builder()
                .name("F1: The Movie")
                .genres(List.of("Car Action", "Drama"))
                .duration(150)
                .build();
        return List.of(bulletTrain, f1);
    }
}
