package com.bms.bookMyShow.controller;

import java.util.List;

import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.dto.MovieRequestDto;
import com.bms.bookMyShow.service.IMovieService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import com.bms.bookMyShow.service.IElasticMovieService;

/**
 * REST controller for the movie file manager.
 * Depends on MovieService interface (Interface Segregation Principle).
 */
@RestController
@RequestMapping("/api/movies")
@Slf4j
public class MovieController {

    private final IMovieService movieService;

    public MovieController(IMovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    public MovieDto createMovie(@RequestBody MovieRequestDto movieRequestDto) {
        log.info("MovieController:createMovie({})", movieRequestDto);
        return movieService.createMovie(movieRequestDto);
    }

    @GetMapping("/city/{city}")
    public List<MovieDto> getMoviesByCity(@PathVariable String city) {
        log.info("MovieController:getMoviesByCity({})", city);
        return movieService.getMoviesByCity(city);
    }

}
