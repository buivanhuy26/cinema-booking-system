package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.Cinema;
import com.example.cinema_booking_system.service.CinemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.cinema_booking_system.dto.CinemaDto;
import java.util.List;

@RestController
@RequestMapping("/api/cinemas")
@RequiredArgsConstructor
public class CinemaController {
    private final CinemaService cinemaService;

    @GetMapping
    public List<CinemaDto> getAllCinemas() {
        return cinemaService.getAllCinemas();
    }

    @PostMapping
    public Cinema createCinema(@RequestBody Cinema cinema){
        return cinemaService.createCinema(cinema);
    }

    @GetMapping("/{id}")
    public Cinema getCinemaByID(@PathVariable Long id){
        return cinemaService.getCinemaByID(id);
    }

    @PutMapping("/{id}")
    public Cinema updateCinema(
            @PathVariable Long id,
            @RequestBody Cinema cinema) {
        return cinemaService.updateCinema(id, cinema);
    }

    @DeleteMapping("/{id}")
    public String deleteCinema(@PathVariable Long id){
        cinemaService.deleteCinema(id);
        return "Cinema deleted successfully";
    }
}
