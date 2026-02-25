package com.bms.bookMyShow.service;

import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.model.ElasticMovie;

import java.util.List;

/**
 * Service contract for movie operations (Interface Segregation Principle).
 * Controllers depend on this interface; implementations provide the behavior.
 */
public interface IElasticMovieService {

    void createMovieIndex(MovieDto movieDto);

    List<ElasticMovie> findMoviesByCity(String city);
}
