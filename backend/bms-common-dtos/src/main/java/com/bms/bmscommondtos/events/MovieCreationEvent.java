package com.bms.bmscommondtos.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieCreationEvent {
    private String id;
    private String title;
    private String description;
    private String genre;
    private LocalDate releaseDate; // ISO format: "YYYY-MM-DD"
    private String language;
    private String city;
    private String posterUrl;
    private float rating;
}
