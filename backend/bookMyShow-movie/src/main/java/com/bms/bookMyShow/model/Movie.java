package com.bms.bookMyShow.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
@Table(name = "movies")
public class Movie extends BaseModel {

    @Column(name = "title")
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    @Column(name = "description")
    private String description;

    @Column(name = "release_date")
    @NotNull(message = "Release date is required")
    private LocalDate releaseDate;


    @Column(name = "language")
    @NotBlank(message = "Language is required")
    private String language;


    @Column(name = "city")
    @NotBlank(message = "City is required")
    private String city;

    @Column(name = "genre")
    @NotBlank(message = "Genre is required")
    private String genre;

    @Column(name = "rating")
    private float rating;

    @Column(name = "poster_url")
    private String posterUrl;


}

