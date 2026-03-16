package com.bms.bookMyShow.service.impl;

import com.bms.bmscommondtos.constants.Topics;
import com.bms.bmscommondtos.events.MovieCreationEvent;
import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.dto.MovieRequestDto;
import com.bms.bookMyShow.mapper.Mapper;
import com.bms.bookMyShow.model.Movie;
import com.bms.bookMyShow.producers.MovieCreationEventProducer;
import com.bms.bookMyShow.repository.MovieRepository;
import com.bms.bookMyShow.service.IMovieService;
import com.fasterxml.jackson.core.type.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.ConnectException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class MovieServiceImpl implements IMovieService {



    private final MovieRepository movieRepository;
    private final MovieCreationEventProducer movieCreationEventProducer;

    public MovieServiceImpl(MovieRepository movieRepository,
                            MovieCreationEventProducer movieCreationEventProducer
    ) {
        this.movieRepository = movieRepository;
        this.movieCreationEventProducer = movieCreationEventProducer;
    }

    @Override
    @Transactional(value = "transactionManager", rollbackFor = {Throwable.class, ConnectException.class}, noRollbackFor = {})
    public MovieDto createMovie(MovieRequestDto movieRequestDto) {
        log.info("MovieServiceImpl:createMovie({})", movieRequestDto);
        Movie movie = Mapper.toMovie(movieRequestDto);
        Movie savedMovie = movieRepository.save(movie);
        log.info("Movie created with ID: {}", savedMovie.getId());

        MovieDto movieDto = Mapper.toMovieDto(savedMovie);
        log.info("Movie Index for Elasticsearch indexing starting: {}", movieDto);
        movieCreationEventProducer.publishProductCreationEvent(
                Topics.MOVIE_CREATED,
                savedMovie.getId().toString(),
                MovieCreationEvent.builder()
                        .id(savedMovie.getId().toString())
                        .title(savedMovie.getTitle())
                        .description(savedMovie.getDescription())
                        .genre(savedMovie.getGenre())
                        .releaseDate(savedMovie.getReleaseDate())
                        .rating(savedMovie.getRating())
                        .language(savedMovie.getLanguage())
                        .city(savedMovie.getCity())
                        .posterUrl(savedMovie.getPosterUrl())
                        .build()
        );
        log.info("Movie index in Elasticsearch created: {}", movieDto.getTitle());
        return movieDto;
    }

    @Override
    public List<MovieDto> getMoviesByCity(String city) {
//        log.info("MovieServiceImpl:getMoviesByCity({})", city);
//        String cacheKey = MOVIE_CACHE_KEY_PREFIX + city;
//
//        try {
//            String cachedJson = stringRedisTemplate.opsForValue().get(cacheKey);
//            if (cachedJson != null && !cachedJson.isBlank()) {
//                log.info("Cache hit for city: {}", city);
//                return objectMapper.readValue(cachedJson, new TypeReference<>() {
//                });
//            }
//        } catch (Exception e) {
//            log.warn("Failed to read movies from cache for city: {}, falling through to Elasticsearch", city, e);
//        }
//
//        log.info("Cache miss for city: {}, querying Elasticsearch", city);
//        List<ElasticMovie> elasticMovies = elasticMovieService.findMoviesByCity(city);
//        List<MovieDto> movieDtos = elasticMovies.stream()
//                .map(Mapper::toMovieDto)
//                .collect(Collectors.toList());
//
//        if (!movieDtos.isEmpty()) {
//            try {
//                String json = objectMapper.writeValueAsString(movieDtos);
//                stringRedisTemplate.opsForValue().set(cacheKey, json, RedisConfiguration.MOVIE_CACHE_TTL);
//                log.info("Cached {} movies for city: {}", movieDtos.size(), city);
//            } catch (Exception e) {
//                log.warn("Failed to cache movies for city: {}", city, e);
//            }
//        }
//        log.info("Returning {} movies for city: {}", movieDtos.size(), city);
//        return movieDtos;
        return null;
    }
}
