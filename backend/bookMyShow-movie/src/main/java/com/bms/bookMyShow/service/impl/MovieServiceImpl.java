package com.bms.bookMyShow.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.bms.bookMyShow.config.RedisConfiguration;
import com.bms.bookMyShow.dto.MovieDto;
import com.bms.bookMyShow.dto.MovieRequestDto;
import com.bms.bookMyShow.mapper.Mapper;
import com.bms.bookMyShow.model.ElasticMovie;
import com.bms.bookMyShow.model.Movie;
import com.bms.bookMyShow.repository.MovieRepository;
import com.bms.bookMyShow.service.IElasticMovieService;
import com.bms.bookMyShow.service.IMovieService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MovieServiceImpl implements IMovieService {

    private static final String MOVIE_CACHE_KEY_PREFIX = "movies:city:";

    private final MovieRepository movieRepository;
    private final IElasticMovieService elasticMovieService;
    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;

    public MovieServiceImpl(MovieRepository movieRepository,
            IElasticMovieService elasticMovieService,
            StringRedisTemplate stringRedisTemplate,
            ObjectMapper objectMapper) {
        this.movieRepository = movieRepository;
        this.elasticMovieService = elasticMovieService;
        this.stringRedisTemplate = stringRedisTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public MovieDto createMovie(MovieRequestDto movieRequestDto) {
        log.info("MovieServiceImpl:createMovie({})", movieRequestDto);
        Movie movie = Mapper.toMovie(movieRequestDto);
        Movie savedMovie = movieRepository.save(movie);
        log.info("Movie created with ID: {}", savedMovie.getId());

        MovieDto movieDto = Mapper.toMovieDto(savedMovie);
        log.info("MovieDto created for Elasticsearch indexing: {}", movieDto);
        elasticMovieService.createMovieIndex(movieDto);
        log.info("Movie indexed in Elasticsearch: {}", movieDto.getTitle());

        return movieDto;
    }

    @Override
    public List<MovieDto> getMoviesByCity(String city) {
        log.info("MovieServiceImpl:getMoviesByCity({})", city);
        String cacheKey = MOVIE_CACHE_KEY_PREFIX + city;

        try {
            String cachedJson = stringRedisTemplate.opsForValue().get(cacheKey);
            if (cachedJson != null && !cachedJson.isBlank()) {
                log.info("Cache hit for city: {}", city);
                return objectMapper.readValue(cachedJson, new TypeReference<>() {
                });
            }
        } catch (Exception e) {
            log.warn("Failed to read movies from cache for city: {}, falling through to Elasticsearch", city, e);
        }

        log.info("Cache miss for city: {}, querying Elasticsearch", city);
        List<ElasticMovie> elasticMovies = elasticMovieService.findMoviesByCity(city);
        List<MovieDto> movieDtos = elasticMovies.stream()
                .map(Mapper::toMovieDto)
                .collect(Collectors.toList());

        if (!movieDtos.isEmpty()) {
            try {
                String json = objectMapper.writeValueAsString(movieDtos);
                stringRedisTemplate.opsForValue().set(cacheKey, json, RedisConfiguration.MOVIE_CACHE_TTL);
                log.info("Cached {} movies for city: {}", movieDtos.size(), city);
            } catch (Exception e) {
                log.warn("Failed to cache movies for city: {}", city, e);
            }
        }
        log.info("Returning {} movies for city: {}", movieDtos.size(), city);
        return movieDtos;
    }
}
