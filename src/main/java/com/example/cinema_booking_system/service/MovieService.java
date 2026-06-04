package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Movie;
import com.example.cinema_booking_system.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.cinema_booking_system.dto.MovieDto;
import com.example.cinema_booking_system.mapper.MovieMapper;
import java.util.List;
import java.util.MissingFormatArgumentException;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    public List<MovieDto> getAllMovies() {
        return movieRepository.findAll()
                .stream()
                .map(MovieMapper::toDto)
                .toList();
    }
    public Movie creatMovie(Movie movie){
        return movieRepository.save(movie);
    }

    // Tìm phim theo id nếu có trả phim, nếu không có trả null
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    //Update movies
    public Movie updateMovie(Long id, Movie movie) {

        Movie existingMovie = movieRepository.findById(id).orElse(null);

        if (existingMovie == null) {
            return null;
        }

        existingMovie.setTitle(movie.getTitle());
        existingMovie.setDescription(movie.getDescription());
        existingMovie.setDuration(movie.getDuration());
        existingMovie.setGenre(movie.getGenre());
        existingMovie.setReleaseDate(movie.getReleaseDate());
        existingMovie.setPosterUrl(movie.getPosterUrl());
        existingMovie.setTrailerUrl(movie.getTrailerUrl());
        existingMovie.setStatus(movie.getStatus());
        existingMovie.setBannerUrl(movie.getBannerUrl());
        existingMovie.setDirector(movie.getDirector());
        existingMovie.setActors(movie.getActors());
        existingMovie.setLanguage(movie.getLanguage());
        existingMovie.setCountry(movie.getCountry());
        existingMovie.setAgeRating(movie.getAgeRating());

        return movieRepository.save(existingMovie);
    }

    //Delete movies
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}
