package com.bms.bookMyShow.services.impl;

import com.bms.bmscommondtos.events.MovieCreationEvent;
import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.model.ElasticMovie;
import com.bms.bookMyShow.repository.ElasticMovieRepository;
import com.bms.bookMyShow.services.IElasticMovieService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
//@ConditionalOnBean(ElasticMovieRepository.class)
public class ElasticMovieServiceImpl implements IElasticMovieService {

    private final ElasticMovieRepository elasticMovieRepository;

    private static final String MOVIE_CACHE_KEY_PREFIX = "movies:city:";

    public ElasticMovieServiceImpl(ElasticMovieRepository elasticMovieRepository) {
        this.elasticMovieRepository = elasticMovieRepository;
    }

    @Override
    public void createMovieIndex(MovieCreationEvent movieCreationEventData) {
        log.info("createMovieIndex inside MovieServiceImpl called with movie: {}", movieCreationEventData.getTitle());
        ElasticMovie movieIndex = ElasticMovie.builder()
                .title(movieCreationEventData.getTitle())
                .description(movieCreationEventData.getDescription())
                .genre(movieCreationEventData.getGenre())
                .releaseDate(movieCreationEventData.getReleaseDate())
                .language(movieCreationEventData.getLanguage())
                .city(movieCreationEventData.getCity())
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
