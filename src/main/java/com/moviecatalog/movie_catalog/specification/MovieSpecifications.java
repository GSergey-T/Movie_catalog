package com.moviecatalog.movie_catalog.specification;

import com.moviecatalog.movie_catalog.entity.Movie;
import org.springframework.data.jpa.domain.Specification;

public class MovieSpecifications {
    
    public static Specification<Movie> releaseYearGreaterThanOrEqual(Integer year) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("releaseYear"), year);
    }

    public static Specification<Movie> releaseYearLessThanOrEqual(Integer year) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("releaseYear"), year);
    }

    public static Specification<Movie> durationGreaterThanOrEqual(Integer durationMinutes) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("durationMinutes"), durationMinutes);
    }

    public static Specification<Movie> durationLessThanOrEqual(Integer durationMinutes) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("durationMinutes"), durationMinutes);
    }
}
