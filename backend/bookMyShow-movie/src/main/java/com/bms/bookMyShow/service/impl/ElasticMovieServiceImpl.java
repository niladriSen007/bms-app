package com.bms.bookMyShow.service.impl;

import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.model.ElasticMovie;
import com.bms.bookMyShow.repository.ElasticMovieRepository;
import com.bms.bookMyShow.service.IElasticMovieService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for movie operations.
 * Implements MovieService interface and delegates persistence to
 * MovieRepository.
 */
@Service
@Slf4j
//@ConditionalOnBean(ElasticMovieRepository.class)
public class ElasticMovieServiceImpl implements IElasticMovieService {

    private final ElasticMovieRepository elasticMovieRepository;

    public ElasticMovieServiceImpl(ElasticMovieRepository elasticMovieRepository) {
        this.elasticMovieRepository = elasticMovieRepository;
    }

    @Override
    public void createMovieIndex(MovieDto movieDto) {
        log.info("createMovieIndex inside MovieServiceImpl called with movie: {}", movieDto.getTitle());
        ElasticMovie movieIndex = ElasticMovie.builder()
                .title(movieDto.getTitle())
                .description(movieDto.getDescription())
                .genre(movieDto.getGenre())
                .releaseDate(movieDto.getReleaseDate())
                .language(movieDto.getLanguage())
                .city(movieDto.getCity())
                .build();
        elasticMovieRepository.save(movieIndex);
        log.info("Index Created for movie name - " + movieIndex.getTitle());
    }

    @Override
    public List<ElasticMovie> findMoviesByCity(String city) {
        log.info("ElasticMovieServiceImpl:findMoviesByCity({})", city);
        return elasticMovieRepository.findByCityIgnoreCase(city);
    }
}
