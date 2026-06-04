package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.Showtime;
import com.example.cinema_booking_system.service.ShowtimeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import com.example.cinema_booking_system.dto.ShowtimeDto;
@RestController
@RequestMapping("/api/showtimes")
@RequiredArgsConstructor
public class ShowtimeController {
    private final ShowtimeService showtimeService;
    @GetMapping
    public List<ShowtimeDto> getAllShowtimes(){
        return showtimeService.getAllShowtimes();
    }

    @PostMapping
    public Showtime createShowtime(@RequestBody Showtime showtime){
        return showtimeService.createShowtime(showtime);
    }

    @GetMapping("/{id}")
    public Showtime getShowtimeById(@PathVariable Long id) {
        return showtimeService.getShowtimeById(id);
    }

    @PutMapping("/{id}")
    public Showtime updateShowtime(@PathVariable Long id, @RequestBody Showtime showtime) {
        return showtimeService.updateShowtime(id, showtime);
    }

    @DeleteMapping("/{id}")
    public void deleteShowtime(@PathVariable Long id) {
        showtimeService.deleteShowtime(id);
    }

}
