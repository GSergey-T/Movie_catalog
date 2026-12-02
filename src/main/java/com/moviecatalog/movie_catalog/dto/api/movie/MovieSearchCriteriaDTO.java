package com.moviecatalog.movie_catalog.dto.api.movie;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MovieSearchCriteriaDTO {

    Integer releaseYearFrom;
    Integer releaseYearTo;
    Integer durationFrom;
    Integer durationTo;
}
