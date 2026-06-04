package com.example.cinema_booking_system.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieDto {

    private Long id;

    private String title;

    private String description;

    private Integer duration;

    private String genre;

    private String releaseDate;

    private String posterUrl;

    private String bannerUrl;

    private String trailerUrl;

    private String director;

    private String actors;

    private String language;

    private String country;

    private String ageRating;

    private String status;
}