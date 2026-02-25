package com.bms.bookMyShow.dto;

import java.time.LocalDate;

public record MovieRequestDto(
        String title,
        String description,
        String genre,
        String language,
        LocalDate releaseDate, // ISO format: "YYYY-MM-DD"
        String city
) {
}
