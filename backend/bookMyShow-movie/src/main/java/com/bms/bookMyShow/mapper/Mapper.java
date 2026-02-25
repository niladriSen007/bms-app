package com.bms.bookMyShow.mapper;

import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.dto.MovieRequestDto;
import com.bms.bookMyShow.model.ElasticMovie;
import com.bms.bookMyShow.model.Movie;

public class Mapper {
    public static Movie toMovie(MovieRequestDto movieRequestDto) {
        return Movie.builder()
                .title(movieRequestDto.title())
                .description(movieRequestDto.description())
                .genre(movieRequestDto.genre())
                .language(movieRequestDto.language())
                .releaseDate(movieRequestDto.releaseDate())
                .city(movieRequestDto.city())
                .build();
    }

    public static MovieDto toMovieDto(Movie movie) {
        return MovieDto.builder()
                .title(movie.getTitle())
                .description(movie.getDescription())
                .genre(movie.getGenre())
                .language(movie.getLanguage())
                .releaseDate(movie.getReleaseDate())
                .city(movie.getCity())
                .posterUrl(movie.getPosterUrl())
                .rating(movie.getRating())
                .build();
    }

    public static MovieDto toMovieDto(ElasticMovie elasticMovie) {
        return MovieDto.builder()
                .title(elasticMovie.getTitle())
                .description(elasticMovie.getDescription())
                .genre(elasticMovie.getGenre())
                .language(elasticMovie.getLanguage())
                .releaseDate(elasticMovie.getReleaseDate())
                .city(elasticMovie.getCity())
                .posterUrl(null)
                .rating(0f)
                .build();
    }
}
