package com.moviecatalog.movie_catalog.repository.custom;

import com.moviecatalog.movie_catalog.dto.MovieDTO;
import com.moviecatalog.movie_catalog.entity.Movie;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface MovieRepositoryCustom {
    
    List<MovieDTO> search(Specification<Movie> specification);
}
