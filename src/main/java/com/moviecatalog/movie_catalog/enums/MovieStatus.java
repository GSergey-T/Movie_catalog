package com.moviecatalog.movie_catalog.enums;

import java.util.Arrays;

public enum MovieStatus {

    PLANNED,
    FILMING,
    RELEASED;

    public static boolean contains(String value) {
        return value != null && Arrays.stream(values())
                .anyMatch(el -> el.name().equals(value));
    }
}
