package com.moviecatalog.movie_catalog.repository.custom;

import com.moviecatalog.movie_catalog.dto.MovieDTO;
import com.moviecatalog.movie_catalog.entity.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MovieRepositoryCustomImpl implements MovieRepositoryCustom {

    EntityManager entityManager;

    public MovieRepositoryCustomImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<MovieDTO> search(Specification<Movie> specification) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();

        CriteriaQuery<MovieDTO> query = criteriaBuilder.createQuery(MovieDTO.class);

        Root<Movie> root = query.from(Movie.class);

        Predicate predicate = specification.toPredicate(root, query, criteriaBuilder);

        query.select(criteriaBuilder.construct(
                MovieDTO.class,
                root.get("id"),
                root.get("title"),
                root.get("description"),
                root.get("releaseYear"),
                root.get("durationMinutes"),
                root.get("ageRating"),
                root.get("status"),
                root.get("createdAt")
        ));
        
        query.where(predicate);

        return entityManager.createQuery(query).getResultList();
    }
}
