package com.bms.bookMyShow.service;

import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.dto.MovieRequestDto;

import java.util.List;

public interface IMovieService {
    MovieDto createMovie(MovieRequestDto movieRequestDto);

    List<MovieDto> getMoviesByCity(String city);
}
