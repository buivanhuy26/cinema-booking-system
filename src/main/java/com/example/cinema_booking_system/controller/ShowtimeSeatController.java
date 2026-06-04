package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.ShowtimeSeat;
import com.example.cinema_booking_system.service.ShowtimeSeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/showtime-seats")
@RequiredArgsConstructor
public class ShowtimeSeatController {

    private final ShowtimeSeatService showtimeSeatService;

    @GetMapping
    public List<ShowtimeSeat> getAllShowtimeSeats() {
        return showtimeSeatService.getAllShowtimeSeats();
    }

    @PostMapping
    public ShowtimeSeat createShowtimeSeat(
            @RequestBody ShowtimeSeat showtimeSeat
    ) {
        return showtimeSeatService.createShowtimeSeat(showtimeSeat);
    }

    @GetMapping("/{id}")
    public ShowtimeSeat getShowtimeSeatById(
            @PathVariable Long id
    ) {
        return showtimeSeatService.getShowtimeSeatById(id);
    }

    @PutMapping("/{id}")
    public ShowtimeSeat updateShowtimeSeat(
            @PathVariable Long id,
            @RequestBody ShowtimeSeat showtimeSeat
    ) {
        return showtimeSeatService.updateShowtimeSeat(id, showtimeSeat);
    }
    @DeleteMapping("/{id}")
    public void deleteShowtimeSeat(
            @PathVariable Long id
    ) {
        showtimeSeatService.deleteShowtimeSeat(id);
    }

}