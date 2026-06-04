package com.example.cinema_booking_system.mapper;

import com.example.cinema_booking_system.dto.MovieDto;
import com.example.cinema_booking_system.entity.Movie;

public class MovieMapper {

    public static MovieDto toDto(Movie movie) {

        return MovieDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .duration(movie.getDuration())
                .genre(movie.getGenre())
                .releaseDate(
                        movie.getReleaseDate() != null
                                ? movie.getReleaseDate().toString()
                                : null
                )
                .posterUrl(movie.getPosterUrl())
                .bannerUrl(movie.getBannerUrl())
                .trailerUrl(movie.getTrailerUrl())
                .director(movie.getDirector())
                .actors(movie.getActors())
                .language(movie.getLanguage())
                .country(movie.getCountry())
                .ageRating(movie.getAgeRating())
                .status(movie.getStatus())
                .build();
    }
}