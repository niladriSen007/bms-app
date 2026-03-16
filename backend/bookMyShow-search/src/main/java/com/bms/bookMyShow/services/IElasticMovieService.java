package com.bms.bookMyShow.services;

import com.bms.bmscommondtos.events.MovieCreationEvent;
import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.model.ElasticMovie;

import java.util.List;

public interface IElasticMovieService {

    void createMovieIndex(MovieCreationEvent movieDto);

    List<ElasticMovie> findMoviesByCity(String city);
}
