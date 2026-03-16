package com.bms.bookMyShow.repository;

import java.util.List;
import java.util.Optional;

import com.bms.bookMyShow.model.ElasticMovie;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository layer for Movie entities backed by Elasticsearch.
 * Extends ElasticsearchRepository for CRUD and search operations.
 */
@Repository
public interface ElasticMovieRepository extends ElasticsearchRepository<ElasticMovie, String> {

    List<ElasticMovie> findByCityIgnoreCase(String city);

    List<ElasticMovie> findByCityAndLanguage(String city, String language);

    Optional<Object> findByMessageId(String messageId);
}
