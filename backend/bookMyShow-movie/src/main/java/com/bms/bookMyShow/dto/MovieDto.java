package com.bms.bookMyShow.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovieDto {
    private String title;
    private String description;
    private String genre;
    private LocalDate releaseDate; // ISO format: "YYYY-MM-DD"
    private String language;
    private String city;
    private String posterUrl;
    private float rating;
}
