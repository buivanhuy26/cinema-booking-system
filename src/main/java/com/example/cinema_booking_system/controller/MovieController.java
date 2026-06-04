package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.Movie;
import com.example.cinema_booking_system.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.cinema_booking_system.dto.MovieDto;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {
     private final MovieService movieService;

    @GetMapping
    public List<MovieDto> getAllMovies() {
        return movieService.getAllMovies();
    }

     @PostMapping
    public Movie createMovie(@RequestBody Movie movie){
         return movieService.creatMovie(movie);
     }

     @GetMapping("/{id}")
    public Movie getMovieByID(@PathVariable Long id){
         return movieService.getMovieById(id);
     }

    @PutMapping("/{id}")
    public Movie updateMovie(
            @PathVariable Long id,
            @RequestBody Movie movie) {

        return movieService.updateMovie(id, movie);
    }

    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable Long id){
         movieService.deleteMovie(id);
         return "Movie deleted successfully";
    }
}
